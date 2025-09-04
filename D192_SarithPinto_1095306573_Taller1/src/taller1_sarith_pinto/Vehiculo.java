package taller1_sarith_pinto;

public class Vehiculo {

    //atributos

    private String marca, modelo;
    String traccionDelTra;
    protected byte canLlantas;
    protected Llanta [] llantas;

    //métodos - funciones

    public Vehiculo() {}

    public Vehiculo(String marca, String modelo, String traccionDelTra, byte maxCanLlantas ) {
        this.marca = marca;
        this.modelo = modelo;
        this.traccionDelTra = traccionDelTra;
        //this.canLlantas = 0;
        // Agregación - instancio o especifico el tamaño del arreglo del atributo llantas
        this.llantas = new Llanta[maxCanLlantas];
    }

    public void agregarLlanta(Llanta llanta) {}
    public String informacionVehiculo() {
        String infovehiculo = null;
        return infovehiculo;
    }
}
