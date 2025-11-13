package alber;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ContadorCaracteres contador = new ContadorCaracteres();
        /*AQUI LA CADENA QUE QUIERAS PONER**/
        String cadena = "NACHO el ejercicio me ha quedado TREmendo 132342";

        HiloContador hiloNums = new HiloContador(contador,cadena,TiposContador.NUMERO);
        HiloContador hiloMayus = new HiloContador(contador,cadena,TiposContador.MAYUSCULA);
        HiloContador hiloMinus = new HiloContador(contador,cadena,TiposContador.MINUSCULA);

        hiloNums.start();
        hiloMayus.start();
        hiloMinus.start();

        hiloNums.join();
        hiloMayus.join();
        hiloMinus.join();

        System.out.println("Programa finalizado");
    }
}