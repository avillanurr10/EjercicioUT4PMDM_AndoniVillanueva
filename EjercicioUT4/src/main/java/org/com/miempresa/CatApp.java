package org.com.miempresa;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.json.JSONArray;
import org.json.JSONObject;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.io.InputStream;
import java.net.URL;

public class CatApp {
 // GET para probar en Postman:https://api.thecatapi.com/v1/images/search
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> { // el invokeLater es para que la interfaz grafica se ejecute en el hilo correcto
            try {
                new CatApp().mostrarGato();
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        });
    }

    public void mostrarGato() throws Exception {
        OkHttpClient client = new OkHttpClient();

        Request request = new Request.Builder()
                .url("https://api.thecatapi.com/v1/images/search") // el endpouint para obtener una imagen aleatoria de gato
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new RuntimeException("Response not successful: " + response.code());
            }

            String jsonData = response.body().string();
            JSONArray array = new JSONArray(jsonData);
            JSONObject obj = array.getJSONObject(0);
            String imageUrl = obj.getString("url");

            // esto de aqui es para descargar y mostrar la imagen
            InputStream in = new URL(imageUrl).openStream();
            Image image = ImageIO.read(in);

           // aqui escalo la imagen para que no sea tan grande
            Image scaled = image.getScaledInstance(550, -1, Image.SCALE_SMOOTH);
           // la clase JFrame es la ventana principal
            JFrame frame = new JFrame("Gato Aleatorio - TheCatAPI");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(600, 600);
            frame.setLocationRelativeTo(null);
             // y la clase JLabel es para mostrar la imagen
            JLabel label = new JLabel(new ImageIcon(scaled));
            JScrollPane scroll = new JScrollPane(label);
            frame.add(scroll);

            frame.setVisible(true);
        }
    }
}
