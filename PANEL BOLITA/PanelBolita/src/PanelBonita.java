import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

public class PanelBonita extends JPanel implements MouseMotionListener, MouseListener {
    int x = 100;
    int y = 100;

    JLabel labelCoordenadas;
    JLabel labelGanaste; //******PAULINA HORTA TAMAYO****
    boolean arrastrando = false;

    public PanelBonita(JLabel labelCoordenadas, JLabel labelGanaste) {
        this.labelCoordenadas = labelCoordenadas;
        this.labelGanaste = labelGanaste;

        addMouseMotionListener(this);
        addMouseListener(this);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(arrastrando ? Color.BLUE : Color.MAGENTA);
        g.fillOval(x, y, 30, 30);
    }

    @Override
    public void mousePressed(MouseEvent e) {
        int dx = e.getX() - x;
        int dy = e.getY() - y;

        if (Math.sqrt(dx * dx + dy * dy) <= 15) {
            arrastrando = true;
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        if (arrastrando) {
            x = e.getX();
            y = e.getY();
            labelCoordenadas.setText("x=" + x + ", y=" + y);

            if (Math.abs(x - 100) < 10 && Math.abs(y - 100) < 10) {
                labelGanaste.setText("¡Felicidades Ganaste!");
            } else {
                labelGanaste.setText("");
            }

            repaint();
        }
    }

    @Override public void mouseReleased(MouseEvent e) {
        arrastrando = false;
        repaint();//******PAULINA HORTA TAMAYO****
    }

    // Métodos vacíos necesarios
    @Override public void mouseMoved(MouseEvent e) {}
    @Override public void mouseEntered(MouseEvent e) {}
    @Override public void mouseExited(MouseEvent e) {}
    @Override public void mouseClicked(MouseEvent e) {}

    // 👇 Método main integrado en Programa04
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Arrastra el círculo");
        ventana.setSize(400, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);

        JLabel labelCoordenadas = new JLabel("Coordenadas");
        labelCoordenadas.setBounds(10, 10, 200, 30);
        ventana.add(labelCoordenadas); 

        JLabel labelGanaste = new JLabel("");
        labelGanaste.setBounds(10, 40, 200, 30);
        ventana.add(labelGanaste);//******PAULINA HORTA TAMAYO****

        PanelBonita panel = new PanelBonita(labelCoordenadas, labelGanaste);
        panel.setBounds(0, 80, 400, 300);
        panel.setBackground(Color.WHITE);
        ventana.add(panel);

        ventana.setVisible(true);
    }
}
