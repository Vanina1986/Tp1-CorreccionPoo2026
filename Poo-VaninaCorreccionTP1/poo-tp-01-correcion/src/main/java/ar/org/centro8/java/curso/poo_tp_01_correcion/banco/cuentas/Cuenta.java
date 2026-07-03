package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas;

import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.Cliente;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@AllArgsConstructor
@Getter
@Setter
@ToString
public class Cuenta {
    private final int numeroCuenta;
    // modificado el atributo numero cuenta de decimal a entero
    private Cliente ClienteAsociado;
    private int saldo;

    public Cuenta(int numeroCuenta, Cliente clienteAsociado) {
        this.numeroCuenta = numeroCuenta;
        ClienteAsociado = clienteAsociado;
    }

    public void depositarEfectivo(int monto) {
        this.saldo += monto;

    }

    public void extraerEfectivo(double monto) {
        if (this.saldo - monto < 0)
            System.out.println("no es posible la extraccion, usted no dispone de saldo");
        else
            this.saldo -= monto;

    }

}
