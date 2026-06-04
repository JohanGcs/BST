/*
 BSTApp.java
 Interfaz gráfica con importaciones normales de Swing.
*/

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class BSTApp extends JFrame {
    private BSTLogic logica;
    private JTextArea salida;
    private JButton btnGenerar, btnRecorridos, btnPropiedades;

    public BSTApp() {
        super("Generador BST - Sin librerías predefinidas");
        logica = new BSTLogic();
        initComponents();
    }

    private void initComponents() {
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLayout(new BorderLayout());

        // Panel superior
        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Generador de Árbol BST (25 números aleatorios 0..25)"));

        btnGenerar = new JButton("Generar árbol");
        btnRecorridos = new JButton("Recorridos y matrices");
        btnPropiedades = new JButton("Comprobar propiedades");
        top.add(btnGenerar);
        top.add(btnRecorridos);
        top.add(btnPropiedades);

        add(top, BorderLayout.NORTH);

        // Área de salida
        salida = new JTextArea();
        salida.setEditable(false);
        salida.setFont(new Font("Monospaced", Font.PLAIN, 11));
        add(new JScrollPane(salida), BorderLayout.CENTER);

        // Acciones
        btnGenerar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                generarArbol();
            }
        });
        btnRecorridos.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarRecorridosYMatrices();
            }
        });
        btnPropiedades.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                mostrarPropiedades();
            }
        });
    }

    private void generarArbol() {
        logica = new BSTLogic();
        salida.setText("");
        int cantidad = 25;
        salida.append("Generando 25 números aleatorios en rango 0..25 e insertando en BST.\n\n");
        int[] ins = logica.generarAleatoriosEInsertar(cantidad, 0, 25);
        if (ins.length == 0) salida.append("No se insertó ningún valor (posibles duplicados).\n");
        else {
            salida.append("Valores insertados (orden de inserción):\n");
            for (int v : ins) salida.append(v + " ");
            salida.append("\n\nTotal insertados: " + ins.length + " nodos (sin duplicados).\n");
        }
    }

    private void mostrarRecorridosYMatrices() {
        if (logica.raiz == null) {
            salida.append("\nEl árbol está vacío. Genera uno primero.\n");
            return;
        }
        int[] pre = logica.recorridoPreorden();
        int[] in = logica.recorridoInorden();
        int[] post = logica.recorridoPostorden();

        salida.append("\nRecorridos simples:\n");
        salida.append("Preorden:  " + arrayToString(pre) + "\n");
        salida.append("Inorden:   " + arrayToString(in) + "\n");
        salida.append("Postorden: " + arrayToString(post) + "\n");

        salida.append("\n=== MATRIZ 1: INORDEN (arriba) y PREORDEN (costado) ===\n");
        salida.append(construirMatrizConCostado(in, pre));

        salida.append("\n=== MATRIZ 2: INORDEN (arriba) y POSTORDEN (costado) ===\n");
        salida.append(construirMatrizConCostado(in, post));
    }

    private String construirMatrizConCostado(int[] arriba, int[] costado) {
        StringBuilder sb = new StringBuilder();

        // Primera fila: encabezado inorden
        sb.append("    ");
        for (int v : arriba) {
            sb.append(String.format("%4d", v));
        }
        sb.append("\n");

        // Línea separadora
        sb.append("    ");
        for (int i = 0; i < arriba.length; i++) {
            sb.append("----");
        }
        sb.append("\n");

        // Filas con valores del costado
        for (int i = 0; i < costado.length; i++) {
            int valorCostado = costado[i];
            sb.append(String.format("%4d|", valorCostado));

            for (int j = 0; j < arriba.length; j++) {
                int valorArriba = arriba[j];
                if (valorCostado == valorArriba) {
                    sb.append(String.format("%4d", valorCostado));
                } else {
                    sb.append("   .");
                }
            }
            sb.append("|\n");
        }

        // Línea separadora final
        sb.append("    ");
        for (int i = 0; i < arriba.length; i++) {
            sb.append("----");
        }
        sb.append("\n");

        sb.append("\n");
        return sb.toString();
    }

    private void mostrarPropiedades() {
        if (logica.raiz == null) {
            salida.append("\nEl árbol está vacío. Genera uno primero.\n");
            return;
        }
        boolean lleno = logica.esLleno();
        boolean perfecto = logica.esPerfecto();
        boolean completo = logica.esCompleto();
        boolean isomorfo = logica.esIsomorfo();

        salida.append("\nPropiedades del árbol:\n");
        salida.append("Lleno (full): " + (lleno ? "Sí" : "No") + "\n");
        salida.append("Perfecto:      " + (perfecto ? "Sí" : "No") + "\n");
        salida.append("Completo:      " + (completo ? "Sí" : "No") + "\n");
        salida.append("Isomorfo/simétrico respecto a su espejo: " + (isomorfo ? "Sí" : "No") + "\n");
    }

    private String arrayToString(int[] a) {
        if (a == null || a.length == 0) return "[]";
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < a.length; i++) {
            sb.append(a[i]);
            if (i < a.length - 1) sb.append(", ");
        }
        sb.append("]");
        return sb.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                BSTApp app = new BSTApp();
                app.setVisible(true);
            }
        });
    }
}