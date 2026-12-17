/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Sandra
 */
public class modelo {
    private int edad;
    private String sexo;

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }
   
    public String verificacionVoto(){
        if((sexo.equals("Masculino")||sexo.equals("Femenino")||sexo.equals("Otro")) && edad>=18)
        {return "La persona puede votar";}
        else
        {return "La persona no puede votar";}
    
    }
}
    
    
    
    
    
    

