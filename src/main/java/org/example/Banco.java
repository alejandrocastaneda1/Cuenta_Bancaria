package org.example;
import java.util.ArrayList;
import java.util.List;

class Banco {

    private String nombre;
    private String nit;
    private List<CuentaBancaria> listaCuentas;


    public Banco(String nombre, String nit) {
        this.nombre = nombre;
        this.nit = nit;
        this.listaCuentas = new ArrayList<>();
    }
    public void agregarCuenta(CuentaBancaria cuenta) {
        listaCuentas.add(cuenta);
    }
    public void mostrarCuentas() {
        for (CuentaBancaria c : listaCuentas) {
            c.mostrarInformacion();
        }
    }
}