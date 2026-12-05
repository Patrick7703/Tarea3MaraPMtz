public class RegistroSensor {
    private int idSensor;
    private double temperatura;
    private boolean activo;
    private char zona;
    private String ubicacion;
    private String marcaTiempo;

    public RegistroSensor(int idSensor, double temperatura, boolean activo, char zona, String ubicacion, String marcaTiempo) {
        this.idSensor = idSensor;
        this.temperatura = temperatura;
        this.activo = activo;
        this.zona = zona;
        this.ubicacion = ubicacion;
        this.marcaTiempo = marcaTiempo;
    }

    public int getIdSensor() {
        return idSensor;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public boolean isActivo() {
        return activo;
    }

    public char getZona() {
        return zona;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public String getMarcaTiempo() {
        return marcaTiempo;
    }

    @Override
    public String toString() {
        return String.format("Sensor #%d [Zona %c - %s] | Temp: %.2f°C | Activo: %b | Fecha: %s",
                idSensor, zona, ubicacion, temperatura, activo, marcaTiempo);
    }
}