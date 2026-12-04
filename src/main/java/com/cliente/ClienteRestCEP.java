package com.cliente;

import javax.swing.*;
import java.awt.*;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ClienteRestCEP extends JFrame {

    private JTextField txtCep;
    private JTextArea txtResultado;
    private JButton btnBuscar;

    public ClienteRestCEP() {
        setTitle("Cliente REST - Consulta CEP");
        setSize(450, 320);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel painelTopo = new JPanel(new FlowLayout());
        painelTopo.add(new JLabel("Digite o CEP (apenas números):"));
        txtCep = new JTextField(10);
        btnBuscar = new JButton("Buscar (GET)");
        painelTopo.add(txtCep);
        painelTopo.add(btnBuscar);

        txtResultado = new JTextArea();
        txtResultado.setEditable(false);
        txtResultado.setFont(new Font("Monospaced", Font.PLAIN, 13));
        JScrollPane scroll = new JScrollPane(txtResultado);

        add(painelTopo, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        btnBuscar.addActionListener(e -> buscarCep());
    }

    private void buscarCep() {
        String cep = txtCep.getText().trim().replaceAll("[^0-9]", "");
        if (cep.length() != 8) {
            JOptionPane.showMessageDialog(this, "Digite um CEP válido com 8 dígitos.");
            return;
        }

        String url = "https://viacep.com.br/ws/" + cep + "/json/";
        txtResultado.setText("Consultando API...");

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                txtResultado.setText("Status HTTP: " + response.statusCode() + "\n\n" + response.body());
            } else {
                txtResultado.setText("Erro na requisição. Código HTTP: " + response.statusCode());
            }
        } catch (Exception ex) {
            txtResultado.setText("Erro ao conectar: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ClienteRestCEP().setVisible(true));
    }
}
