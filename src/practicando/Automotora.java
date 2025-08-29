/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practicando;

/**
 *
 * @author USRVI-LC3
 */
public class Automotora {
    String id;
    Persona Persona;
    Auto auto;

    public Automotora(String id, Persona Persona, Auto auto) {
        this.id = id;
        this.Persona = Persona;
        this.auto = auto;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Persona getPersona() {
        return Persona;
    }

    public void setPersona(Persona Persona) {
        this.Persona = Persona;
    }

    public Auto getAuto() {
        return auto;
    }

    public void setAuto(Auto auto) {
        this.auto = auto;
    }
    
    public void registrarPrestamo(Persona persona, Auto auto ){
        if(persona.getEdad() >= 18){
            System.out.println("se ha realizado el registro ");
            System.out.println("de la persona ");
            persona.mostrarInfo();
            System.out.println("El vehiculo prestado es ");
            auto.mostrarInforAuto();
        }else{
            System.out.println("No se puede hacer el prestamo del auto ");
            auto.mostrarInforAuto();
        }
        
    }
}
