//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        Estudiante estudiante1= new Estudiante("martha", 25,"programacion");
        Estudiante estudiante2= new Estudiante("pedro", 19, "ingenieria");

        estudiante1.saludar();
        estudiante1.mostrarInformacion();

        System.out.println("----------------");

        estudiante2.saludar();
        estudiante2.mostrarInformacion();
    }
}