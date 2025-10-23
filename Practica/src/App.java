public class App {
    public static void main(String[] args){
        EmpresaTransporte miEmpresa = new EmpresaTransporte("veloz", 4);
        
        Vehiculo auto1 = new Auto("AA234BC", "Fiat Uno", 5, 0);
        Vehiculo auto2 = new Auto("JJJ555", "Peugeot 208", 4, 0);
        Vehiculo camion1 = new Camion("OP456TR", "Scania R450", 25.5, 100.9);
        Vehiculo camion2 = new Camion("ZZ987AA", "Volvo FH", 30.0, 100.2);
        
        miEmpresa.agregarVehiculo(auto1);
        miEmpresa.agregarVehiculo(auto2);
        miEmpresa.agregarVehiculo(camion1);
        miEmpresa.agregarVehiculo(camion2);
        System.out.println("Flota de la empresa: ");
        System.out.println("-------------------------");
        miEmpresa.mostrarFlota();
        System.out.println("-------------------------");
        System.out.println("Capacidad total de la flota: " + miEmpresa.calcularCapacidadTotal());
        System.out.println("-------------------------");
        miEmpresa.buscarPorTipo("Auto");
        System.out.println("-------------------------");
        miEmpresa.buscarPorTipo("Camion");
        System.out.println("-------------------------");
        miEmpresa.ordenarPorCapacidad();
        System.out.println("-------------------------");
    }
}
