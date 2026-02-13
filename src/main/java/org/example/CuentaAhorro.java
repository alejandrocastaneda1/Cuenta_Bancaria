package org.example;

class CuentaAhorro extends CuentaBancaria {
    private double saldoMinimo;
    private double interesAnual;


    public CuentaAhorro(String numeroCuenta, String titular, double saldo,
                        String fechaApertura, double saldoMinimo, double interesAnual) {
        super(numeroCuenta, titular, saldo, fechaApertura);
        this.saldoMinimo = saldoMinimo;
        this.interesAnual = interesAnual;
    }
    @Override
    public void retirar(double cantidad) {
        if (saldo - cantidad >= saldoMinimo) {
            saldo -= cantidad;
        } else {
            System.out.println("No puede quedar por debajo del saldo mínimo.");
        }
    }
    @Override
    public void calcularComisionMensual() {
    }
    public void calcularInteresMensual() {
        double interes = (saldo * interesAnual) / 12;
        saldo += interes;
    }
}