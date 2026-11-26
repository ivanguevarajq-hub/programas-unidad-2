/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;

import entidades.Numero;

/**
 *
 * @author IVAN GUEVARA
 */
public class Suma {

    private Numero n1;
    private Numero n2;

    public Suma(Numero n1, Numero n2){
        this.n1 = n1;
        this.n2 = n2;
    }
    
    
    public long decimal(Numero n) {
    Numero x = n.convertirDecimal(n);
    return Long.parseLong(x.getCuerpo());
}

    public long suma() {

        return decimal(n1) + decimal(n2);

    }

    public Numero resultado1() {

        char c1 = n1.getBase();

        switch (c1) {
            case 'b':
                return new Numero(c1, Long.toBinaryString(suma()));

            case 'o':
            case 'q':
                return new Numero(c1, Long.toOctalString(suma()));

            case 'h':

                return new Numero(c1, Long.toHexString(suma()));

            case 'd':

                return new Numero(c1, String.valueOf(suma()));
        }
        return null;
    }

    public Numero resultado2() {

        char c2 = n2.getBase();

        switch (c2) {
            case 'b':
                return new Numero(c2, Long.toBinaryString(suma()));

            case 'o':
            case 'q':
                return new Numero(c2, Long.toOctalString(suma()));

            case 'h':

                return new Numero(c2, Long.toHexString(suma()));

            case 'd':

                return new Numero(c2, String.valueOf(suma()));
        }
        return null;

    }

}
