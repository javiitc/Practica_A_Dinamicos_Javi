package Ej6;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap <String, Post> postsPublicados = new HashMap <>();

        System.out.println("        NUEVA PUBLICACIÓN");
        System.out.println("================================");

        System.out.println("Introduce el titulo del post: ");
        String nombrePost = sc.nextLine();
        System.out.println("Autor: ");
        String autor = sc.nextLine();
        System.out.println("Foto: ");
        String foto = sc.nextLine();

        Post post = new Post(nombrePost, autor, foto);
        postsPublicados.put(nombrePost, post);

        String json = post.toString();
        String ip = "192.168.8.43";
        String puerto = "8080";

        try {
            String urlCompleta = "http://" + ip + ":" + puerto + "/api/posts";
            URL url = new URL(urlCompleta);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json");
            conn.setDoOutput(true);


            // Enviar el JSON
            try (OutputStream os = conn.getOutputStream()) {
                os.write(json.getBytes());
                os.flush();
            }

            // Recibir respuesta
            int respuesta = conn.getResponseCode();
            if (respuesta == 200) {
                System.out.println("Enviado");
            } else {
                System.out.println("Error " + respuesta);
            }


            conn.disconnect();

        } catch (Exception e) {
            System.out.println(" Error al conectar: " + e.getMessage());
        }

    }
}
