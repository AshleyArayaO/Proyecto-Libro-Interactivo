/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import modelo.Libro;
import modelo.PaginaActividad;
import modelo.PaginaInformativa;
import vista.VistaActividad;
import vista.VistaMenu;
import vista.VistaPaginas;
import vista.VistaResultados;

/**
 *
 * @author Thinkpad P52
 */
public class ControladorMenu implements ActionListener {

    private final VistaMenu vista = new VistaMenu();
    private final Libro libro = new Libro();

    private int[][] historial = new int[3][12];
    private int[] notas = new int[3];
    private int[] numeroIntentos = {0};

    public ControladorMenu() {
        vista.addMenuListener(this);

        cargarRutas();
        cargarActividad();

        libro.recorrerPaginasRutaUno();
        libro.recorrerPaginasRutaDos();
    }

    private void cargarPaginasRutaUno() {

        libro.agregarPaginaRutaUno(new PaginaInformativa(
                "Amenaza 1 - Phishing",
                1,
                "¿Qué es el phishing?\n"
                + "El phishing es un tipo de ataque cibernético que utiliza correos electrónicos, mensajes de texto, llamadas telefónicas o sitios web fraudulentos para engañar a las personas y hacer que compartan datos confidenciales, descarguen malware o se expongan a la ciberdelincuencia. \n\n"
                + "Los ataques de phishing son una forma de ingeniería social. A diferencia de otros ciberataques que se dirigen directamente a redes y recursos, los ataques de ingeniería social emplean errores humanos, historias falsas y tácticas de presión para manipular a las víctimas con el fin de que se perjudiquen involuntariamente a sí mismas o a sus organizaciones.\n\n"
                + "En un intento típico de phishing, un hacker pretende ser alguien en quien la víctima puede confiar, como un colega, jefe, figura de autoridad o representante de una marca conocida. El hacker envía un mensaje que indica a la víctima que pague una factura, abra un archivo adjunto, haga clic en un enlace o realice alguna otra acción.\n\n"
                + "Ya que confían en la supuesta fuente del mensaje, el usuario sigue las instrucciones y cae directamente en la trampa del estafador. Esa \"factura\" podría dirigirse directamente a la cuenta de un hacker. Ese archivo adjunto podría instalar ransomware en el dispositivo del usuario. Ese enlace podría llevar al usuario a un sitio web que roba números de tarjetas de crédito, números de cuentas bancarias, credenciales de inicio de sesión u otros datos personales.\n\n"
                + "Por qué el phishing es una amenaza importante\n\n"
                + "El phishing es popular entre los delincuentes cibernéticos y es muy eficaz. Según el informe del costo de una filtración de datos de IBM, el phishing es el vector de filtración de datos más común, ya que representa el 15 % de todas las filtraciones. Las filtraciones causadas por phishing cuestan a las organizaciones un promedio de 4.88 millones de dólares.\n\n"
                + "El phishing es una amenaza importante porque explota a las personas en lugar de las vulnerabilidades tecnológicas. Los atacantes no necesitan vulnerar los sistemas directamente ni burlar las herramientas de ciberseguridad . Pueden engañar a las personas que tienen acceso autorizado a su objetivo, ya sea dinero, información confidencial u otra cosa, para que hagan su trabajo sucio.\n\n"
                + "Los phishers pueden ser estafadores solitarios o bandas criminales sofisticadas. Pueden utilizar el phishing para diversos fines maliciosos, como el robo de identidad, el fraude con tarjetas de crédito, el robo de dinero, la extorsión, el robo de cuentas, el espionaje y más.\n\n"
                + "Los objetivos de phishing van desde personas comunes hasta grandes corporaciones y agencias del gobierno. En uno de los ataques de phishing más conocidos, los hackers rusos emplearon un correo electrónico falso de restablecimiento de contraseña para robar miles de correos electrónicos de la campaña presidencial estadounidense de Hillary Clinton en 2016.1\n\n"
                + "Debido a que las estafas de phishing manipulan a los seres humanos, las herramientas y técnicas estándar de monitoreo de redes no siempre pueden detectar estos ataques en curso. De hecho, en el ataque de la campaña de Clinton, incluso el help desk de TI de la campaña pensó que los correos electrónicos fraudulentos de restablecimiento de contraseña eran auténticos. \n\n"
                + "Para combatir el phishing, las organizaciones deben combinar herramientas avanzadas de detección de amenazas con una educación estable de los empleados para garantizar que los usuarios puedan identificar con precisión y responder de manera segura a los intentos de estafa.\n\n"
        ));

        libro.agregarPaginaRutaUno(new PaginaInformativa(
                "Ameneza 2 - Malware (Software malicioso)",
                2,
                "El software malicioso, o malware, es cualquier código de software o programa informático, incluidos ransomware, troyanos y spyware, escrito intencionalmente para dañar los sistemas informáticos o a sus usuarios.\n"
                + "Casi todos los ataques cibernéticos modernos implican algún tipo de malware. Estos programas maliciosos pueden tomar muchas formas, que van desde un ransomware altamente dañino y costoso hasta un adware meramente molesto, dependiendo de lo que pretendan hacer los delincuentes cibernéticos.\n\n"
                + "Los delincuentes cibernéticos desarrollan y utilizan malware para:\n"
                + "\n"
                + "     Mantener como rehenes dispositivos, datos o redes empresariales enteras por grandes sumas de dinero\n"
                + "\n"
                + "     Obtener acceso no autorizado a datos confidenciales o activos digitales.\n"
                + "\n"
                + "     Robar credenciales de inicio de sesión, números de tarjetas de crédito, propiedad intelectual u otra información valiosa.\n"
                + "\n"
                + "     Interrumpir los sistemas críticos en los que confían las empresas y las agencias gubernamentales.\n\n"
                + "Hay miles de millones de ataques de malware cada año, y las infecciones de malware pueden ocurrir en cualquier dispositivo o sistema operativo. Los sistemas Windows, Mac, iOS y Android pueden ser víctimas.\n\n"
                + "Cada vez más, los ataques de malware se dirigen a empresas en lugar de usuarios individuales, ya que los hackers han aprendido que es más lucrativo dañar a las organizaciones. Las empresas suelen tener cantidades significativas de datos personales, y los hackers explotan este hecho para extorsionarlas con grandes sumas de dinero. Los hackers pueden usar estos datos personales para el robo de identidad o venderlos en la dark web.\n\n"
        ));

        libro.agregarPaginaRutaUno(new PaginaInformativa(
                "Amenazas 3 - Ataque Man-in-the-Middle (MitM)",
                3,
                "¿Qué es un ataque MITM?"
                + "Un ataque de intermediario (MITM, por sus siglas en inglés) es un término general que se utiliza cuando un atacante se interpone en una conversación entre un usuario y una aplicación, ya sea para escuchar a escondidas o para suplantar la identidad de una de las partes, haciendo que parezca que se está produciendo un intercambio normal de información.\n\n"
                + "El objetivo de un ataque es robar información personal, como credenciales de inicio de sesión, datos de cuentas y números de tarjetas de crédito. Los objetivos suelen ser usuarios de aplicaciones financieras, empresas de software como servicio (SaaS), sitios de comercio electrónico y otros sitios web que requieren iniciar sesión.\n\n"
                + "La información obtenida durante un ataque podría utilizarse para muchos fines, entre ellos el robo de identidad, las transferencias de fondos no autorizadas o el cambio ilícito de contraseñas.\n\n"
                + "Además, puede utilizarse para obtener acceso al interior de un perímetro de seguridad durante la fase de infiltración de un ataque de una  amenaza persistente avanzada  (APT, por sus siglas en inglés)\n\n"
                + "En términos generales, un ataque MITM es el equivalente a que un cartero abra tu extracto bancario, anote los datos de tu cuenta, vuelva a sellar el sobre y lo entregue en tu puerta.\n\n"
        ));

    }

