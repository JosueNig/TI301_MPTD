package unidad1.proglineal;

import javax.swing.*;
import java.awt.*;

public class SimplexGUI extends JFrame {

    public SimplexGUI() {
        setTitle("Calculadora de Simplex");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        
        // Aquí agregarías los componentes como JTextArea para la entrada,
        // JButton para calcular y otro JTextArea para la salida.
        
        setLayout(new BorderLayout());
        JTextArea info = new JTextArea();
        info.setEditable(false);
        add(info, BorderLayout.CENTER);
    }

    public static void main(String[] args) {
        // Esto asegura que la GUI se cree en el hilo correcto
        SwingUtilities.invokeLater(() -> {
            SimplexGUI gui = new SimplexGUI();
            gui.setVisible(true);
        });
    }
}
