package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString

public class Cheque {
    private int monto;
    private String bancoEmisor;
    private String fecha;

    public Cheque(int monto, String bancoEmisor, String fecha) {
        this.monto = monto;
        this.bancoEmisor = bancoEmisor;
        this.fecha = fecha;
    }

}
