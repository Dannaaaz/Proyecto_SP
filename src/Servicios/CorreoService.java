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

public class CorreoService {

    public static void enviarCorreo(
            String destinatario,
            String nombreUsuario,
            String rutaPDF
    ) {

        final String remitente =
                "bacatainstituto@gmail.com";

        final String clave =
                "yqpw prld gtzh uqra";

        Properties props = new Properties();

        props.put("mail.smtp.host", "smtp.gmail.com");
        props.put("mail.smtp.port", "587");
        props.put("mail.smtp.auth", "true");
        props.put("mail.smtp.starttls.enable", "true");

        Session session = Session.getInstance(
                props,
                new Authenticator() {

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

            // ASUNTO
            mensaje.setSubject(
                    "Comprobante de multa"
            );

            // TEXTO DEL CORREO
            MimeBodyPart texto =
                    new MimeBodyPart();

            texto.setText(
                    "Hola " + nombreUsuario + ",\n\n"
                    + "Adjuntamos el comprobante de su multa "
                    + "generada en el Sistema "
                    + "del Instituto Bacata.\n\n"
                    + "Por favor revise el archivo PDF adjunto.\n\n"
                    + "Saludos\n"
                    + "-Instituto Bacata"
            );

            // ARCHIVO PDF
            MimeBodyPart archivo =
                    new MimeBodyPart();

            archivo.attachFile(
                    new File(rutaPDF)
            );

            // MULTIPART
            Multipart multipart =
                    new MimeMultipart();

            multipart.addBodyPart(texto);

            multipart.addBodyPart(archivo);

            mensaje.setContent(multipart);

            // ENVIAR
            Transport.send(mensaje);

           
        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}