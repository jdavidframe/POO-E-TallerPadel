package tallerpadel;

import java.io.*;
import java.util.ArrayList;


public class GestorPadelBinario implements GestorPadel {

    private final String rutaArchivo = "datos/partidos_binario.dat";

    @Override
    public void guardarPartidos(ArrayList<PartidoPadel> partidos) {
        new File("datos").mkdirs();
        try (FileOutputStream fos = new FileOutputStream(rutaArchivo);
             BufferedOutputStream bos = new BufferedOutputStream(fos);
             ObjectOutputStream oos = new ObjectOutputStream(bos)) {

            oos.writeObject(partidos);
            System.out.println("[BINARIO] Guardados " + partidos.size()
                    + " partido(s) en: " + rutaArchivo);

        } catch (IOException e) {
            System.err.println("[ERROR BINARIO] No se pudo guardar: " + e.getMessage());
        }
    }

    @Override
    @SuppressWarnings("unchecked")
    public ArrayList<PartidoPadel> cargarPartidos() {
        File archivo = new File(rutaArchivo);
        if (!archivo.exists()) {
            System.out.println("[BINARIO] Archivo no encontrado: " + rutaArchivo);
            return new ArrayList<>();
        }

        try (FileInputStream fis = new FileInputStream(archivo);
             BufferedInputStream bis = new BufferedInputStream(fis);
             ObjectInputStream ois = new ObjectInputStream(bis)) {

            ArrayList<PartidoPadel> partidos = (ArrayList<PartidoPadel>) ois.readObject();
            System.out.println("[BINARIO] Cargados " + partidos.size()
                    + " partido(s) desde: " + rutaArchivo);
            return partidos;

        } catch (InvalidClassException e) {
            System.err.println("[ERROR BINARIO] Version de clase incompatible: " + e.getMessage());
        } catch (ClassNotFoundException e) {
            System.err.println("[ERROR BINARIO] Clase no reconocida: " + e.getMessage());
        } catch (IOException e) {
            System.err.println("[ERROR BINARIO] Error de lectura: " + e.getMessage());
        }

        return new ArrayList<>();
    }

}
