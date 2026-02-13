package org.example;

class CuentaCorriente extends CuentaBancaria {
    private double limiteSobregiro;
    private double comisionMensual;
    private double interesSobregiro;


    public CuentaCorriente(String numeroCuenta, String titular, double saldo,
                           String fechaApertura, double limiteSobregiro,
                           double comisionMensual, double interesSobregiro) {
        super(numeroCuenta, titular, saldo, fechaApertura);
        this.limiteSobregiro = limiteSobregiro;
        this.comisionMensual = comisionMensual;
        this.interesSobregiro = interesSobregiro;
    }

    @Override
    public void retirar(double cantidad) {
        if (saldo - cantidad >= -limiteSobregiro) {
            saldo -= cantidad;
        } else {
            System.out.println("Supera el límite de sobregiro.");
        }
    }

    @Override
    public void calcularComisionMensual() {
        saldo -= comisionMensual;
        if (saldo < 0) {
            saldo -= Math.abs(saldo) * interesSobregiro;
        }
    }
}