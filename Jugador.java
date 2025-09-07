import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int SEPARACION = 40;
    private final int MARGEN = 10;
    private Carta[] cartas = new Carta[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            cartas[i] = new Carta(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        int posicion = MARGEN;
        JLabel[] lblCartas = new JLabel[TOTAL_CARTAS];
        int z = 0;
        for (Carta carta : cartas) {
            lblCartas[z] = carta.mostrar(pnl, posicion, MARGEN);
            posicion += SEPARACION;
            z++;
        }

        z = lblCartas.length - 1;
        for (JLabel lbl : lblCartas) {
            pnl.setComponentZOrder(lbl, z);
            z--;
        }

        pnl.repaint();
    }

    public String getGrupos() {
        String resultado = "";

        boolean[] usado = new boolean[TOTAL_CARTAS];

        // BLOQUE 1: PARES, TERNAS, CUARTAS
        resultado += "GRUPOS DE IGUAL NOMBRE\n";
        int[] contadores = new int[NombreCarta.values().length];
        for (Carta carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        for (int p = 0; p < contadores.length; p++) {
            int contador = contadores[p];
            if (contador >= 2) {
                String tipoGrupo = (contador == 2) ? "Par" : (contador == 3) ? "Terna" : "Cuarta";
                resultado += tipoGrupo + " de " + NombreCarta.values()[p] + ":\n";
                for (int i = 0; i < TOTAL_CARTAS; i++) {
                    if (cartas[i].getNombre().ordinal() == p && !usado[i]) {
                        resultado += "- " + cartas[i] + "\n";
                        usado[i] = true;
                    }
                }
            }
        }
        resultado += "\n";

        // BLOQUE 2: ESCALERAS POR PINTA
        resultado += "ESCALERAS POR PINTA\n";
        for (Pinta pinta : Pinta.values()) {
            for (int i = 0; i < TOTAL_CARTAS; i++) {
                if (usado[i] || cartas[i].getPinta() != pinta) continue;

                int valor = cartas[i].getNombre().ordinal();
                int[] indices = new int[TOTAL_CARTAS];
                indices[0] = i;
                int len = 1;

                for (int j = 0; j < TOTAL_CARTAS; j++) {
                    if (i == j || usado[j]) continue;
                    if (cartas[j].getPinta() == pinta && cartas[j].getNombre().ordinal() == valor + len) {
                        indices[len] = j;
                        len++;
                    }
                }

                if (len >= 3) {
                    resultado += "Escalera de " + pinta + ":\n";
                    for (int k = 0; k < len; k++) {
                        int idx = indices[k];
                        resultado += "- " + cartas[idx] + "\n";
                        usado[idx] = true;
                    }
                }
            }
        }
        resultado += "\n";

        // BLOQUE 3: CARTAS SOBRANTES
        resultado += "CARTAS SOBRANTES\n";
        int puntos = 0;
        for (int i = 0; i < TOTAL_CARTAS; i++) {
            if (!usado[i]) {
                resultado += "- " + cartas[i] + "\n";
                int v = cartas[i].getNombre().ordinal();
                if (v == 0 || v >= 10) puntos += 10;
                else puntos += v + 1;
            }
        }
        resultado += "\n";

        // BLOQUE 4: PUNTAJE FINAL
        resultado += "PUNTAJE FINAL\n";
        resultado += "Total de puntos = " + puntos + "\n";

        return resultado;
    }
}
