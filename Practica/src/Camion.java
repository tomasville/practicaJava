public class Camion extends Vehiculo {
    private double capacidadCarga;
    
    public double getCapacidadCarga() {
        return capacidadCarga;
    }

    public void setCapacidadCarga(double capacidadCarga) {
        this.capacidadCarga = capacidadCarga;
    }

    public Camion(String patente, String marca, double capacidad, double capacidadCarga) {
        super(patente, marca, capacidad);
    }

    @Override
    public void mostrarDatos(){
        super.mostrarDatos();
        System.out.println("Camion: " + getMarca() + " Capacidad de carga: " + this.capacidadCarga);
    }

}
