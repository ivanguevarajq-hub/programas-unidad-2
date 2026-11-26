/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hilos;

/**
 *
 * @author eldru
 */
public class FactorialThread extends Thread {
   private Long n;
   private Double resultado;
   
   public FactorialThread(Long n){
       this.n = n;
   }
   @Override
   public void run(){
       Factorial factorial = new Factorial();
       resultado = factorial.calcular(this.n);
   }
   public Double getResult(){
       return resultado;
   }
}
