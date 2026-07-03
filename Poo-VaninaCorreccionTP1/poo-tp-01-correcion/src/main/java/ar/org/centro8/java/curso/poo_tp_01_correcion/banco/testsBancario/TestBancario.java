package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.testsBancario;

import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.ClienteEmpresa;
import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes.ClienteIndividual;
import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas.CajaDeAhorro;
import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas.Cheque;
import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas.CuentaConvertibilidad;
import ar.org.centro8.java.curso.poo_tp_01_correcion.banco.cuentas.CuentaCorriente;

public class TestBancario {
  public static void main(String[] args) {
    System.out.println(" Test Sistema Bancario");
    System.out.println();
    System.out.println("Test de Clientes");
    System.out.println("Test de Cliente Individual");
    ClienteIndividual clienteIndividual1 = new ClienteIndividual(1, "Maurice", "Bejart", "3637878");
    System.out.println(clienteIndividual1);
    ClienteIndividual clienteIndividual2 = new ClienteIndividual(2, "Jorge", "donn", "4577888");
    System.out.println(clienteIndividual2);
    ClienteIndividual clienteIndividual3 = new ClienteIndividual(3, "Julio", "Bocca", "429999");
    System.out.println(clienteIndividual3);
    System.out.println();
    System.out.println("Test Cliente Empresa");
    ClienteEmpresa clienteEmpresa1 = new ClienteEmpresa(6, "Teatro Colon", "20848999");
    System.out.println(clienteEmpresa1);
    ClienteEmpresa clienteEmpresa2 = new ClienteEmpresa(7, "Teatro Bolshoi", "206677885");
    System.out.println(clienteEmpresa2);
    ClienteEmpresa clienteEmpresa3 = new ClienteEmpresa(9, "Royal Ballet", "207777785");
    System.out.println(clienteEmpresa3);
    System.out.println();
    System.out.println("Test  de Cuentas");
    System.out.println();
    System.out.println("Test Caja de Ahorro");
    CajaDeAhorro cajaDeAhorro1 = new CajaDeAhorro(6, clienteIndividual1);
    System.out.println(cajaDeAhorro1);
    cajaDeAhorro1.depositarEfectivo(10000);
    System.out.println();
    System.out.println("el saldo con el dinero depositado es" + "" + cajaDeAhorro1.getSaldo());
    cajaDeAhorro1.extraerEfectivo(1000);
    System.out.println();
    System.out.println("el saldo con la extraccion es :" + "" + cajaDeAhorro1.getSaldo());
    cajaDeAhorro1.setCobrarInteres(15);
    System.out.println(cajaDeAhorro1.getSaldo());
    System.out.println();
    System.out.println("Test Cuenta Corriente");
    CuentaCorriente cuentaCorriente1 = new CuentaCorriente(88, clienteEmpresa1, 15000);
    System.out.println(cuentaCorriente1);
    cuentaCorriente1.depositarEfectivo(1000);
    System.out.println("su saldo con el deposito es " + "" + cuentaCorriente1.getSaldo());
    System.out.println();
    cuentaCorriente1.extraerEfectivo(18000);
    System.out.println("su saldo con la extraccion es " + cuentaCorriente1.getSaldo());
    System.out.println();
    Cheque cheque1 = new Cheque(90000, "banco galicia", "20/05/2026");
    cuentaCorriente1.depositarCheque(cheque1);
    System.out.println();
    System.out.println(cuentaCorriente1.getSaldo());
    System.out.println("su saldo con el cheque depositado es " + "" + cuentaCorriente1.getSaldo());
    System.out.println();
    System.out.println("Test Cuenta convertibilidad");
    CuentaConvertibilidad cuentaConvertibilidad1 = new CuentaConvertibilidad(8, clienteEmpresa3);
    cuentaConvertibilidad1.depositarDolares(10000);
    System.out.println();
    System.out.println(cuentaConvertibilidad1.getSaldoDolar());
    System.out.println();
    cuentaConvertibilidad1.extraerDolares(5000);
    System.out.println(cuentaConvertibilidad1.getSaldoDolar());
    System.out.println();
    cuentaConvertibilidad1.convertirPesoAdolar(1430, 10000);
    System.out.println(cuentaConvertibilidad1.getSaldoDolar());
    System.out.println();
    cuentaConvertibilidad1.convertirDolarApeso(1450, 1000);
    System.out.println(cuentaConvertibilidad1.getSaldo());

  }
}
