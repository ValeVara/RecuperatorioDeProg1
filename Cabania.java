public class Cabania extends Alojamiento {

    private boolean tieneChimenea;
    private double superficie;

    public Cabania(String codigo, String nombre, String ubicacion, int capacidad, double costoPorNoche, boolean tieneChimenea, double superficie) {
        super(codigo, nombre, ubicacion, capacidad, costoPorNoche);
        this.tieneChimenea = tieneChimenea;
        this.superficie = superficie;
    }

    public boolean tieneChimenea() {return tieneChimenea;}
    public void setTieneChimenea(boolean tieneChimenea) {this.tieneChimenea = tieneChimenea;}
    public double getSuperficie() {return superficie;}
    public void setSuperficie(double superficie) {this.superficie = superficie;}


    @Override
    public String mostrarDatos() {
        String chimeneaInfo = tieneChimenea ? "Sí" : "No";
        return "Cabania " + getCodigo() + " - " + getNombre() + " - Ubicación: " + getUbicacion() + " - Capacidad: " + getCapacidad() + " personas" + " - $" + getCostoPorNoche() + "/noche" + " - Chimenea: " + chimeneaInfo + " - Superficie: " + getSuperficie() + " m2";
    }
    
}
