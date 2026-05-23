package tallerpadel;

import java.io.*;
import java.util.ArrayList;

public class GestorPadelTexto implements GestorPadel {

    private final String rutaArchivo = "datos/partidos_texto.txt";
    private static final String DELIMITADOR_REGEX = "\\|";

    @Override
    public void guardarPartidos(ArrayList<PartidoPadel> partidos) {
        new File("datos").mkdirs();
        try (FileWriter fw = new FileWriter(rutaArchivo, false);
             BufferedWriter bw = new BufferedWriter(fw)) {

            bw.write("# TALLER PADEL - Registro de partidos");
            bw.newLine();
            bw.write("# Formato: parejaLocal|parejaVisitante|setesLocal|setesVisitante|fecha");
            bw.newLine();

            for (PartidoPadel p : partidos) {
                bw.write(p.toString());  
                bw.newLine();
            }

            System.out.println("[TEXTO] Guardados " + partidos.size()
                    + " partido(s) en: " + rutaArchivo);

        } catch (IOException e) {
            System.err.println("[ERROR TEXTO] No se pudo guardar: " + e.getMessage());
        }
    }

    @Override
    public ArrayList<PartidoPadel> cargarPartidos() {
        ArrayList<PartidoPadel> partidos = new ArrayList<>();
        File archivo = new File(rutaArchivo);

        if (!archivo.exists()) {
            System.out.println("[TEXTO] Archivo no encontrado: " + rutaArchivo);
            return partidos;
        }

        try (FileReader fr = new FileReader(archivo);
             BufferedReader br = new BufferedReader(fr)) {

            String linea;
            int numLinea = 0;

            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (linea.startsWith("#") || linea.trim().isEmpty()) continue;

                String[] partes = linea.split(DELIMITADOR_REGEX);

                if (partes.length != 5) {
                    System.err.println("[AVISO TEXTO] Linea " + numLinea + " ignorada: " + linea);
                    continue;
                }

                try {
                    String parejaLocal     = partes[0].trim();
                    String parejaVisitante = partes[1].trim();
                    int setesLocal         = Integer.parseInt(partes[2].trim());
                    int setesVisitante     = Integer.parseInt(partes[3].trim());
                    String fecha           = partes[4].trim();
                    partidos.add(new PartidoPadel(parejaLocal, parejaVisitante,
                                                  setesLocal, setesVisitante, fecha));
                } catch (NumberFormatException e) {
                    System.err.println("[AVISO TEXTO] Error en campo numerico, linea "
                            + numLinea + ": " + e.getMessage());
                }
            }

            System.out.println("[TEXTO] Cargados " + partidos.size()
                    + " partido(s) desde: " + rutaArchivo);

        } catch (IOException e) {
            System.err.println("[ERROR TEXTO] Error de lectura: " + e.getMessage());
        }

        return partidos;
    }

}
