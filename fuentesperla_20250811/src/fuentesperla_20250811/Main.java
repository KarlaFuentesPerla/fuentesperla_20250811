/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fuentesperla_20250811;

/**
 *
 * @author UFG
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    
    //VARIABLES GLOBALES
    public static int horasEnUnDia = 24;
    public static int segundosEnUnaHora = 3600;   
    public static int segundosEnUnMinuto = 60;
            
    public static void main(String[] args) 
    {
        // TODO code application logic here
        
        //VARIABLE LOCAL
        int segundosTotales = 91111;
        
        //SE ASIGNA LA VARIABLE DIAS
        int dias = calcularDias(segundosTotales);
        
        //SE ASIGNA VALOR A LOS SEGUNDOS EXCEDENTES O RESTANTES
        //CALCULAR LOS DIAS
        int segundosRestantesDespuesDeExtraerDias = obtenerSegundosRestantesDespuesDeExtraerDias(segundosTotales);
        //SE ASIGNA VALOR A LA VARIABLE HORAS A PATIR DE LOS SEGUNDOS EXCEDENTES DEL CÁLCULO DE DÍAS
        int horas = calcularHoras(segundosRestantesDespuesDeExtraerDias);
        //SE ASIGNA VALOR A PATIR DE LOS SEGUNDOS EXCEDENTES DEL CÁLCULO DE HORAS
        int segundosRestantesDespuesDeExtraerHoras = obtenerSegundosRestantesDespuesDeExtraerHoras(segundosRestantesDespuesDeExtraerDias);
        //SE ASIGNA VALOR A PATIR DE LOS MINUTOS EXCEDENTES DEL CÁLCULO DE HORAS
        int minutos = calcularMinutos (segundosRestantesDespuesDeExtraerHoras);
        //LOS SEGUNDOS RESTANTES DESPUÉS DE CADA CÁLCULO
        int segundosFinales = obtenerSegundosRestantesDespuesDeExtraerMinutos (segundosRestantesDespuesDeExtraerHoras);
        
        //SALIDA
        System.out.println("Usted ha solicitado calcular los días, horas, minuos y segundos a partir de un úmero mayor a 86400");
        System.out.println("Usted ha indicado el valor actual de segundos como: "+segundosTotales);
        System.out.println("Dias: "+dias);
        System.out.println("Horas: "+horas);
        System.out.println("Minutos: "+minutos);
        System.out.println("Segundos: "+segundosFinales);
        System.out.println(dias);
        
        
    }
    /*MÓDUL PARA CALCULAR LA CAN TIDAD DE DIAS*/
    public static int calcularDias(int segundosTotales){
        return segundosTotales/ (Main.horasEnUnDia*Main.segundosEnUnaHora);
    }
    
    /*MÓDULO PARA CALCULAR LOS SEGUNDOS RESTANTES AL EXTRAER LOS DÍAS*/
    public static int obtenerSegundosRestantesDespuesDeExtraerDias (int segundosTotales){
        return segundosTotales % (Main.horasEnUnDia*Main.segundosEnUnaHora);
    }
    
    /*MÓDULO PARA CALCULAR LAS HORAS*/
    public static int calcularHoras(int segundosRestantes){
        return segundosRestantes/Main.segundosEnUnaHora;
    }
    
    /*MODULO PARA CALCULAR LOS SEGUNDOS RESTANTES DESPUÉS DE EXTRAER LAS HORAS*/
    public static int obtenerSegundosRestantesDespuesDeExtraerHoras(int segundosRestantes){
        return segundosRestantes % Main.segundosEnUnaHora;
    }
    
    /*MÓDULO PARA CALCULAR LA CANTIDAD DE MINUTOS A PARTIR DE LOS SEGUNDOS RESTANTES*/
    public static int calcularMinutos(int segundosRestantes){
        return segundosRestantes/Main.segundosEnUnMinuto;
    }
    
    /*MÓDULO PARA CALCULAE LOS SEGUNDOS RESTANTES DE TODA LA OPERACIÓN*/
    public static int obtenerSegundosRestantesDespuesDeExtraerMinutos(int segundosRestantes){
        return segundosRestantes%Main.segundosEnUnMinuto;
    }
}
