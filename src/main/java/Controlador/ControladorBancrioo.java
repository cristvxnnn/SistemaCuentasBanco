/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.*;

/**
 *
 * @author crstc
 */
public class ControladorBancrioo {
        private Cuenta cuenta;
    
    public ControladorBancrioo() {
        this.cuenta = null;
    }
    
    public String crearCuenta(int numero, String nombre, double saldo, 
                               int dia, int mes, int anio, 
                               String tipo, double sobregiro) {
        Fecha fecha = new Fecha(dia, mes, anio);
        if (tipo.equals("Ahorros")) {
            cuenta = new CuentaAhorros(numero, nombre, saldo, fecha);
        } else {
            cuenta = new CuentaCorriente(numero, nombre, saldo, fecha, sobregiro);
        }
        return "Cuenta creada!\n" + cuenta.toString();
    }
    
    public String consignar(double monto) {
        if (cuenta == null) return "Primero crea una cuenta!";
        cuenta.consignar(monto);
        return "Consignacion exitosa!\nNuevo saldo: " + cuenta.getSaldo();
    }
    
    public String retirar(double monto) {
        if (cuenta == null) return "Primero crea una cuenta!";
        boolean exito = cuenta.retirar(monto);
        if (exito) {
            return "Retiro exitoso!\nNuevo saldo: " + cuenta.getSaldo();
        } else {
            return "Saldo insuficiente!";
        }
    }
    
    public String verDatos() {
        if (cuenta == null) return "Primero crea una cuenta!";
        return cuenta.toString();
    }
    
    public String verSaldo() {
        if (cuenta == null) return "Primero crea una cuenta!";
        return "Saldo actual: " + cuenta.getSaldo();
    }
    
}
