public class Hotel extends Alojamiento {

    private int cantidadEstrellas;

    public Hotel(String codigo, String nombre, String ubicacion, int capacidad, double costoPorNoche, int cantidadEstrellas) {
        super(codigo, nombre, ubicacion, capacidad, costoPorNoche);
        this.cantidadEstrellas = cantidadEstrellas;
    }

    public int getCantidadEstrellas() {
        return cantidadEstrellas;
    }

    public void setCantidadEstrellas(int cantidadEstrellas) {
        this.cantidadEstrellas = cantidadEstrellas;
    }

    @Override
    public String mostrarDatos() {
        return "Hotel " + getCodigo() + " - " + getNombre() + " (" + this.cantidadEstrellas + " estrellas)" + " - Ubicación: " + getUbicacion() + " - Capacidad: " + getCapacidad() + " personas" + " - $" + getCostoPorNoche() + "/noche";
    }

}