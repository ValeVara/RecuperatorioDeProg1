public class App {

   /* - Ejecución de los métodos:
    - `mostrarAlojamientos()`
    - `ordenarPorCapacidad()`
    - `buscarPorTipo("Hotel")`
    - `calcularCapacidadTotal()`*/
    public static void main(String[] args) throws Exception {
        System.out.println("Sistema de Gestión de Alojamientos");

        Alojamiento alojamiento1 = new Alojamiento("A001", "Hotel Sol", "Playa", 4, 150.0);
        Alojamiento alojamiento2 = new Alojamiento("A002", "Cabañas Montaña", "Montaña", 6, 200.0);
        Hotel alojamiento3 = new Hotel("H001", "Hotel Luna", "Montaña", 3, 250.0, 5);
        Hotel alojamiento4 = new Hotel("H002", "Hotel Estrella", "Ciudad", 2, 180.0, 4);
        Cabania alojamiento5 = new Cabania("C001", "Cabaña Rústica", "Bosque", 5, 220.0, true, 80.0);
        Cabania alojamiento6 = new Cabania("C002", "Cabaña Moderna", "Lago", 4, 300.0, false, 100.0);
        Agencia agencia = new Agencia("Agencia de Viajes La Buena");

        agencia.agregarAlojamiento(alojamiento1);
        agencia.agregarAlojamiento(alojamiento2);
        agencia.agregarAlojamiento(alojamiento3);
        agencia.agregarAlojamiento(alojamiento4);
        agencia.agregarAlojamiento(alojamiento5);
        agencia.agregarAlojamiento(alojamiento6);

        agencia.mostrarAlojamientos();
        agencia.ordenarPorCapacidad();
        agencia.mostrarAlojamientos();
        agencia.buscarPorTipo("Hotel");
        int capacidadTotal = agencia.calcularCapacidadTotal();
        System.out.println("Capacidad total de todos los alojamientos: " + capacidadTotal + " personas.");
        

    }
}
