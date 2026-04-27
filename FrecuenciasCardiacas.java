public class FrecuenciasCardiacas {
    private String nombre;
    private String apellido;
    private int dia;
    private int mes;
    private int anio;
    public FrecuenciasCardiacas(String nombre, String apellido, int dia, int mes, int anio) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dia = dia;
        this.mes = mes;
        this.anio = anio;
    }
    // SET
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
    public void setDia(int dia) { this.dia = dia; }
    public void setMes(int mes) { this.mes = mes; }
    public void setAnio(int anio) { this.anio = anio; }
    // GET
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public int getDia() { return dia; }
    public int getMes() { return mes; }
    public int getAnio() { return anio; }
    // Calcular edad
    public int calcularEdad() {
        int anioActual = 2024; // puedes cambiarlo
        return anioActual - anio;
    }
    // Frecuencia máxima
    public int frecuenciaMaxima() {
        return 220 - calcularEdad();
    }
    // Rango esperado
    public String frecuenciaEsperada() {
        double min = frecuenciaMaxima() * 0.50;
        double max = frecuenciaMaxima() * 0.85;
        return min + " - " + max;
    }
}
