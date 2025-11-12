public class Alojamiento {

    private String codigo;
    private String nombre;
    private String ubicacion;
    private int capacidad;
    private double costoPorNoche;

    public Alojamiento(String codigo, String nombre, String ubicacion, int capacidad, double costoPorNoche) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.setCapacidad(capacidad);
        this.setCostoPorNoche(costoPorNoche);
    }

    public String getCodigo() {return codigo;}
    public String getNombre() {return nombre;}
    public String getUbicacion() {return ubicacion;}
    public int getCapacidad() {return capacidad;}
    public double getCostoPorNoche() {return costoPorNoche;}

    public void setCapacidad(int capacidad) {
        if (capacidad > 0) {
            this.capacidad = capacidad;
        } else {
            System.out.println("La capacidad debe ser un número positivo.");
        }
    }
    public void setCostoPorNoche(double costoPorNoche) {
        if (costoPorNoche >= 0) {
            this.costoPorNoche = costoPorNoche;
        } else {
            System.out.println("El costo no puede ser negativo.");
        }
    }

    public String mostrarDatos() {
        return "Alojamiento " + codigo + " - " + nombre + " - Ubicación: " + ubicacion + " - Capacidad: " + capacidad + " - personas $" + costoPorNoche + "/noche";
    }

    public String tipoAlojamiento() {
       return "Tipo de alojamiento no especificado.";
    }
}