/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Acceso.DTO;


public class DatosDTO {

    private int ID;
    private String Nombre;
    private int Edad;
    private String Correo;
        
    public DatosDTO(int id, String nombre, int edad, String correo) {
        this.ID = id;
        this.Nombre = nombre;
        this.Edad = edad;
        this.Correo = correo;
    }

    public int getId() {
        return ID;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getEdad() {
        return Edad;
    }
    
    public String getCorreo() {
        return Correo;
    }
}