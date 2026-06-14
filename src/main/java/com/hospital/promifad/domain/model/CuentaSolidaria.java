// CuentaSolidaria.java
package com.hospital.promifad.domain.model;

public class CuentaSolidaria {
    private double saldo;

    public CuentaSolidaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() { 
        return this.saldo; 
    }

    public boolean retirar(double monto) {
        if (this.saldo >= monto) {
            this.saldo -= monto;
            return true;
        }
        return false;
    }

    public void depositar(double monto) {
        this.saldo += monto;
    }
}