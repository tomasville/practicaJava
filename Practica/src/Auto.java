public class Auto extends Vehiculo {

    private int cantidadPasajeros;

    
    public Auto(String patente, String marca, int capacidad, int cantidadPasajeros) {
        super(patente, marca, capacidad);
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    public int getCantidadPasajeros() {
        return cantidadPasajeros;
    }
    
    public void setCantidadPasajeros(int cantidadPasajeros) {
        this.cantidadPasajeros = cantidadPasajeros;
    }
    
    @Override
    public void mostrarDatos() {
        super.mostrarDatos();
        System.out.println("Auto " + getMarca() + " Pasajeros: " + this.cantidadPasajeros);
    }
}