    private void cargarPaginasRutaDos() {

        libro.agregarPaginaRutaDos(new PaginaInformativa(
                "La protección contra phishing",
                1,
                "La protección contra el phishing combina hábitos de verificación, autenticación reforzada y herramientas de seguridad para evitar el robo de credenciales, datos personales o dinero mediante engaños digitales\n\n"
                + "Medidas clave de prevención\n\n"
                + "1. Verifica el origen: Revisa la dirección real del remitente y la URL del sitio web antes de hacer clic o ingresar datos. Accede a bancos o servicios desde sus sitios o aplicaciones oficiales.\n"
                + "2. Desconfía de la urgencia: Evalúa con cautela mensajes que exigen acciones inmediatas, reportan problemas graves, ofrecen premios o solicitan pagos o claves por correo, SMS (smishing), llamada (vishing) o código QR (quishing).\n"
                + "3. Activa la autenticación multifactor (MFA / 2FA): Usa autenticación en dos pasos o llaves/aplicaciones de seguridad en correo, banca y mensajería para frenar accesos incluso si filtran tu contraseña\n"
                + "4. Usa contraseñas únicas y gestor: Evita repetir claves entre cuentas y utiliza un gestor de contraseñas confiable\n"
                + "5. Mantén todo actualizado: Instala parches del sistema operativo, navegador, aplicaciones y antivirus/antimalware con filtro web.\n\n"
                + "6. Evita descargas y macros dudosas: No abras archivos adjuntos inesperados ni habilites macros en documentos de origen incierto.\n\n"
        ));

        libro.agregarPaginaRutaDos(new PaginaInformativa(
                "La protección contra malware (software malicioso)",
                2,
                "malware (software malicioso) consiste en prevenir, detectar y eliminar programas dañinos como virus, troyanos, spyware y ransomware antes de que roben datos o bloqueen dispositivos.\n\n"
                + "Medidas clave de prevención\n\n"
                + "1. Software de seguridad y firewall: Usa un buen antivirus/antimalware y mantén activado el firewall para filtrar conexiones sospechosas y analizar descargas.\n"
                + "2. Actualizaciones constantes: Instala parches de seguridad en tu sistema operativo, navegadores y aplicaciones para cerrar fallas aprovechadas por atacantes.\n"
                + "3. Hábitos seguros al navegar: Evita enlaces, anuncios o archivos adjuntos dudosos (en correos, mensajes o redes sociales), no instales software pirata y revisa memorias USB antes de usarlas.\n"
                + "4. Cuentas y respaldos: Usa contraseñas fuertes, activa la autenticación en dos pasos (2FA) y haz copias de seguridad periódicas de tus archivos importantes\n"
        ));

        libro.agregarPaginaRutaDos(new PaginaInformativa(
                "La proteccion contra Ataque Man-in-the-Middle (MitM)",
                3,
                "Para protegerte contra un ataque Man-in-the-Middle (MitM), cifra tus conexiones con HTTPS y VPN, evita redes Wi-Fi públicas abiertas, activa la autenticación multifactor (MFA) y mantén tus dispositivos y certificados siempre actualizados\n\n"
                + "Medidas clave de prevención\n\n"
                + "1. Usa conexiones cifradas: Navega solo en sitios con HTTPS (evita páginas sin cifrado o con advertencias de certificado).\n"
                + "2. Conéctate mediante una VPN: Una red privada virtual cifra el tráfico entre tu equipo y el servidor, dificultando la lectura de datos en redes compartidas.\n"
                + "3. Evita Wi-Fi públicas inseguras: No ingreses contraseñas ni datos bancarios en redes abiertas; usa datos móviles o tu propio punto de acceso cuando sea posible.\n"
                + "4. Desactiva la conexión automática: Apaga la conexión automática a redes Wi-Fi abiertas o desconocidas en tu teléfono y computadora.\n"
                + "5. Activa MFA (2FA): La autenticación en dos pasos impide que un atacante acceda a tus cuentas aunque intercepte tu contraseña\n"
                + "6. Actualiza software y sistemas: Aplica parches de seguridad en sistemas operativos, navegadores, routers y aplicaciones para cerrar fallos conocidos.\n"
        ));

    }

