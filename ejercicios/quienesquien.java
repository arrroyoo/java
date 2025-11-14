import java.util.Scanner;

public class quienesquien {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce tu genero: ");
        String genero = sc.nextLine();

        System.out.print("Introduce color de ojos: ");
        String ojos = sc.nextLine().toLowerCase();

        System.out.print("Introduce tu color de pelo: ");
        String pelo = sc.nextLine().toLowerCase();

        String persona = "No encontrada";

        if (genero.equals("h") && ojos.equals("marrones") && pelo.equals("rubio")) {
            persona = "Luis";

        } else if (genero.equals("m") && ojos.equals("azules") && pelo.equals("moreno")) {
            persona = "Sara";

        } else if (genero.equals("h") && ojos.equals("verdes") && pelo.equals("moreno")) {
            persona = "Eduardo";

        } else if (genero.equals("h") && ojos.equals("marrones") && pelo.equals("castaño")) {
            persona = "Carlos";

        } else if (genero.equals("m") && ojos.equals("marrones") && pelo.equals("rubio")) {
            persona = "Vanesa";

        } else if (genero.equals("m") && ojos.equals("azules") && pelo.equals("moreno")) {
            persona = "Clara";

        } else if (genero.equals("h") && ojos.equals("verdes") && pelo.equals("castaño")) {
            persona = "Juan";

        }

        System.out.println("La persona es: " + persona);

    }
}
