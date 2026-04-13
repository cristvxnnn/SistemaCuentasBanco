/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Modelo;

/**
 *
 * @author crstc
 */
public class CuentaCorriente extends Cuenta {
    private double cupoSobregiro;
    
    public CuentaCorriente(int numero, String nombreDueño, double saldo, 
                           Fecha fechaApertura, double cupoSobregiro) {
        super(numero, nombreDueño, saldo, fechaApertura);
        this.cupoSobregiro = cupoSobregiro;
    }
    
    @Override
    public boolean retirar(double monto) {
        if (monto > saldo + cupoSobregiro) {
            return false;
        }
        saldo -= monto;
        return true;
    }
    
  
    public boolean retirar(double monto, boolean forzar) {
        if (forzar) {
            saldo -= monto;
            return true;
        }
        return retirar(monto);
    }
    
    public double getCupoSobregiro() { return cupoSobregiro; }
    public void setCupoSobregiro(double cupoSobregiro) { this.cupoSobregiro = cupoSobregiro; }
    
    @Override
    public String toString() {
        return super.toString() + "\nTipo: Corriente\nCupo sobregiro: " + cupoSobregiro;
    }
}
