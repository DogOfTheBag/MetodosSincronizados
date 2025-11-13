package alber;

public class ContadorCaracteres {
    /*Contador para cada tipo de char, y el monitor que necesitamos para sincronizar los metodos y que no explote al contar*/
    private int contadorNum;
    private int contadorMayus;
    private int contadorMinus;
    private final Object monitor = new Object();
    //incrementador de contadores y getters
    public void incNum() {
        synchronized (monitor) {
            contadorNum++;
        }
    }

    public void incMayus() {
        synchronized (monitor) {
            contadorMayus++;
        }
    }

    public void incMinus() {
        synchronized (monitor) {
            contadorMinus++;
        }
    }

    public int getContadorNum() {
        return contadorNum;
    }

    public int getContadorMayus() {
        return contadorMayus;
    }

    public int getContadorMinus() {
        return contadorMinus;
    }
}
