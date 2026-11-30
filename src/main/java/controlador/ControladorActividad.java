/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import modelo.Libro;
import modelo.PaginaActividad;
import vista.VistaActividad;
import vista.VistaMenu;

/**
 *
 * @author Thinkpad P52
 */
public class ControladorActividad implements ActionListener {

    private VistaActividad vista;
    private VistaMenu vistaMenu;
    private Libro libro;
    private PaginaActividad actividad;

    private boolean actividadCalificada = false;

    private int[] respuestasCorrectas = {
        2, 1, 3, 2, 1, 3,
        2, 1, 3, 2, 1, 3
    };
    private String[] retroalimentaciones = {
        "El phishing es un ataque cibernético que utiliza engaños "
        + "para obtener información confidencial, como contraseñas "
        + "y datos personales.",
        "La ingeniería social consiste en manipular o engañar a las "
        + "personas para conseguir información o lograr que realicen "
        + "acciones que comprometan su seguridad.",
        "El malware es un software diseñado intencionalmente para "
        + "causar daños, alterar el funcionamiento de dispositivos "
        + "o acceder a información sin autorización.",
        "El ransomware, los troyanos y el spyware son tipos de malware "
        + "que pueden afectar la seguridad de los dispositivos "
        + "y comprometer la información almacenada.",
        "Un ataque Man-in-the-Middle ocurre cuando un atacante "
        + "intercepta la comunicación entre dos partes para acceder "
        + "o modificar la información transmitida.",
        "Uno de los principales objetivos de un ataque MitM es robar "
        + "información personal, contraseñas y credenciales de acceso.",
        "Antes de abrir un enlace, debes verificar la dirección "
        + "del remitente y la URL para identificar posibles intentos "
        + "de phishing.",
        "La autenticación multifactor agrega una capa adicional "
        + "de seguridad porque requiere una segunda forma de "
        + "verificación además de la contraseña.",
        "Los antivirus, antimalware y firewall ayudan a detectar, "
        + "bloquear y prevenir amenazas que pueden comprometer "
        + "la seguridad de un dispositivo.",
        "Mantener actualizado el sistema operativo y las aplicaciones "
        + "permite corregir vulnerabilidades y reducir el riesgo "
        + "de infecciones de malware.",
        "HTTPS y VPN ayudan a proteger las comunicaciones digitales "
        + "mediante mecanismos de cifrado que dificultan la "
        + "interceptación de la información.",
        "En una red Wi-Fi pública insegura debes evitar introducir "
        + "contraseñas y datos bancarios porque un atacante podría "
        + "interceptar información confidencial."
    };

    private int[] respuestasUsuario = new int[12];

    private int[][] historial;
    private int[] notas;
    private int[] numeroIntentos;

    private final int intentosMAXIMOS = 3;

    public ControladorActividad(VistaActividad vista, VistaMenu vistaMenu, Libro libro, int[][] historial,
            int[] notas, int[] numeroIntentos) {

        this.vista = vista;
        this.vistaMenu = vistaMenu;
        this.libro = libro;
        this.historial = historial;
        this.notas = notas;
        this.numeroIntentos = numeroIntentos;

        actividad = libro.obtenerActividad();

        if (actividad == null) {
            JOptionPane.showMessageDialog(vista, "Actividad no encontrada.");
            return;
        }

        vista.mostrarPreguntas(
                actividad.getTitulo(),
                actividad.getContenido(),
                actividad.getPreguntas(),
                actividad.getOpciones()
        );
        vista.addActividadListener(this);
    }

    public void mostrarActividad() {
        if (actividad == null) {
            return;
        }
        vista.mostrarPreguntas(actividad.getTitulo(), actividad.getContenido(), actividad.getPreguntas(), actividad.getOpciones()
        );
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        System.out.println("Botón presionado: " + op);
        switch (op) {

            case "CALIFICAR":
                calificarActividad();
                break;

            case "MENU":
                volverMenu();
                break;
            case "SALIR":
                vista.dispose();
                break;
            default:
                System.out.println("Comando no reconocido: " + op);
                break;
        }
    }

