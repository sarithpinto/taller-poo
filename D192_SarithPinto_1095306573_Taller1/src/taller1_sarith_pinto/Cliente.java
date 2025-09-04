package taller1_sarith_pinto;

public class Cliente extends Persona{
    //atributos

    protected String email;
    private long numCelular;

    //métodos - funciones

    public Cliente(){}
    public Cliente(int cc, char genero, String nombre, String apellido, String email, long numCelular){
        super(cc, genero, nombre, apellido);
        this.email = email;
        this.numCelular = numCelular;
    }
    public String InformacionCliente(){
        String infoCliente = null;
        return infoCliente;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public long getNumCelular() {
        return numCelular;
    }

    public void setNumCelular(long numCelular) {
        this.numCelular = numCelular;
    }
}
