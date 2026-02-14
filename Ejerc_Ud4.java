package Entornos;

/**
 * Clase que representa una cuenta bancaria y permite gestionar su saldo.
 * * @author Manu (o tu nombre real)
 * @version 1.0
 */
class CCuenta {
    private String nombre;
    private double saldo;

    /**
     * Constructor para crear una nueva cuenta.
     * * @param nombre El nombre del titular de la cuenta.
     * @param saldo El saldo inicial con el que se abre la cuenta.
     */
    public CCuenta(String nombre, double saldo){
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public double getSaldo() { return saldo; }
    public void setSaldo(double saldo) { this.saldo = saldo; }

    /**
     * Aumenta el saldo de la cuenta sumando la cantidad indicada.
     * * @param cantidad El dinero que se va a ingresar en la cuenta.
     */
    public void ingresar(double cantidad) {
        saldo = saldo + cantidad;
    }
}

/**
 * Clase principal que arranca nuestro programa.
 */
public class Ejerc_Ud4 {
    
    public static void main(String[] args) {
        // Creamos la cuenta1
        CCuenta cuenta1 = new CCuenta("Manu", 123.5);
        
        // Llamamos al método extraído para operar con ella
        operativa_cuenta(cuenta1, 500f); 
    }

    /**
     * Método que engloba la operativa básica de una cuenta: 
     * muestra el estado inicial, realiza un ingreso y muestra el estado final.
     * * @param cuenta El objeto CCuenta sobre el que vamos a realizar las operaciones.
     * @param cantidad La cantidad de dinero que queremos ingresar (tipo float).
     */
    public static void operativa_cuenta(CCuenta cuenta, float cantidad) {
        System.out.println("Nombre: " + cuenta.getNombre()); 
        System.out.println("Saldo inicial: " + cuenta.getSaldo());
        
        cuenta.ingresar(cantidad);

        System.out.println("Saldo tras el ingreso: " + cuenta.getSaldo());
    }
}