    private void cargarActividad() {

        String[] preguntas = {
            "¿Qué es el phishing?",
            "¿Qué técnica utiliza principalmente el phishing?",
            "¿Qué es el malware?",
            "¿Cuáles de los siguientes son tipos de malware?",
            "¿En qué consiste un ataque Man-in-the-Middle?",
            "¿Cuál es uno de los principales objetivos de un ataque MitM?",
            "¿Qué debes hacer antes de abrir un enlace recibido por correo electrónico?",
            "¿Qué medida ayuda a proteger una cuenta si su contraseña ha sido comprometida?",
            "¿Qué herramientas ayudan a prevenir infecciones de malware?",
            "¿Cuál es una práctica adecuada para prevenir infecciones de malware?",
            "¿Qué tecnologías ayudan a proteger las conexiones contra ataques MitM?",
            "¿Qué debes evitar al utilizar una red Wi-Fi pública insegura?"

        };

        String[][] opciones = {
            {
                "Un programa para proteger información personal.",
                "Un ataque cibernético que utiliza engaños para obtener información confidencial",
                "Un método para cifrar conexiones de Internet."
            },
            {
                "Ingeniería social",
                "Actualización de sistemas operativos",
                "Cifrado de información."
            },
            {
                "Una herramienta para realizar copias de seguridad",
                "Un sistema de autenticación de usuarios",
                "Un software diseñado intencionalmente para causar daños"
            },
            {
                "Antivirus, firewall y VPN.",
                "Ransomware, troyanos y spyware.",
                "HTTPS, MFA y 2FA."
            },
            {
                "En interceptar la comunicación entre un usuario y una aplicación.",
                "En actualizar automáticamente un sistema operativo.",
                "En eliminar archivos innecesarios de un dispositivo."
            },
            {
                "Mejorar la velocidad de Internet.",
                "Proteger las comunicaciones digitales.",
                "Robar información personal y credenciales de acceso."
            },
            {
                "Abrirlo inmediatamente.",
                "Verificar la dirección del remitente y la URL.",
                "Compartirlo con todos tus contactos."
            },
            {
                "Activar la autenticación multifactor (MFA).",
                "Utilizar la misma contraseña en todas las cuentas.",
                "Desactivar las herramientas de seguridad."
            },
            {
                "Editores de imágenes.",
                "Reproductores multimedia.",
                "Antivirus, antimalware y firewall."
            },
            {
                "Descargar programas de sitios desconocidos.",
                "Mantener actualizado el sistema operativo y las aplicaciones.",
                "Abrir todos los archivos adjuntos recibidos."
            },
            {
                "HTTPS y VPN.",
                "Redes Wi-Fi abiertas.",
                "Sitios web sin cifrado."
            },
            {
                "Desactivar la conexión automática a redes desconocidas.",
                "Utilizar tus propios datos móviles.",
                "Introducir contraseñas y datos bancarios."
            }

        };

        PaginaActividad actividad = new PaginaActividad(
                "Actividad de aprendizaje",
                4,
                "Responde las siguientes preguntas para comprobar lo aprendido.",
                preguntas,
                opciones
        );

        libro.agregarActividad(actividad);
    }

