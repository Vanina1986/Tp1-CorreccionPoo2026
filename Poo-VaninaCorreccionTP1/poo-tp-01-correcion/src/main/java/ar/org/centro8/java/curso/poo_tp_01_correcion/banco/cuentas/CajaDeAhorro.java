package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas;

import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
// modificado se agrego el llamado de a la clase padre con el ToString con
// el callSuper=true
public class CajaDeAhorro extends Cuenta {
    private int tasaDeInteres;

    public CajaDeAhorro(int numeroCuenta, Cliente clienteAsociado) {
        super(numeroCuenta, clienteAsociado);

    }

    public void setCobrarInteres(int tasaDeInteres) {
        this.tasaDeInteres = tasaDeInteres / 100;
        /*
         * el metodo cobrar interes se pide la tasa de interes el cual se
         * divide por 100 , el resultado se multiplica con el saldo .
         * daria el resultado con el interes obtenido a cobrar.
         */
        this.setSaldo(tasaDeInteres * getSaldo());
        System.out.println("su saldo con el interes obtenido es ");
    }
}
