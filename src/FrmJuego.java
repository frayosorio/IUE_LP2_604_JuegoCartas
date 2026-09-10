import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {

    // variables globales ( variables de clase)
    private JPanel pnlJugador1, pnlJugador2;
    private JTabbedPane tpJugadores;
    private Jugador jugador1 = new Jugador();
    private Jugador jugador2 = new Jugador();

    // metodo constructor
    public FrmJuego() {
        setSize(500, 300);
        setTitle("Juguemos al Apuntado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 470, 200);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 255, 0));
        tpJugadores.add("Martin Estrada Contreras", pnlJugador1);

        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 255, 255));
        tpJugadores.add("Raul Vidal", pnlJugador2);

        // eventos
        /*
         * btnRepartir.addActionListener(evento -> {
         * repartir();
         * });
         */

        btnRepartir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evento) {
                repartir();
            }
        });

        btnVerificar.addActionListener(evento -> {
            verificar();
        });
    }

    private void repartir() {
        jugador1.repartir();
        jugador1.mostrar(pnlJugador1);

        jugador2.repartir();
        jugador2.mostrar(pnlJugador2);
    }

    private void verificar() {
        String mensaje = "";
        switch (tpJugadores.getSelectedIndex()) {
            case 0:
                mensaje = jugador1.getGrupos();
                break;
            case 1:
                mensaje = jugador2.getGrupos();
                break;
        }
        if(!mensaje.isEmpty()){
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }
}
