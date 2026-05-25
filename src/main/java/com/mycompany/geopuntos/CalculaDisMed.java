/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.geopuntos;

/**
 *
 * @author ALUMNO-016
 */
public class CalculaDisMed {
    private Punto p1;
    private Punto p2;


    public CalculaDisMed() {
    }

    public CalculaDisMed(Punto p1, Punto p2) {
        this.p1 = p1;
        this.p2 = p2;
    }

    public Punto getP1() {
        return p1;
    }

    public void setP1(Punto p1) {
        this.p1 = p1;
    }

    public Punto getP2() {
        return p2;
    }

    public void setP2(Punto p2) {
        this.p2 = p2;
    }
        public float distancia()
    {
        float d;
        d=(float)(Math.sqrt(Math.pow(this.p2.getX()-this.p1.getX(),2)+this.p2.getX()*this.p2.getX()));
        return d;
    }

        public Punto puntoMed()
        {
            Punto pM=new Punto();
            pM.setX((this.p1.getX()+this.p2.getX())/2);
            pM.setY((this.p1.getY()+this.p2.getY())/2);
            return pM;
        }
    @Override
    public String toString() {
        return "CalculaDisMed{" + "p1=" + p1 + ", p2=" + p2 + '}';
    }
    
    
}
