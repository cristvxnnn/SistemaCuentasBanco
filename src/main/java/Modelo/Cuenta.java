/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author crstc
 */
public abstract class Cuenta {
    protected int numero;
    protected String nombreDueño;
    protected double saldo;
    protected Fecha fechaApertura;
    
    public Cuenta(int numero, String nombreDueño, double saldo, Fecha fechaApertura) {
        this.numero = numero;
        this.nombreDueño = nombreDueño;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
    }
    
    public void consignar(double monto) {
        this.saldo += monto;
    }
    
    public abstract boolean retirar(double monto);
    
    public double getSaldo() { 
        return saldo; 
    }
    public int getNumero() { 
        return numero; 
    }
    public String getnombreDueño() { 
        return nombreDueño; 
    }
    public Fecha getFechaApertura() { 
        return fechaApertura; 
    }
    public void setNumero(int numero) { 
        this.numero = numero; 
    }
    public void setnombreDueño(String nombreDueño) { 
        this.nombreDueño = nombreDueño; 
    }
    public void setSaldo(double saldo) { 
        this.saldo = saldo; 
    }
    public void setFechaApertura(Fecha fechaApertura) { 
        this.fechaApertura = fechaApertura; 
    }
    
    @Override
    public String toString() {
        return "Numero: " + numero + "\nDueño: " + nombreDueño + 
               "\nSaldo: " + saldo + "\nFecha apertura: " + fechaApertura.toString();
    }
}