//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {

        EstudianteLicenciatura estudiante1=
                new EstudianteLicenciatura("Martha", 25,"Programacion", "5");
        EstudianteLicenciatura estudiante2=
                new EstudianteLicenciatura("Pedro", 19, "Ingenieria", "2");
        EstudianteMaestria estudiante3 =
                new EstudianteMaestria("Arleth", 30, "Tecnologia", "Inteligencia Artificial");

        estudiante1.mostrarInformacion();

        System.out.println("----------------");

        estudiante2.mostrarInformacion();

        System.out.println("----------------");

        estudiante3.mostrarInformacion();
    }

}