    public void calificarActividad() {

        // Evitar contabilizar varias veces el mismo intento.
        if (actividadCalificada) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Esta actividad ya fue calificada."
                    + "\nRegresa al menú e ingresa nuevamente "
                    + "para realizar otro intento."
            );
            return;
        }

        if (numeroIntentos[0] >= intentosMAXIMOS) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Ya has realizado los 3 intentos disponibles."
            );
            return;
        }

        try {

            respuestasUsuario = vista.obtenerRespuestas();

            // Comprobar que todas las preguntas estén contestadas.
            for (int i = 0; i < respuestasCorrectas.length; i++) {

                if (respuestasUsuario[i] == 0) {
                    JOptionPane.showMessageDialog(
                            vista,
                            "Debes responder todas las preguntas."
                    );
                    return;
                }

                // Cada pregunta tiene solamente 3 opciones.
                if (respuestasUsuario[i] < 1
                        || respuestasUsuario[i] > 3) {

                    throw new IllegalArgumentException(
                            "Se encontró una respuesta inválida."
                    );
                }
            }

            // Marcar la actividad como calificada.
            actividadCalificada = true;

            int intentoActual = numeroIntentos[0];

            int nota = 0;

            StringBuilder retroalimentacion = new StringBuilder();

            // Revisar cada respuesta.
            for (int i = 0; i < respuestasCorrectas.length; i++) {

                historial[intentoActual][i] = respuestasUsuario[i];

                String respuestaSeleccionada
                        = actividad.getOpciones()[i][respuestasUsuario[i] - 1];

                String respuestaCorrecta
                        = actividad.getOpciones()[i][respuestasCorrectas[i] - 1];

                retroalimentacion.append("Pregunta ")
                        .append(i + 1)
                        .append("\n");

                if (respuestasUsuario[i] == respuestasCorrectas[i]) {

                    nota++;

                    retroalimentacion.append("¡Respuesta correcta!\n");

                    retroalimentacion.append("Tu respuesta: ")
                            .append(respuestaSeleccionada)
                            .append("\n");

                } else {

                    retroalimentacion.append("Respuesta incorrecta.\n");

                    retroalimentacion.append("Tu respuesta: ")
                            .append(respuestaSeleccionada)
                            .append("\n");

                    retroalimentacion.append("Respuesta correcta: ")
                            .append(respuestaCorrecta)
                            .append("\n");
                }

                // Mostrar explicación educativa.
                retroalimentacion.append("Explicación: ")
                        .append(retroalimentaciones[i])
                        .append("\n\n");

                retroalimentacion.append("--------------------------------\n\n");
            }

            // Guardar la calificación.
            notas[intentoActual] = nota;

            numeroIntentos[0]++;

            // Mostrar calificación general.
            JOptionPane.showMessageDialog(
                    vista,
                    "Intento: " + numeroIntentos[0]
                    + "\nRespuestas correctas: " + nota + " de 12"
                    + "\nNota: " + (nota * 100 / 12) + "%"
                    + "\nIntentos restantes: "
                    + (intentosMAXIMOS - numeroIntentos[0])
            );

            // Mostrar retroalimentación de las 12 preguntas.
            mostrarRetroalimentacion(retroalimentacion.toString());

            if (numeroIntentos[0] == intentosMAXIMOS) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Has completado los 3 intentos disponibles."
                );
            }

        } catch (IllegalArgumentException e) {

            JOptionPane.showMessageDialog(vista, e.getMessage());
        }
    }

    public void volverMenu() {

        vista.dispose();
        vistaMenu.setVisible(true);
    }

    public void inicioActividad() {

        vista.setLocationRelativeTo(null);
        vista.setVisible(true);
    }

    private void mostrarRetroalimentacion(String contenido) {

        javax.swing.JTextArea area = new javax.swing.JTextArea(contenido);

        area.setEditable(false);
        area.setLineWrap(true);
        area.setWrapStyleWord(true);

        area.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 14));

        javax.swing.JScrollPane scroll
                = new javax.swing.JScrollPane(area);

        scroll.setPreferredSize(new java.awt.Dimension(550, 400));

        JOptionPane.showMessageDialog(
                vista,
                scroll,
                "Retroalimentación de la actividad",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
