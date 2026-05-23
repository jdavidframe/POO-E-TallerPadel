package tallerpadel;

import java.util.ArrayList;
import java.util.Scanner;

public class EjecutarTallerPadelTeclado {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        ArrayList<PartidoPadel> partidos = new ArrayList<>();
        String parejaLocal, parejaVisitante, fecha;
        int setesLocal, setesVisitante, n, opc;
        boolean bandera = true;

        System.out.println("Ingrese la cantidad de partidos que desea registrar:");
        n = entrada.nextInt();

        System.out.println("Iniciando ingreso de datos...");

        do {
            for (int i = 0; i < n; i++) {
                entrada.nextLine();
                System.out.println("Ingrese el nombre de la pareja local:");
                parejaLocal = entrada.nextLine();
                System.out.println("Ingrese el nombre de la pareja visitante:");
                parejaVisitante = entrada.nextLine();
                System.out.println("Ingrese los sets ganados por la pareja local:");
                setesLocal = entrada.nextInt();
                System.out.println("Ingrese los sets ganados por la pareja visitante:");
                setesVisitante = entrada.nextInt();
                entrada.nextLine();
                System.out.println("Ingrese la fecha del partido (DD/MM/YYYY):");
                fecha = entrada.nextLine();
                partidos.add(new PartidoPadel(parejaLocal, parejaVisitante,
                                              setesLocal, setesVisitante, fecha));
            }

            System.out.println("Desea ingresar otro partido?");
            System.out.println("[1] para si");
            System.out.println("[0] para no");
            opc = entrada.nextInt();
            if (opc == 1) {
                System.out.println("Nuevo ingreso de datos...");
                System.out.println("Ingrese la cantidad de partidos a registrar:");
                n = entrada.nextInt();
            } else {
                System.out.println("Cerrando ingreso de datos...");
                bandera = false;
            }
        } while (bandera);

        GestorPadel gestorBinario = new GestorPadelBinario();
        gestorBinario.guardarPartidos(partidos);

        GestorPadel gestorTexto = new GestorPadelTexto();
        gestorTexto.guardarPartidos(partidos);

        System.out.println("\n=== Reporte de Partidos ===");
        for (int i = 0; i < partidos.size(); i++) {
            System.out.printf("Partido %d: %s vs %s | Marcador: %d-%d | Ganador: %s | Fecha: %s%n",
                    (i + 1),
                    partidos.get(i).getParejaLocal(),
                    partidos.get(i).getParejaVisitante(),
                    partidos.get(i).getSetesLocal(),
                    partidos.get(i).getSetesVisitante(),
                    partidos.get(i).getGanador(),
                    partidos.get(i).getFecha());
        }

        System.out.println("\n=== Partidos recuperados desde archivo BINARIO ===");
        ArrayList<PartidoPadel> cargadosBinario = gestorBinario.cargarPartidos();
        for (int i = 0; i < cargadosBinario.size(); i++) {
            System.out.printf("Partido %d: %s vs %s | Marcador: %d-%d | Ganador: %s%n",
                    (i + 1),
                    cargadosBinario.get(i).getParejaLocal(),
                    cargadosBinario.get(i).getParejaVisitante(),
                    cargadosBinario.get(i).getSetesLocal(),
                    cargadosBinario.get(i).getSetesVisitante(),
                    cargadosBinario.get(i).getGanador());
        }

        System.out.println("\n=== Partidos recuperados desde archivo TEXTO ===");
        ArrayList<PartidoPadel> cargadosTexto = gestorTexto.cargarPartidos();
        for (int i = 0; i < cargadosTexto.size(); i++) {
            System.out.printf("Partido %d: %s vs %s | Marcador: %d-%d | Ganador: %s%n",
                    (i + 1),
                    cargadosTexto.get(i).getParejaLocal(),
                    cargadosTexto.get(i).getParejaVisitante(),
                    cargadosTexto.get(i).getSetesLocal(),
                    cargadosTexto.get(i).getSetesVisitante(),
                    cargadosTexto.get(i).getGanador());
        }

    }

}
