package Notas;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class VentanaPrincipal extends JFrame implements ActionListener {

    private Container contenedor;

    private JLabel nota1, nota2, nota3, nota4, nota5;
    private JTextField campoNota1, campoNota2,
            campoNota3, campoNota4, campoNota5;

    private JButton calcular, limpiar;

    private JLabel promedio, desviacion, mayor, menor;

    public VentanaPrincipal() {

        inicio();
        setTitle("Notas Estudiante");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
    }

    private void inicio() {

        contenedor = getContentPane();
        contenedor.setLayout(null);

        nota1 = new JLabel("Nota 1:");
        nota1.setBounds(20, 20, 100, 23);
        contenedor.add(nota1);

        campoNota1 = new JTextField();
        campoNota1.setBounds(120, 20, 100, 23);
        contenedor.add(campoNota1);

        nota2 = new JLabel("Nota 2:");
        nota2.setBounds(20, 60, 100, 23);
        contenedor.add(nota2);

        campoNota2 = new JTextField();
        campoNota2.setBounds(120, 60, 100, 23);
        contenedor.add(campoNota2);

        nota3 = new JLabel("Nota 3:");
        nota3.setBounds(20, 100, 100, 23);
        contenedor.add(nota3);

        campoNota3 = new JTextField();
        campoNota3.setBounds(120, 100, 100, 23);
        contenedor.add(campoNota3);

        nota4 = new JLabel("Nota 4:");
        nota4.setBounds(20, 140, 100, 23);
        contenedor.add(nota4);

        campoNota4 = new JTextField();
        campoNota4.setBounds(120, 140, 100, 23);
        contenedor.add(campoNota4);

        nota5 = new JLabel("Nota 5:");
        nota5.setBounds(20, 180, 100, 23);
        contenedor.add(nota5);

        campoNota5 = new JTextField();
        campoNota5.setBounds(120, 180, 100, 23);
        contenedor.add(campoNota5);

        calcular = new JButton("Calcular");
        calcular.setBounds(40, 230, 120, 30);
        calcular.addActionListener(this);
        contenedor.add(calcular);

        limpiar = new JButton("Limpiar");
        limpiar.setBounds(200, 230, 120, 30);
        limpiar.addActionListener(this);
        contenedor.add(limpiar);

        promedio = new JLabel("Promedio = ");
        promedio.setBounds(20, 280, 300, 23);
        contenedor.add(promedio);

        desviacion = new JLabel("Desviación = ");
        desviacion.setBounds(20, 300, 300, 23);
        contenedor.add(desviacion);

        mayor = new JLabel("Mayor = ");
        mayor.setBounds(20, 320, 300, 23);
        contenedor.add(mayor);

        menor = new JLabel("Menor = ");
        menor.setBounds(20, 340, 300, 23);
        contenedor.add(menor);
    }

    @Override
    public void actionPerformed(ActionEvent evento) {

        if (evento.getSource() == calcular) {

            try {

                Notas notas = new Notas();

                notas.listaNotas[0] = Double.parseDouble(campoNota1.getText());
                notas.listaNotas[1] = Double.parseDouble(campoNota2.getText());
                notas.listaNotas[2] = Double.parseDouble(campoNota3.getText());
                notas.listaNotas[3] = Double.parseDouble(campoNota4.getText());
                notas.listaNotas[4] = Double.parseDouble(campoNota5.getText());

                promedio.setText("Promedio = " +
                        String.format("%.2f",
                                notas.calcularPromedio()));

                desviacion.setText("Desviación = " +
                        String.format("%.2f",
                                notas.calcularDesviacion()));

                mayor.setText("Mayor = " +
                        notas.calcularMayor());

                menor.setText("Menor = " +
                        notas.calcularMenor());

            } catch (NumberFormatException e) {

                JOptionPane.showMessageDialog(
                        null,
                        "Ingrese solo números"
                );
            }
        }

        if (evento.getSource() == limpiar) {

            campoNota1.setText("");
            campoNota2.setText("");
            campoNota3.setText("");
            campoNota4.setText("");
            campoNota5.setText("");

            promedio.setText("Promedio = ");
            desviacion.setText("Desviación = ");
            mayor.setText("Mayor = ");
            menor.setText("Menor = ");
        }
    }
}