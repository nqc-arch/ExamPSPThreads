package gestionhotel;

public class Habitacion {

    private int numHabitacion;
    private boolean ocupada;
    private boolean limpia;

    public Habitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
        this.ocupada = false;
        this.limpia = false;
    }

    public int getNumHabitacion() {
        return numHabitacion;
    }

    public void setNumHabitacion(int numHabitacion) {
        this.numHabitacion = numHabitacion;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }

    public boolean isLimpia() {
        return limpia;
    }

    public void setLimpia(boolean limpia) {
        this.limpia = limpia;
    }
}
