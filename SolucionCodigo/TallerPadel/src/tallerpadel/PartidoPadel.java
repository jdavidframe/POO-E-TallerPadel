package tallerpadel;

import java.io.Serializable;

public class PartidoPadel implements Serializable {

    private static final long serialVersionUID = 1L;

    private String parejaLocal;
    private String parejaVisitante;
    private int setesLocal;
    private int setesVisitante;
    private String fecha;

    public PartidoPadel(String parejaLocal, String parejaVisitante,
                        int setesLocal, int setesVisitante, String fecha) {
        this.parejaLocal = parejaLocal;
        this.parejaVisitante = parejaVisitante;
        this.setesLocal = setesLocal;
        this.setesVisitante = setesVisitante;
        this.fecha = fecha;
    }

    public String getParejaLocal() {
        return parejaLocal;
    }

    public void setParejaLocal(String parejaLocal) {
        this.parejaLocal = parejaLocal;
    }

    public String getParejaVisitante() {
        return parejaVisitante;
    }

    public void setParejaVisitante(String parejaVisitante) {
        this.parejaVisitante = parejaVisitante;
    }

    public int getSetesLocal() {
        return setesLocal;
    }

    public void setSetesLocal(int setesLocal) {
        this.setesLocal = setesLocal;
    }

    public int getSetesVisitante() {
        return setesVisitante;
    }

    public void setSetesVisitante(int setesVisitante) {
        this.setesVisitante = setesVisitante;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getGanador() {
        if (setesLocal > setesVisitante) return parejaLocal;
        if (setesVisitante > setesLocal) return parejaVisitante;
        return "Empate";
    }

    @Override
    public String toString() {
        return parejaLocal + "|" + parejaVisitante + "|"
                + setesLocal + "|" + setesVisitante + "|" + fecha;
    }

}
