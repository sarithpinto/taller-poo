package taller1_sarith_pinto;

public class PosiblesClientes {

    //atributos

    protected short cantPosiblesClientes;
    private Cliente [] listaClientes;
    private Vehiculo [] listaVehiculo;

    //métodos - funciones

    public PosiblesClientes(short maxCantPosiblesClientes){
        //this.cantPosiblesClientes = 0
        // Agregación - instancio o especifico el tamaño del arreglo del atributo listaClientes
        this.listaClientes = new Cliente[maxCantPosiblesClientes];
    }
    public void incluirPosibleCliente(Cliente cliente, Vehiculo vehiculo){
        System.out.println("info cliente numero ");
    }
    public void informacionPosiblesClientes(){}

}
