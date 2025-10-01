package ventana;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;

public class ventana extends JFrame{
	private static final long serialVersionUID = 1L;

	public ventana() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(640, 480);
		setTitle("Ventana");
		setLayout(new FlowLayout());
		JButton botonNorte = new JButton("Norte");
		add(botonNorte, BorderLayout.NORTH);
		JButton botonSur = new JButton("Sur");
		add(botonSur, BorderLayout.SOUTH);
		JButton botonCentro = new JButton("Centro");
		add(botonCentro, BorderLayout.CENTER);
		JButton botonEste = new JButton("Este");
		add(botonEste, BorderLayout.EAST);
		JButton botonOeste = new JButton("Oeste");
		add(botonOeste, BorderLayout.WEST);
		setVisible(true);
	}
}