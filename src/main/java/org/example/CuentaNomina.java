package org.example;

class CuentaNomina extends CuentaBancaria {
    private int mesesSinSalario;
    private double comisionSinSalario;

    public CuentaNomina(String numeroCuenta, String titular, double saldo,
                        String fechaApertura, double comisionSinSalario) {
        super(numeroCuenta, titular, saldo, fechaApertura);
        this.comisionSinSalario = comisionSinSalario;
        this.mesesSinSalario = 0;
    }
    @Override
    public void retirar(double cantidad) {
        if (saldo - cantidad >= 0) {
            saldo -= cantidad;
        } else {
            System.out.println("No permite sobregiro.");
        }
    }
    @Override
    public void calcularComisionMensual() {
        if (mesesSinSalario > 0) {
            saldo -= comisionSinSalario;
        }
    }
    public void registrarSalario(double valor) {
        depositar(valor);
        mesesSinSalario = 0;
    }
    public void verificarConversion() {
        if (mesesSinSalario >= 3) {
            System.out.println("Debe convertirse en Cuenta Corriente.");
        }
    }
    public void incrementarMesSinSalario() {
        mesesSinSalario++;
    }
}