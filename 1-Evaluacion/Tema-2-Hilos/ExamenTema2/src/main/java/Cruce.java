public class Cruce {

    private final int NORTE = 0;
    private final int ESTE = 1;
    private final int OESTE = 2;

    private final int VEHICULOS_POR_FASE = 2;
    private int[] esperandoVia ;



    public synchronized int llegar(int via){

        return via;
    }

    public synchronized boolean esperarTurno(int via){

        return false;
    }

    public synchronized void pasarVehiculo(int via){

    }

    public synchronized void cederTurno(int via){
    }


}
