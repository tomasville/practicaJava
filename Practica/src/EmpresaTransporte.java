public class EmpresaTransporte {
    private String nombre;
    private Vehiculo[] flota;
    private int totalVehiculos;

    public EmpresaTransporte(String nombre, int maximoFlota) {
        this.nombre = nombre;
        this.flota = new Vehiculo[maximoFlota];
        this.totalVehiculos = 0;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Vehiculo[] getFlota() {
        return flota;
    }
    public void setFlota(Vehiculo[] flota) {
        this.flota = flota;
    }

    public int getTotalVehiculos() {
        return totalVehiculos;
    }
    public void setTotalVehiculos(int totalVehiculos) {
        this.totalVehiculos = totalVehiculos;
    }
    
    public void agregarVehiculo(Vehiculo v){
        if(this.totalVehiculos < this.flota.length){
            this.flota[this.totalVehiculos] = v;
            this.totalVehiculos++;
        } else {
            System.out.println("La flota esta llena");
        }

    }

    public void mostrarFlota(){
        for (int i = 0; i < this.totalVehiculos; i++){
            this.flota[i].mostrarDatos();
            System.out.println("-------------------------");
        }

    }

    public double calcularCapacidadTotal(){
        double capacidadTotal = 0;
        for (int i = 0; i < this.totalVehiculos; i++){
            capacidadTotal += this.flota[i].getCapacidad();
        }
        return capacidadTotal;
            
    }

    public void ordenarPorCapacidad(){
        for (int i = 0; i < this.totalVehiculos; i++){
            int indiceDelMaximo = i;
            for (int j = i + 1; j < this.totalVehiculos; j++){
                if(this.flota[j].getCapacidad() > this.flota[indiceDelMaximo].getCapacidad()){
                    indiceDelMaximo = j;
                }
            }

            Vehiculo temp = this.flota[indiceDelMaximo];
            this.flota[indiceDelMaximo] = temp;
        }

        System.out.println("Flota ordenada por capacidad de mayor a menor.");
        this.mostrarFlota();
        System.out.println("-------------------------");
    }
    
    public void buscarPorTipo(String tipo){
        for (int i = 0; i < this.totalVehiculos; i++){
            Vehiculo v = this.flota[i];
            if (tipo.equalsIgnoreCase("Auto") && v instanceof Auto){
                v.mostrarDatos();
                System.out.println("-------------------------");
            }
            else if(tipo.equalsIgnoreCase("Camion") && v instanceof Camion){
                v.mostrarDatos();
                System.out.println("-------------------------");
            }
        }
    }
    
}
