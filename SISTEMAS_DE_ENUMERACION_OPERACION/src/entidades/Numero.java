/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author fenix
 */
public class Numero {

    private char base;
    private String cuerpo;

    public Numero(char base, String cuerpo) {
        this.base = base;
        this.cuerpo = cuerpo;
    }

    public char getBase() {
        return base;
    }

    public void setBase(char base) {
        this.base = base;
    }

    public String getCuerpo() {
        return cuerpo;
    }

    public void setCuerpo(String cuerpo) {
        this.cuerpo = cuerpo;
    }

    @Override
    public String toString() {
        return cuerpo + base;
    }

    public static Numero numeroCasting(String numeroString) {
        char tipo = numeroString.toLowerCase().charAt(numeroString.length() - 1);

        String cuerpo = numeroString.toLowerCase();

        switch (tipo) {
            case 'b':
                cuerpo = cuerpo.substring(0, cuerpo.length() - 1);
                for (char c : cuerpo.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return null;
                    }
                    if (Character.getNumericValue(c) >= 2) {
                        return null; 
                    }
                }
                break;
            case 'q':
            case 'o':
                cuerpo = cuerpo.substring(0, cuerpo.length() - 1);
                for (char c : cuerpo.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return null;
                    }
                    if (Character.getNumericValue(c) >= 8) {
                        return null;
                    }
                }
                break;

            case 'h':
                cuerpo = cuerpo.substring(0, cuerpo.length() - 1);
                for (char c : cuerpo.toCharArray()) {
                    if ((c < 'a' || c > 'f') && !Character.isDigit(c)) {
                        return null;
                    }
                }
                break;

            case 'd':
                cuerpo = cuerpo.substring(0, cuerpo.length() - 1);
                for (char c : cuerpo.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return null;
                    }
                }
                break;
            default:
                if (!Character.isDigit(tipo)) {
                    return null;
                }

                for (char c : cuerpo.toCharArray()) {
                    if (!Character.isDigit(c)) {
                        return null;
                    }
                }
                tipo = 'd';
                
                break;
        }

        return new Numero(tipo, cuerpo);
    }

    private int obtenerRadix(char base) {
        switch (Character.toLowerCase(base)) {
            case 'b':
                return 2;
            case 'o':
            case 'q':
                return 8;
            case 'h':
                return 16;
            case 'd':
                return 10;
            default:
                return 10;
        }
    }

    public Numero convertirBinario(Numero fuente) {
        int radixOrigen = obtenerRadix(fuente.getBase());

        long valorDecimal = Long.parseLong(fuente.getCuerpo(), radixOrigen);

        String cuerpoBinario = Long.toBinaryString(valorDecimal);

        return new Numero('b', cuerpoBinario);
    }

    public Numero convertirHexadecimal(Numero fuente) {
        int radixOrigen = obtenerRadix(fuente.getBase());

        long valorDecimal = Long.parseLong(fuente.getCuerpo(), radixOrigen);

        String cuerpoHex = Long.toHexString(valorDecimal);

        return new Numero('h', cuerpoHex);
    }

    public Numero convertirOctal(Numero fuente) {
        int radixOrigen = obtenerRadix(fuente.getBase());

        long valorDecimal = Long.parseLong(fuente.getCuerpo(), radixOrigen);

        String cuerpoOctal = Long.toOctalString(valorDecimal);

        return new Numero('o', cuerpoOctal);
    }

    public Numero convertirDecimal(Numero fuente) {
        int radixOrigen = obtenerRadix(fuente.getBase());

        long valorDecimal = Long.parseLong(fuente.getCuerpo(), radixOrigen);

        String cuerpoDecimal = String.valueOf(valorDecimal);

        return new Numero('d', cuerpoDecimal);

    }

}
