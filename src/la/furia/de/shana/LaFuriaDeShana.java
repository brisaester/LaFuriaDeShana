package la.furia.de.shana;

import java.util.Scanner;
import java.util.Random;
import javax.swing.*;
import java.awt.Image;

public class LaFuriaDeShana {

    // Método para mostrar imagen redimensionada con texto
    public static void mostrarMensajeConIcono(String rutaImg, int ancho, int alto, String mensaje) {
        ImageIcon originalIcon = new ImageIcon(LaFuriaDeShana.class.getResource(rutaImg));
        Image imagenOriginal = originalIcon.getImage();
        Image imagenRedimensionada = imagenOriginal.getScaledInstance(ancho, alto, Image.SCALE_SMOOTH);
        ImageIcon iconoRedimensionado = new ImageIcon(imagenRedimensionada);
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE, iconoRedimensionado);
    }

    public static boolean existeElemento(String[] valija, String elem) {
        int i = 0;
        boolean encontrado = false;
        while (!encontrado && i < valija.length) {
            if (valija[i] == null) {
                i = valija.length;
            } else if (valija[i].equalsIgnoreCase(elem)) {
                encontrado = true;
            } else {
                i++;
            }
        }
        return encontrado;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Random random = new Random();

        int energia = 100;
        int saludMental = 100;
        int opcionRefugio;

        mostrarMensajeConIcono(
            "/img/shana.png", 
            300, 
            300, 
            "Hola, ¿estas preparado para enfrentar la furia de Shana?."
        );

        String[] refugios = {
            "Profe de Inglés que dice: HOY VINE VIOLENTO!",
            "Profe de Lengua y Comunicación que dice: ES MUY FÁCIL LA TAREA",
            "Mesa de examen en febrero,TE DARÁ GANAS DE LLORAR"
        };

        String[] insumosDisponibles = {
            "Diccionario bilingüe", "Libro-gramática", "análisis-literario",
            "Podcast", "tutorial", "clases-extras",
            "Apuntes de clase", "Mapa conceptual de lectura", "Aplicación de vocabulario"
        };

        String[] mochila = new String[4];

        System.out.println("La profesora Shana ha detectado IA en tus tareas y su furia ha comenzado");
        System.out.println("Debes sobrevivir a la furia de Shana.");
        energia -= 15;

        System.out.println("Elige un refugio académico:");
        for (int i = 0; i < refugios.length; i++) {
            System.out.println((i + 1) + ") " + refugios[i]);
        }

        opcionRefugio = teclado.nextInt();
        teclado.nextLine();

        if (opcionRefugio >= 1 && opcionRefugio <= refugios.length) {
            System.out.println("Elegiste: " + refugios[opcionRefugio - 1]);
        } else {
            System.out.println("Opción inválida. Se asignará refugio por defecto.");
            opcionRefugio = 1;
        }

        System.out.println("Selecciona 4 insumos de supervivencia, debes escribir cada nombre y luego enter:");
        for (int i = 0; i < insumosDisponibles.length; i++) {
            System.out.println((i + 1) + ") " + insumosDisponibles[i]);
        }

        for (int i = 0; i < mochila.length; i++) {
            String temporal = teclado.next();
            while (existeElemento(mochila, temporal)) {
                System.out.println("elemento repetido");
                temporal = teclado.next();
            }
            mochila[i] = temporal;
            System.out.println("-" + mochila[i]);
        }

        System.out.println("Mochila lista:");
        for (int i = 0; i < mochila.length; i++) {
            System.out.println("- " + mochila[i]);
        }

        int indiceClave = random.nextInt(insumosDisponibles.length);
        String suministroClave = insumosDisponibles[indiceClave];
        System.out.println(" Suministro clave sorteado: " + suministroClave);

        boolean encontrado = false;
        for (String insumo : mochila) {
            if (insumo != null && insumo.equals(suministroClave)) {
                encontrado = true;
            }
        }

        if (encontrado) {
            System.out.println(" ¡Tenías el suministro clave! Puedes vencer a Shana.");
        } else {
            System.out.println(" No tenías el suministro clave, Shana te ha vencido.");
        }

        // 🔹 Modificación puntual: mostrar solo la pregunta del refugio elegido
        System.out.println("️ Desafío académico:");
        String[] preguntas = {
            "¿Qué significa 'reliable'?1) Creativo  2) Confiable  3) Rápido  4) Inteligente",
            "¿Cuál es la figura literaria en 'bajo el agua negra'?1) Metáfora  2) Hipérbole  3) Paradoja  4) Ironía  5) Ninguna",
            "¿Qué significa 'mesa de examen en febrero'?1) prueba evaluación integral  2) Vacaciones  3) Suspensión  4) Aprobación directa"
        };
        int[] respuestasCorrectas = {2, 5, 1};

        int indicePregunta = opcionRefugio - 1;
        System.out.println("Pregunta de tu refugio:");
        System.out.println(preguntas[indicePregunta]);

        System.out.print("Responde con el número de la opción: ");
        int respuesta = teclado.nextInt();

        if (respuesta == respuestasCorrectas[indicePregunta]) {
            saludMental += 10;
            System.out.println(" Correcto,Felicitaciones has ganado salud mental +10");
        } else {
            saludMental -= 15;
            System.out.println(" Incorrecto, has perdido salud mental -15");
        }

        saludMental -= 25;
        energia -= 40;

        System.out.println(" Evaluación final:");
        System.out.println("Salud mental: " + saludMental);
        System.out.println("Energía: " + energia);

        if (saludMental > 0 && energia > 0) {
            System.out.println(" ¡Sobreviviste a la Furia de Shana y aprobaste el curso!");
        } else {
            System.out.println(" No lograste superar el desafío académico, Shana te ha derrotado");
        }
    }
}
