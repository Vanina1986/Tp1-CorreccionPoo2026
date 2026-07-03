package ar.org.centro8.java.curso.poo_tp_01_correcion.banco.clientes;

import lombok.ToString;

@ToString(callSuper = true)

public class ClienteEmpresa extends Cliente {
    private String nombreFantasia;
    private String cuit;

    public ClienteEmpresa(int numeroCliente, String nombreFantasia, String cuit) {
        super(numeroCliente);
        this.nombreFantasia = nombreFantasia;
        this.cuit = cuit;
    }

}
