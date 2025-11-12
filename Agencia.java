public class Agencia {

    private String nombre;
    private Alojamiento[] alojamientos;
    private int cantidadActual;
    
    private static final int MAX_ALOJAMIENTOS = 10; 

    public Agencia(String nombre) {
        this.nombre = nombre;
        this.alojamientos = new Alojamiento[MAX_ALOJAMIENTOS];
        this.cantidadActual = 0;
    }

    public void agregarAlojamiento(Alojamiento a) {
        if (this.cantidadActual < MAX_ALOJAMIENTOS) {
            this.alojamientos[this.cantidadActual] = a;
            this.cantidadActual++;
            System.out.println("- Alojamiento '" + a.getNombre() + "' agregado.-");
        } else {
            System.out.println("Error: limite alcanzado '" + a.getNombre());
        }
    }

    public void mostrarAlojamientos() {
        System.out.println("--- Alojamientos en " + this.nombre + " (" + this.cantidadActual + ") ---");
        for (int i = 0; i < this.cantidadActual; i++) {
            System.out.println(this.alojamientos[i].mostrarDatos());
        }
    }

    public int calcularCapacidadTotal() {
        int capacidadTotal = 0;
        for (int i = 0; i < this.cantidadActual; i++) {
            capacidadTotal += this.alojamientos[i].getCapacidad();
        }
        return capacidadTotal;
    }
    public void ordenarPorCapacidad() {
        for (int i = 0; i < this.cantidadActual - 1; i++) {
            for (int j = 0; j < this.cantidadActual - 1 - i; j++) {
                if (this.alojamientos[j].getCapacidad() < this.alojamientos[j + 1].getCapacidad()) {   
                    Alojamiento aux = this.alojamientos[j];
                    this.alojamientos[j] = this.alojamientos[j + 1];
                    this.alojamientos[j + 1] = aux;
                }
            }
        }
        System.out.println("Alojamientos ordenados por capacidad (Mayor a Menor).");
    }
    public void buscarPorTipo(String tipo) {
        System.out.println("--- Buscando alojamientos de tipo: '" + tipo + "' ---");
        boolean encontrados = false;
        
        for (int i = 0; i < this.cantidadActual; i++) {

            String tipoActual = this.alojamientos[i].tipoAlojamiento();

            if (tipoActual == tipo) {
                System.out.println(this.alojamientos[i].mostrarDatos());
                encontrados = true;
            }
        }
        
        if (!encontrados) {
            System.out.println("No se encontraron alojamientos de ese tipo.");
        }
    }
}
