package alber;

public class HiloContador extends Thread{
    private ContadorCaracteres contador;
    private String texto;
    private TiposContador tipo;

    public HiloContador(ContadorCaracteres contador, String texto, TiposContador tipo) {
        this.contador = contador;
        this.texto = texto;
        this.tipo = tipo;
    }
    /*la lógica de esto es dividir el texto a chars e ir comprobando uno a uno que tipo es cada
    * no se si se podrá hacer directamente con String pero los metodos de la clase Character ayudan bastante*/
    public void run(){
        char[] caracteres = texto.toCharArray();
        for (int i = 0; i < caracteres.length; i++) {
            //comprueba el tipo, y dependiendo de eso comprueba si el character es de ese tipo, y suma el contador en caso de true
            switch (tipo){
                case TiposContador.NUMERO:
                    if(Character.isDigit(caracteres[i])){
                        contador.incNum();
                     }
                    break;

                case TiposContador.MAYUSCULA:
                    if(Character.isUpperCase(caracteres[i])){
                        contador.incMayus();
                    }
                    break;

                case TiposContador.MINUSCULA:
                    if(Character.isLowerCase(caracteres[i])){
                        contador.incMinus();
                    }
                    break;
            }
        }
        /*No se si habrá una manera más limpia de hacer este sout, se lo preguntaré al nacho*/
        switch (tipo) {
            case TiposContador.NUMERO:
                System.out.println("Hilo: " + tipo.toString() + ", han salido " + contador.getContadorNum() + " elementos.");
                break;

            case TiposContador.MAYUSCULA:
                System.out.println("Hilo: " + tipo.toString() + ", han salido " + contador.getContadorMayus() + " elementos.");
                break;

            case TiposContador.MINUSCULA:
                System.out.println("Hilo: " + tipo.toString() + ", han salido " + contador.getContadorMinus() + " elementos.");
                break;
        }

    }
}
