import java.util.*;
import javax.swing.*;

public class Jugador 
{
    private Carta[] misCartas = new Carta[10];
    private Random random = new Random();

    public void repartir() 
    {
        for (int i = 0; i < 10; i++) 
        {
            misCartas[i] = new Carta(random);
        }
    }

    public String analizarMano() 
    {
        String resultado = "--- REPORTE DE JUEGO ---\n";
        resultado += revisarEscaleras() + "\n";
        resultado += "Puntos totales (sueltas): " + contarPuntos();
        return resultado;
    }

    private String revisarEscaleras() 
    {
        String res = "Escaleras encontradas: ";
        boolean huboAlgo = false;

        for (Pinta p : Pinta.values()) 
        {
            ArrayList<Integer> numeros = new ArrayList<>();
            for (Carta c : misCartas) 
            {
                if (c.obtenerPinta() == p) 
                {
                    numeros.add(c.obtenerNombre().ordinal());
                }
            }
            
            Collections.sort(numeros);
            
            int cont = 1;
            for (int i = 0; i < numeros.size() - 1; i++) 
            {
                if (numeros.get(i + 1) == numeros.get(i) + 1) 
                {
                    cont++;
                } else if (cont < 2) 
                {
                    cont = 1;
                }
            }

            if (cont >= 2) 
            {
                res += p + " (" + cont + " cartas). ";
                huboAlgo = true;
            }
        }

        if (huboAlgo) return res;
        else return "No salieron escaleras.";
    }

    private int contarPuntos() 
    {
        int suma = 0;
        int[] conteo = new int[13];

        for (Carta c : misCartas) 
        {
            conteo[c.obtenerNombre().ordinal()]++;
        }

        for (Carta c : misCartas) 
        {
            if (conteo[c.obtenerNombre().ordinal()] == 1) 
            {
                suma += c.obtenerValor();
            }
        }
        return suma;
    }

    public void dibujar(JPanel pnl) 
    {
        pnl.removeAll();
        int posX = 10;
        for (Carta c : misCartas) 
        {
            c.mostrar(pnl, posX, 20);
            posX += 85;
        }
    }
}