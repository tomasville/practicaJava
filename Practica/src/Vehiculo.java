public class Vehiculo {
    private String patente;
    private String marca;
    private double capacidad;

    public Vehiculo(String patente, String marca, double capacidad){
        this.patente = patente;
        this.marca = marca;
        this.capacidad = capacidad;
    }

    public String getPatente(){
        return patente;
    }

    public void setPatente(String patente){
        this.patente = patente;
    }

    public String getMarca(){
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public double getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public void mostrarDatos(){
        System.out.println("Patente: " + this.patente + "\nMarca: " + this.marca + "\nCapacidad: " + this.capacidad);
    }
    
}
