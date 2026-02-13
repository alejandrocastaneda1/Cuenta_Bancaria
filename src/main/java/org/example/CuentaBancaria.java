package org.example;

abstract class CuentaBancaria {


    private String numeroCuenta;
    private String titular;
    protected double saldo;
    private String fechaApertura;
    protected Estado estado;


    public CuentaBancaria(String numeroCuenta, String titular, double saldo, String fechaApertura) {
        this.numeroCuenta = numeroCuenta;
        this.titular = titular;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
        this.estado = Estado.ACTIVA;
    }


    public void depositar(double cantidad) {
        if (estado == Estado.ACTIVA && cantidad > 0) {
            saldo += cantidad;
        }
    }
    public abstract void retirar(double cantidad);
    public abstract void calcularComisionMensual();
    public double getSaldo() {
        return saldo;
    }
    public void bloquear() {
        estado = Estado.BLOQUEADA;
    }
    public void desbloquear() {
        estado = Estado.ACTIVA;
    }
    public void mostrarInformacion() {
        System.out.println("---------------------------");
        System.out.println("Cuenta: " + numeroCuenta);
        System.out.println("Titular: " + titular);
        System.out.println("Saldo: " + saldo);
        System.out.println("Estado: " + estado);
        System.out.println("---------------------------");
    }
}