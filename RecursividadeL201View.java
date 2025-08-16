//1. Criar uma função recursiva que receba 2 valores A e B e, por somas, apresente o resultado da
//multiplicação de A por B. Os números de entrada devem ser números inteiros.

package view;

import javax.swing.JOptionPane;
import controller.RecursividadeL201Controller;

public class RecursividadeL201View {

	public static void main(String[] args) {
		
		RecursividadeL201Controller m = new RecursividadeL201Controller();
		int a = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro valor: "));
		int b = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo valor: "));
		JOptionPane.showMessageDialog(null, "A multiplicação entre " +a+ " e " +b+ " resulta em " +m.Produto(a, b));

	}

}
