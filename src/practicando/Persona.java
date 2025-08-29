/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicando;

/**
 *
 * @author USRVI-LC3
 */
public class Persona {
    private String nombre;
    private int rut;
    private int edad;

    public Persona(String nombre, int rut, int edad) {
        this.nombre = nombre;
        this.rut = rut;
        this.edad = edad;
    }

    public Persona() {
    }
    
    

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getRut() {
        return rut;
    }

    public void setRut(int rut) {
        this.rut = rut;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

   public void mostrarInfo(){
       System.out.println("Nombre : " + nombre +  " Edad: " + edad + " Rut: " + rut);
       
   }
}
