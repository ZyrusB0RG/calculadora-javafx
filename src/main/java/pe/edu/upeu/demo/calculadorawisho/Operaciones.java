package pe.edu.upeu.demo.calculadorawisho;

public class Operaciones {

    //Metodo sumar
 public double sumar(double a, double b) {
     return  a + b;

 }

 //Metodo restar
     public  double restar(double a, double b){
     return a - b;
     }

     //Metodo multiplicar
    public double multiplicar(double a, double b){
     return  a * b;
    }

    //Metodo dividir
    public double dividir(double a, double b){

     if (b == 0) {
         throw new RuntimeException("Error. No se puede dividir entre cero");
     }
     return a / b;
    }

}
