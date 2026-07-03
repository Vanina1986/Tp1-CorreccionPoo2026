package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes;

public class ClienteIndividual extends Cliente {
    private String nombre;
    private String apellido;
    private String dni;

    public ClienteIndividual(int numeroCliente, String nombre, String apellido, String dni) {
        super(numeroCliente);
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    @Override
    public String toString() {
        return "ClienteIndividual [nombre=" + nombre + ", apellido=" + apellido + ", dni=" + dni + "]";
    }

}
