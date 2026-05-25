/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.geopuntos;

/**
 *
 * @author ALUMNO-016
 */
public class GeoPuntos {
    static Punto pa=new Punto(5,7);
    static Punto pb=new Punto(4,5);
    
    public static CalculaDisMed g1=new CalculaDisMed(pa,pb);
  

    public static void main(String[] args) {
        System.out.println("Distancia Media");
        System.out.println(g1.distancia());
        
        Punto pMed=g1.puntoMed();
        System.out.println(g1.toString());
        System.out.println(pMed.toString());
    }
}
