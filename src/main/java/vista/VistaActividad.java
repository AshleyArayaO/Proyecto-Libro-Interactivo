/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;

/**
 *
 * @author Thinkpad P52
 */
public class VistaActividad extends javax.swing.JFrame {

    private javax.swing.JPanel panelPreguntas;

    private java.util.ArrayList<javax.swing.ButtonGroup> gruposRespuestas = new java.util.ArrayList<>();

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(VistaActividad.class.getName());

    /**
     * Creates new form VistaActividad
     */
    public VistaActividad() {
        initComponents();

        panelPreguntas = new javax.swing.JPanel();

        panelPreguntas.setLayout(
                new javax.swing.BoxLayout(
                        panelPreguntas,
                        javax.swing.BoxLayout.Y_AXIS
                )
        );

        panelPreguntas.setBackground(
                new java.awt.Color(255, 255, 255)
        );

        jScrollPane1.setViewportView(panelPreguntas);

        jScrollPane1.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED
        );

    }

    public void addActividadListener(ActionListener listener) {

        btnCalificar.setActionCommand("CALIFICAR");
        btnCalificar.addActionListener(listener);

        btnMenu.setActionCommand("MENU");
        btnMenu.addActionListener(listener);

        btnsalir.setActionCommand("SALIR");
        btnsalir.addActionListener(listener);
    }

    public void mostrarPreguntas(
            String titulo,
            String contenido,
            String[] preguntas,
            String[][] opciones) {

        lbltitulo.setText(titulo);
        lblIndicacion.setText(contenido);

        panelPreguntas.removeAll();
        gruposRespuestas.clear();

        for (int i = 0; i < preguntas.length; i++) {

            // Panel individual de cada pregunta.
            javax.swing.JPanel panelPregunta
                    = new javax.swing.JPanel();

            panelPregunta.setLayout(
                    new javax.swing.BoxLayout(
                            panelPregunta,
                            javax.swing.BoxLayout.Y_AXIS
                    )
            );

            panelPregunta.setBackground(
                    new java.awt.Color(255, 255, 255)
            );

            panelPregunta.setBorder(
                    javax.swing.BorderFactory.createEmptyBorder(
                            10, 10, 10, 10
                    )
            );

            // Texto de la pregunta.
            javax.swing.JLabel etiqueta
                    = new javax.swing.JLabel(
                            (i + 1) + ". " + preguntas[i]
                    );

            etiqueta.setFont(
                    new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 15)
            );

            panelPregunta.add(etiqueta);

            // Grupo para impedir seleccionar varias respuestas.
            javax.swing.ButtonGroup grupo
                    = new javax.swing.ButtonGroup();

            for (int j = 0; j < opciones[i].length; j++) {

                javax.swing.JRadioButton opcion
                        = new javax.swing.JRadioButton(opciones[i][j]);

                opcion.setActionCommand(String.valueOf(j + 1));

                opcion.setBackground(
                        new java.awt.Color(255, 255, 255)
                );

                grupo.add(opcion);
                panelPregunta.add(opcion);
            }

            gruposRespuestas.add(grupo);

            panelPreguntas.add(panelPregunta);

            // Separación entre preguntas.
            panelPreguntas.add(
                    javax.swing.Box.createVerticalStrut(10)
            );
        }

        panelPreguntas.revalidate();
        panelPreguntas.repaint();

        // Regresar al inicio de la actividad.
        jScrollPane1.getVerticalScrollBar().setValue(0);

    }

    public int[] obtenerRespuestas() {

        int[] respuestas = new int[gruposRespuestas.size()];

        for (int i = 0; i < gruposRespuestas.size(); i++) {

            javax.swing.ButtonGroup grupo
                    = gruposRespuestas.get(i);

            java.util.Enumeration<javax.swing.AbstractButton> botones
                    = grupo.getElements();

            respuestas[i] = 0;

            while (botones.hasMoreElements()) {

                javax.swing.AbstractButton boton
                        = botones.nextElement();

                if (boton.isSelected()) {

                    respuestas[i] = Integer.parseInt(
                            boton.getActionCommand()
                    );

                    break;
                }
            }
        }

        return respuestas;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlback = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jPanel1 = new javax.swing.JPanel();
        btnMenu = new javax.swing.JButton();
        lbltitulo = new javax.swing.JLabel();
        lblIndicacion = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();
        btnCalificar = new javax.swing.JButton();
        lblfondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        pnlback.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(600, 450));
        jPanel1.setPreferredSize(new java.awt.Dimension(600, 350));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 648, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 350, Short.MAX_VALUE)
        );

        jScrollPane1.setViewportView(jPanel1);

        pnlback.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 80, 660, 300));

        btnMenu.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/btnMenu.png"))); // NOI18N
        btnMenu.setBorder(null);
        btnMenu.setContentAreaFilled(false);
        btnMenu.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/btnMenuClick.png"))); // NOI18N
        pnlback.add(btnMenu, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, -1, -1));

        lbltitulo.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lbltitulo.setForeground(new java.awt.Color(255, 255, 255));
        lbltitulo.setText("Titulo");
        pnlback.add(lbltitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 30, -1, -1));

        lblIndicacion.setForeground(new java.awt.Color(255, 255, 255));
        lblIndicacion.setText("Indicaciones");
        pnlback.add(lblIndicacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 46, -1, 30));

        btnsalir.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/btnSalir.png"))); // NOI18N
        btnsalir.setBorder(null);
        btnsalir.setContentAreaFilled(false);
        btnsalir.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/btnSalirClick.png"))); // NOI18N
        pnlback.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(600, 20, -1, -1));

        btnCalificar.setForeground(new java.awt.Color(255, 255, 255));
        btnCalificar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/vacio.png"))); // NOI18N
        btnCalificar.setText("Calificar");
        btnCalificar.setContentAreaFilled(false);
        btnCalificar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnCalificar.setPressedIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/vacioclick.png"))); // NOI18N
        pnlback.add(btnCalificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 390, -1, -1));

        lblfondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Imagenes/lblPaginaFondo.png"))); // NOI18N
        pnlback.add(lblfondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-10, -10, 770, 460));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlback, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlback, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCalificar;
    private javax.swing.JButton btnMenu;
    private javax.swing.JButton btnsalir;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblIndicacion;
    private javax.swing.JLabel lblfondo;
    private javax.swing.JLabel lbltitulo;
    private javax.swing.JPanel pnlback;
    // End of variables declaration//GEN-END:variables
}
