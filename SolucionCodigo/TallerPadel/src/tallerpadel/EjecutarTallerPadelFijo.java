package tallerpadel;

import java.util.ArrayList;

public class EjecutarTallerPadelFijo {

    public static void main(String[] args) {

        ArrayList<PartidoPadel> partidos = new ArrayList<>();
        partidos.add(new PartidoPadel("Garcia / Martinez", "Lopez / Ruiz", 2, 1, "15/05/2025"));
        partidos.add(new PartidoPadel("Fernandez / Torres", "Sanchez / Diaz", 2, 0, "15/05/2025"));
        partidos.add(new PartidoPadel("Perez / Gomez", "Jimenez / Moreno", 1, 2, "16/05/2025"));
        partidos.add(new PartidoPadel("Garcia / Martinez", "Fernandez / Torres", 2, 2, "17/05/2025"));

        System.out.println("=== Partidos ingresados ===");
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

        GestorPadel gestorBinario = new GestorPadelBinario();
        gestorBinario.guardarPartidos(partidos);

        GestorPadel gestorTexto = new GestorPadelTexto();
        gestorTexto.guardarPartidos(partidos);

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
