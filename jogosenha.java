import javax.swing.JOptionPane;

class JogoSenha {
    public static void main(String[] args) {
        
        String senhaCorreta = "123segredo";
        String tentativa = "";
        int vidas = 3;
        boolean acertou = false;

        JOptionPane.showMessageDialog(null, "Bem-vindo ao Jogo da Senha!\nVocê tem " + vidas + " tentativas.");

        // Loop enquanto tiver vidas e não tiver acertado
        while (vidas > 0) {
            tentativa = JOptionPane.showInputDialog(null, "Digite a senha (" + vidas + " chances restantes):");

            // Se Eu cancelar
            if (tentativa == null) {
                JOptionPane.showMessageDialog(null, "Jogo encerrado pelo utilizador.");
                return; // Sai do programa
            }

            // Verifica a senha
            if (tentativa.equals(senhaCorreta)) {
                acertou = true;
                break; // Sai do loop se acertar
            } else {
                vidas--; // Perde uma vida
                if (vidas > 0) {
                    JOptionPane.showMessageDialog(null, "Errado! Restam " + vidas + " tentativas.", "Aviso", JOptionPane.WARNING_MESSAGE);
                }
            }
        }
        // Resultado Final
        if (acertou) {
            JOptionPane.showMessageDialog(null, "PARABÉNS! Acesso concedido.");
        } else {
            JOptionPane.showMessageDialog(null, "GAME OVER! Suas tentativas acabaram.", "Fim de Jogo", JOptionPane.ERROR_MESSAGE);
        }
    }
}