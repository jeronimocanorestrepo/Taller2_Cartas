import java.awt.Image;
import java.util.Random;
import javax.swing.*;

public class Carta
{
    private int indice;
    public Carta(Random r) 
    {
        this.indice = r.nextInt(52) + 1;
    }

    public Pinta obtenerPinta() 
    {
        if (indice <= 13) return Pinta.TREBOL;
        if (indice <= 26) return Pinta.PICA;
        if (indice <= 39) return Pinta.CORAZON;
        return Pinta.DIAMANTE;
    }

    public NombreCarta obtenerNombre() 
    {
        int lugar = (indice - 1) % 13;
        return NombreCarta.values()[lugar];
    }

    public int obtenerValor() 
    {
        NombreCarta n = obtenerNombre();
        if (n == NombreCarta.AS || n == NombreCarta.JACK || 
            n == NombreCarta.QUEEN || n == NombreCarta.KING) 
        {
            return 10;
        }
        return n.ordinal() + 1;
    }

    public void mostrar(JPanel pnl, int x, int y) 
    {
        String ruta = "imagenes/CARTA" + indice + ".JPG"; 
        ImageIcon imagenOriginal = new ImageIcon(ruta);
        Image reducida = imagenOriginal.getImage().getScaledInstance(80, 100, Image.SCALE_SMOOTH);
        JLabel etiqueta = new JLabel(new ImageIcon(reducida));
        etiqueta.setBounds(x, y, 80, 100);

        pnl.add(etiqueta);
        pnl.repaint();
        pnl.revalidate();
    }
}