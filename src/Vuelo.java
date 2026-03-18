public class Vuelo {
    //atributos: encapsulados
    String origen;
    String destino;
    String fecha;
    int pasajeros;

    //constructor por defecto
    public Vuelo(){
        destino = "";
        origen = "";
        fecha = "";
        pasajeros = 0;
    }

    //constructor con parámetros
    public Vuelo(String origen, String destino, String fecha, int pasajeros){
        this.destino = destino;
        this.origen = origen;
        this.fecha = fecha;
        this.pasajeros = pasajeros;
    }

    //getters

    public String getDestino(){
        return this.destino;
    }

    public String getOrigen(){
        return this.origen;
    }

    public String getFecha(){
        return this.fecha;
    }

    public int getPasajeros(){
        return this.pasajeros;
    }


}
