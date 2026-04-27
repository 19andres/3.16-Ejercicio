import java.util.Scanner;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import javax.swing.JOptionPane;
public class PruebaFrecuencias {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Ingrese nombre:");
        String nombre = sc.nextLine();
        System.out.println("Ingrese apellido:");
        String apellido = br.readLine();
        int dia = Integer.parseInt(JOptionPane.showInputDialog("Dia de nacimiento:"));
        int mes = Integer.parseInt(JOptionPane.showInputDialog("Mes de nacimiento:"));
        int anio = Integer.parseInt(JOptionPane.showInputDialog("Año de nacimiento:"));
        FrecuenciasCardiacas persona = new FrecuenciasCardiacas(nombre, apellido, dia, mes, anio);
        String resultado = "DATOS\n"
                + "Nombre: " + persona.getNombre() + " " + persona.getApellido() + "\n"
                + "Fecha: " + persona.getDia() + "/" + persona.getMes() + "/" + persona.getAnio() + "\n"
                + "Edad: " + persona.calcularEdad() + "\n"
                + "Frecuencia maxima: " + persona.frecuenciaMaxima() + "\n"
                + "Frecuencia esperada: " + persona.frecuenciaEsperada();
        JOptionPane.showMessageDialog(null, resultado);
        sc.close();
    }
}
