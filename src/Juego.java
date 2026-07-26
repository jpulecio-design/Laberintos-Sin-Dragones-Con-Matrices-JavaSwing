
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class Juego extends JPanel {

    Laberinto laberinto = new Laberinto();
    Personaje personaje = new Personaje();
    public static int nivel = 1;

    public Juego() {

        addKeyListener(new KeyListener() {
            @Override
            public void keyTyped(KeyEvent e) {

            }

            @Override
            public void keyPressed(KeyEvent e) {
                personaje.teclaPresionada(e);
            }

            @Override
            public void keyReleased(KeyEvent e) {

            }

        });
        setFocusable(true);
    }

    public void paint(Graphics grafico) {
        super.paint(grafico);
        laberinto.paint(grafico);
        personaje.paint(grafico);

    }

    public static int cambiarNivel() {
        return nivel++;
    }

    public static int obtieneNivel() {
        return nivel;
    }
    

    public static void main(String[] args) {
        JOptionPane.showMessageDialog(null, "LABERINTOS SIN DRAGONES"
                + "\nOprima la tecla ENTER jugar.");
        JFrame miVentana = new JFrame("Laberintos Sin Dragones");
        Juego game = new Juego();
        miVentana.add(game);
        miVentana.setSize(920, 540);
        miVentana.setLocation(200, 100);
        miVentana.setVisible(true);
        miVentana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        while (true) {
            try {
                Thread.sleep(10);
            } catch (InterruptedException ex) {
                Logger.getLogger(Juego.class.getName()).log(Level.SEVERE, null, ex);
            }
            miVentana.repaint();

            if (obtieneNivel() > 3) {
                JOptionPane.showMessageDialog(null, "Has completado el juego papu:v"
                        + "\n+10 lince");
                System.exit(0);
            }
        }
    }
}
