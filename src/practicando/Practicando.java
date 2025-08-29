/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practicando;

import java.util.Scanner;

/**
 *
 * @author USRVI-LC3
 */
public class Practicando {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        //Bandera 
        boolean salir = false;
        Persona persona2 = new Persona("Pedro", 111111, 18);
        Auto auto2 = new Auto("Audi", 2024);
        Persona persona3 = new Persona();
        Auto auto3 = new Auto();
        
        
        while(!salir){
            
            System.out.println("Menu");
            System.out.println("1.- Agregar usuario ");
            System.out.println("2.- Agregar Auto ");
            System.out.println("3.- Registrar prestamo ");
            System.out.println("4.- Salir ");
            
            int opcion = teclado.nextInt();
            teclado.nextLine(); //sirve para limpiar el buffer 
            
            switch(opcion){
                case 1:
                    System.out.println("Ingresa el nombre :");
                    String nombre = teclado.nextLine();
                    persona3.setNombre(nombre);
                    System.out.println("Ingresa el rut ");
                    int rut = teclado.nextInt();
                    persona3.setRut(rut);
                    System.out.println("Ingresa la edad ");
                    int edad = teclado.nextInt();
                    persona3.setEdad(edad);
                    System.out.println("Usuario creado ");
                    break;
                case 2:
                    System.out.println("Ingresa marca ");
                    String marca = teclado.nextLine();
                    auto3.setMarca(marca);
                    System.out.println("Ingresa el año del auto ");
                    int anio = teclado.nextInt();
                    auto3.setAnio(anio);
                    System.out.println("vehiculo almacenado ");
                    break;
                    
                case 3:
                    persona3.mostrarInfo();
                    auto3.mostrarInforAuto();
                    
                    //System.out.println("Registro de prestamo ");
                    //Automotora automotora = new Automotora("001A", persona3, auto3);
                    //automotora.registrarPrestamo(persona3, auto3);
                    break;
               
                case 4:
                    
                    System.out.println("Saliendo : ");
                    salir = true;
                    break;
            
            }
                
            
            
            
            
        }
        
        
    }
    
}
