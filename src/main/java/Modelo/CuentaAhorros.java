/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author crstc
 */
public class CuentaAhorros extends Cuenta {

    public CuentaAhorros(int numero, String nombreDueño, double saldo, Fecha fechaApertura) {
        super(numero, nombreDueño, saldo, fechaApertura);
    }

    @Override
    public boolean retirar(double monto) {
        if (monto > saldo) {
            return false;
        }
        saldo -= monto;
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + "\nTipo: Ahorros";
    }

}
