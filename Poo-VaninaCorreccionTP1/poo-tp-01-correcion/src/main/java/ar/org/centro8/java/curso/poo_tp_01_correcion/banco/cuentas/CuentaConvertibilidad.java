package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas;

import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.Cliente;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString(callSuper = true)
public class CuentaConvertibilidad extends Cuenta {
    private int saldoDolar;
    private int tasaDeCambioPesoAdolar;
    private int tasaDeCambioDolarApeso;
    private Cliente ClienteEmpresa;

    // modificacion de toda la clase cuenta convertibilidad
    public CuentaConvertibilidad(int numeroCuenta,
            Cliente clienteEmpresa) {
        super(numeroCuenta, clienteEmpresa);

    }

    public void depositarDolares(int montoDolar) {
        // pide el monto a depositar en dolares
        this.saldoDolar += montoDolar;
        // modificara el saldo en dolares con el monto en dolares del deposito
        System.out.println("su saldo en dolares con el deposito es :");
    }

    public void extraerDolares(int montoDolar) {
        if (this.saldoDolar - montoDolar < 0) {
            // si el saldo en dolares es 0 no permitira la extraccion,
            // este tipo de cuenta no permite el monto autizaado
            System.out.println("usted no dispone de saldo para la extraccion:");
        } else {
            this.saldoDolar -= montoDolar;
            System.out.println("su saldo con la extraccion en dolares es: ");
        }
    }

    public void convertirPesoAdolar(int tasaConversionPesoAdolar, int saldo) {
        // en este metodo pedira los pesos a convertir en dolares
        // los cuales seran dividos por la tasa de conversion de pesos a dolares

        this.saldoDolar = saldo / tasaConversionPesoAdolar;
        System.out.println("Los dolares con la conversion de peso a dolar  son :");
    }

    public void convertirDolarApeso(int tasaConversionDolarApeso, int saldoDolar) {
        // en este metodo se pedira la tasa de conversion y los dolares que
        // se desean convertir a pesos, se multiplicara los dolares a convertir
        // por la tasa de conversion de dolares a pesos
        this.setSaldo(saldoDolar * tasaConversionDolarApeso);
        System.out.println("los pesos con la conversion de dolar a peso son : ");
    }
}
