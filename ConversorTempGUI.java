import javax.swing.JOptionPane;

public class ConversorTempGUI {

    public static void main(String[] args) {
        // 1. Solicita a temperatura em Celsius através de uma janela de input
        String inputCelsius = JOptionPane.showInputDialog(null,  "Digite a temperatura em Celsius (°C):" );

        if (inputCelsius == null || inputCelsius.isEmpty()) {
            // Caso o utilizador cancele ou não insira nada
            JOptionPane.showMessageDialog(null, "Operação cancelada ou valor inválido.");
            return;
        }

        try {
            // 2. Converte a string de input para um número decimal (double)
            double celsius = Double.parseDouble(inputCelsius);

            // 3. Calcula a temperatura em Fahrenheit
            double fahrenheit = (celsius * 1.8) + 32;

            // 4. Cria a mensagem de resultado formatada
            // %.2f formata o número para duas casas decimais
            String resultado = String.format("%.2f °C equivalem a %.2f °F", celsius, fahrenheit);

            // 5. Mostra o resultado numa janela de mensagem
            JOptionPane.showMessageDialog(null, resultado, "Resultado da Conversão", JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            // Caso o utilizador digite algo que não seja um número
            JOptionPane.showMessageDialog(null, "Erro: Insira um número válido para a temperatura.");
        }
    }
}