package org.example;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco("Banco UQ", "123456789");
        CuentaAhorro ahorro = new CuentaAhorro("0001", "Maria", 500000,
                "01/01/2024", 100000, 0.036);
        CuentaCorriente corriente = new CuentaCorriente("0002", "Juan", 50000,
                "01/01/2024", 500000, 15000, 0.02);
        CuentaNomina nomina = new CuentaNomina("0003", "Pedro", 300000,
                "01/01/2024", 8000);
        banco.agregarCuenta(ahorro);
        banco.agregarCuenta(corriente);
        banco.agregarCuenta(nomina);
        banco.mostrarCuentas();
    }
}