    private void cargarRutas() {
        cargarPaginasRutaUno();
        cargarPaginasRutaDos();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        String op = e.getActionCommand();

        switch (op) {

            case "INICIAR":
                iniciarRuta();
                break;

            case "PAGINAS":
                abrirPaginas();
                break;

            case "RESULTADOS":
                abrirResultados();
                break;

            case "ACTIVIDADES":
                abrirActividades();
                break;

            case "SALIR":
                vista.dispose();
                ControladorSonido.detenerMusicaFondo();
                System.exit(0);
                break;

        }

    }

    public void inicioMenu() {

        vista.setLocationRelativeTo(null);
        vista.setVisible(true);

    }

    public void iniciarRuta() {
        ControladorRutas control = new ControladorRutas(libro, vista);

        vista.setVisible(false);

        control.iniciarRutas();
    }

    public void abrirPaginas() {

        VistaPaginas paginas = new VistaPaginas();

        ControladorPaginas control = new ControladorPaginas(paginas, vista, libro, historial, notas, numeroIntentos);

        vista.setVisible(false);

        control.inicioPaginas();

    }

    public void abrirResultados() {
        VistaResultados resultados = new VistaResultados();

        ControladorResultados control = new ControladorResultados(resultados, vista, historial, notas, numeroIntentos);

        vista.setVisible(false);

        control.inicioResultados();
    }

    public void abrirActividades() {

        VistaActividad actividad = new VistaActividad();

        ControladorActividad control = new ControladorActividad(actividad, vista, libro, historial, notas, numeroIntentos);

        vista.setVisible(false);

        control.inicioActividad();
    }

}
