package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas;

import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString

public class CuentaCorriente extends Cuenta {
    private int montoAutorizado;

    // constructor fue modificado
    // el test no pedira los cheques
    // solo pedira el monto autorizado
    public CuentaCorriente(int numeroCuenta, Cliente clienteAsociado, int montoAutorizado) {
        super(numeroCuenta, clienteAsociado);
        this.montoAutorizado = montoAutorizado;
    }

    public void depositarCheque(Cheque cheque) {
        setSaldo(getSaldo() + cheque.getMonto());
    }

    public void extraerEfectivo(double monto) {

        if (this.getSaldo() + montoAutorizado >= monto) {

            if (this.getSaldo() < monto) {
                System.out.println("usted dispone de monto autorizado para retirar ");
                System.out.println(
                        "recuerde que al utilizar el monto autorizado  se descontara de su proximo desposito ");
                this.setSaldo((int) (getSaldo()- monto));

            } else {
                System.out.println("No dispone de saldo, usted tiene un limite de monto autorizado ");
            }

        }

    }
}