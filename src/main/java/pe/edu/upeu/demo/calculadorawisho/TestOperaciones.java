package pe.edu.upeu.demo.calculadorawisho;

public class TestOperaciones {

    public static void main(String[] args){

        //Se realizan las operaciones

        Operaciones op = new Operaciones();
        // Para restar
        System.out.println(op.restar(10, 5));
        //Para sumar
        System.out.println(op.sumar(5, 3));
        //Multiplicar
        System.out.println(op. multiplicar(5, 0));

        //Para dividir
        try {
            System.out.println(op. dividir(10, 0));
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

    }

}
