package Servicios;

import java.io.File;
import java.util.Properties;

import javax.mail.Authenticator;
import javax.mail.Message;
import javax.mail.Multipart;
import javax.mail.PasswordAuthentication;
import javax.mail.Session;
import javax.mail.Transport;

import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeBodyPart;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMultipart;

// Clase encargada de gestionar el envío de correos electrónicos
public class CorreoService {

    // Método estático para enviar un correo con un archivo PDF adjunto
    public static void enviarCorreo(
            String destinatario,
            String nombreUsuario,
            String rutaPDF
    ) {

        // Correo electrónico del remitente
        final String remitente =
                "bacatainstituto@gmail.com";

        // Contraseña de aplicación del correo remitente
        final String clave =
                "yqpw prld gtzh uqra";

        // Objeto Properties para configurar los parámetros SMTP
        Properties props = new Properties();

        // Servidor SMTP de Gmail
        props.put("mail.smtp.host", "smtp.gmail.com");

        // Puerto SMTP utilizado por Gmail
        props.put("mail.smtp.port", "587");

        // Habilita autenticación SMTP
        props.put("mail.smtp.auth", "true");

        // Habilita TLS para una conexión segura
        props.put("mail.smtp.starttls.enable", "true");

        // Creación de la sesión de correo con autenticación
        Session session = Session.getInstance(
                props,
                new Authenticator() {

            // Método que autentica el correo y contraseña
            @Override
            protected PasswordAuthentication
                    getPasswordAuthentication() {

                return new PasswordAuthentication(
                        remitente,
                        clave
                );
            }
        });

        try {

            // Creación del mensaje de correo
            Message mensaje = new MimeMessage(session);

            // REMITENTE CON NOMBRE
            mensaje.setFrom(
                    new InternetAddress(
                            remitente,
                            "Tecnologia - Instituto Bacata"
                    )
            );

            // DESTINATARIO
            mensaje.setRecipients(
                    Message.RecipientType.TO,
                    InternetAddress.parse(destinatario)
            );

            // ASUNTO DEL CORREO
            mensaje.setSubject(
                    "Comprobante de multa"
            );

            // PARTE DE TEXTO DEL CORREO
            MimeBodyPart texto =
                    new MimeBodyPart();

            // Contenido del mensaje
            texto.setText(
                    "Hola " + nombreUsuario + ",\n\n"
                    + "Adjuntamos el comprobante de su multa "
                    + "generada en el Sistema "
                    + "del Instituto Bacata.\n\n"
                    + "Por favor revise el archivo PDF adjunto.\n\n"
                    + "Saludos\n"
                    + "-Instituto Bacata"
            );

            // PARTE DEL ARCHIVO PDF ADJUNTO
            MimeBodyPart archivo =
                    new MimeBodyPart();

            // Adjunta el archivo PDF al correo
            archivo.attachFile(
                    new File(rutaPDF)
            );

            // Creación del contenido múltiple del correo
            Multipart multipart =
                    new MimeMultipart();

            // Se agrega la parte de texto
            multipart.addBodyPart(texto);

            // Se agrega la parte del archivo adjunto
            multipart.addBodyPart(archivo);

            // Se establece el contenido completo del mensaje
            mensaje.setContent(multipart);

            // ENVÍO DEL CORREO
            Transport.send(mensaje);

           
        } catch (Exception e) {

            // Muestra el error en consola en caso de excepción
            e.printStackTrace();
        }
    }
}