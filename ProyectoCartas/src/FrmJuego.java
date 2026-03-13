import javax.swing.*;
import java.awt.*;

public class FrmJuego extends JFrame 
{
    private Jugador jugador = new Jugador();
    private JPanel pnlCartas = new JPanel(null);

    public FrmJuego() 
    {
        setTitle("Ejercicio 4 - Taller evaluativo");
        setSize(950, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        
        JButton btnRepartir = new JButton("Repartir");
        JButton btnVerificar = new JButton("Verificar");
        JPanel pnlBotones = new JPanel();
        pnlBotones.add(btnRepartir);
        pnlBotones.add(btnVerificar);
        
        add(pnlBotones, BorderLayout.NORTH);
        add(pnlCartas, BorderLayout.CENTER);

        btnRepartir.addActionListener(e -> 
        {
            jugador.repartir();
            jugador.dibujar(pnlCartas);
        });

        btnVerificar.addActionListener(e -> 
        {
            JOptionPane.showMessageDialog(this, jugador.analizarMano());
        });
    }

    public static void main(String[] args) 
    {
        new FrmJuego().setVisible(true);
    }
}