package com.aplicativo_inversiones_valderrama_sas.service.movimiento;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.aplicativo_inversiones_valderrama_sas.exception.RecursoNoEncontradoException;
import com.aplicativo_inversiones_valderrama_sas.exception.SolicitudInvalidaException;
import com.aplicativo_inversiones_valderrama_sas.exception.StockInsuficienteException;
import com.aplicativo_inversiones_valderrama_sas.model.movimiento.MovimientoDiaRequest;
import com.aplicativo_inversiones_valderrama_sas.model.movimiento.MovimientoDiaResponse;
import com.aplicativo_inversiones_valderrama_sas.repository.movimiento.MovimientoRepository;
import com.aplicativo_inversiones_valderrama_sas.repository.movimiento.MovimientoRepository.DatosLote;

@Service
public class MovimientoService {

    private static final String ENTRADA = "ENTRADA";
    private static final String SALIDA = "SALIDA";

    private final MovimientoRepository movimientoRepository;

    public MovimientoService(MovimientoRepository movimientoRepository) {
        this.movimientoRepository = movimientoRepository;
    }

    /**
     * Registra un movimiento en movimiento_dia y actualiza saldo_lote_ubicacion.
     * Si es SALIDA y no hay stock suficiente lanza StockInsuficienteException;
     * al ser una RuntimeException dentro de @Transactional, nada queda guardado.
     */
    @Transactional
    public MovimientoDiaResponse registrarMovimiento(MovimientoDiaRequest datos) {
        validarContraparte(datos);

        DatosLote lote = movimientoRepository.buscarDatosLote(datos.idLote())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe el lote " + datos.idLote() + "."));

        boolean esSalida = SALIDA.equals(datos.tipoMovimiento());

        if (!esSalida) {
            // La llave foránea de movimiento_dia exige que el saldo (lote, ubicación) exista.
            movimientoRepository.crearSaldoVacioSiNoExiste(datos.idLote(), datos.idUbicacion());
        }

        Integer saldoAnterior = movimientoRepository.bloquearSaldo(datos.idLote(), datos.idUbicacion())
                .orElseThrow(() -> new StockInsuficienteException(
                        "El lote " + datos.idLote() + " no tiene existencias en la ubicación "
                                + datos.idUbicacion() + ". Disponible: 0, solicitado: " + datos.cantidad() + "."));

        if (esSalida && saldoAnterior < datos.cantidad()) {
            throw new StockInsuficienteException(
                    "Stock insuficiente en el lote " + datos.idLote() + ", ubicación " + datos.idUbicacion()
                            + ". Disponible: " + saldoAnterior + ", solicitado: " + datos.cantidad() + ".");
        }

        BigDecimal precio = datos.precioSinIva() != null ? datos.precioSinIva() : lote.costoUnitarioSinIva();
        LocalDate fecha = LocalDate.now();
        LocalTime hora = LocalTime.now().withNano(0);

        Integer idMovimiento = movimientoRepository.insertarMovimiento(datos, lote, precio, fecha, hora);

        int delta = esSalida ? -datos.cantidad() : datos.cantidad();
        Integer saldoActual = movimientoRepository.actualizarSaldo(datos.idLote(), datos.idUbicacion(), delta);

        return new MovimientoDiaResponse(
                idMovimiento,
                datos.tipoMovimiento(),
                datos.idLote(),
                datos.idUbicacion(),
                datos.cantidad(),
                saldoAnterior,
                saldoActual,
                lote.nombreRepuesto(),
                fecha,
                hora
        );
    }

    private void validarContraparte(MovimientoDiaRequest datos) {
        boolean esEntrada = ENTRADA.equals(datos.tipoMovimiento());
        if (esEntrada && datos.idProveedor() == null) {
            throw new SolicitudInvalidaException("Una ENTRADA requiere idProveedor.");
        }
        if (esEntrada && datos.idCliente() != null) {
            throw new SolicitudInvalidaException("Una ENTRADA no debe incluir idCliente.");
        }
        if (!esEntrada && datos.idCliente() == null) {
            throw new SolicitudInvalidaException("Una SALIDA requiere idCliente.");
        }
        if (!esEntrada && datos.idProveedor() != null) {
            throw new SolicitudInvalidaException("Una SALIDA no debe incluir idProveedor.");
        }
    }
}
