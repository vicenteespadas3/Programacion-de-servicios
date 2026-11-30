public class Cliente {

    private static final int TOTAL_VEHICULOS = 6;


    public static void main(String[] args) {
        Cruce cruce = new Cruce();

        try{

        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }

    public static void SemaforoNorte() {
    }

    public static void SemaforoEste() {

    }

    public static void SemaforoOeste() {

    }
    /*
    Respuesta a la pregunta del punto 5.
    Que solo despertaria al ultimo proceso dormido, sin embargo con notifyAll
    despierta a todos los procesos para que comprueben su estado, si es su turno y si no
    se vuelvan a dormir.
     */
}
