

import javax.swing.JOptionPane;

public class main {

    public static void main(String[] args) {
        double a, b, resultado;
        int controle;

        a = Double.parseDouble(JOptionPane.showInputDialog("Digite um número: "));
        b = Double.parseDouble(JOptionPane.showInputDialog("Digite um número: "));
        controle = Integer.parseInt(JOptionPane.showInputDialog("Escolha uma operação: \n1-adição \n2-subtração \n3-multiplicação \n4-divisão"));

        switch (controle) {
            case 1:
                resultado = a + b;
                JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
            case 2:
                resultado = a - b;
                JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
            case 3:
                resultado = a * b;
                JOptionPane.showMessageDialog(null, "O resultado é: " + resultado);
                break;
            case 4:
                if (b != 0) {
                    resultado = a / b;
                    JOptionPane.showMessageDialog(null, "O resultado é " + resultado);
                } else {
                    JOptionPane.showMessageDialog(null, "Operação inválida");
                }
                break;
                
            default:
                JOptionPane.showMessageDialog(null,"Não é possível fazer  a operação");
                       

        }
    }
}
