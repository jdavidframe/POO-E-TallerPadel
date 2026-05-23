package tallerpadel;

import java.util.ArrayList;

public interface GestorPadel {

    void guardarPartidos(ArrayList<PartidoPadel> partidos);

    ArrayList<PartidoPadel> cargarPartidos();

}
