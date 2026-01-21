import javax.swing.JOptionPane;

public class calculoIMC {

    public static void main(String[] args) {

        
        String pesoTexto = JOptionPane.showInputDialog(
                null,
                "Digite seu peso (kg):",
                "Calculo de IMC",
                JOptionPane.QUESTION_MESSAGE
        );

        String alturaTexto = JOptionPane.showInputDialog(
                null,
                "Digite sua altura (cm):",
                "Calculo de IMC",
                JOptionPane.QUESTION_MESSAGE
        );

        double peso = Double.parseDouble(pesoTexto);
        double altura = Double.parseDouble(alturaTexto) / 100;

        double imc = peso / (altura * altura);

        String classificacao;
        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25) {
            classificacao = "Peso normal";
        } else if (imc < 30) {
            classificacao = "Sobrepeso";
        } else {
            classificacao = "Obesidade";
        }

        JOptionPane.showMessageDialog(
                null,
                String.format("Seu IMC é: %.2f\nClassificacao: %s", imc, classificacao),
                "Resultado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }
}
