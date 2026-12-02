import java.util.Scanner;

public class TestConsola {
    public static void main(String[] args) {
        HangmanGame game = new HangmanGame();
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Ingresa tu nombre: ");
            String nombre = scanner.nextLine();
            game.startNewGame(nombre);

            while (game.getGameResult() == GameResult.IN_PROGRESS) {
                System.out.println("\nPalabra: " + String.valueOf(game.getRevealedLetters()));
                System.out.println("Intentos restantes: " + game.getRemainingAttempts());
                System.out.print("Escribe una letra: ");
                String entrada = scanner.nextLine();

                if (entrada.isEmpty()) {
                    continue;
                }

                GuessStatus status = game.guessLetter(entrada.charAt(0));
                System.out.println("Estado: " + status);
                if (status == GuessStatus.CORRECT) {
                    System.out.println("Apariciones: " + game.getLastMatchedCount());
                }
            }

            System.out.println("\n=== FIN DE PARTIDA ===");
            System.out.println("Resultado: " + game.getGameResult().getLabel());
            System.out.println("Palabra secreta: " + game.getSecretWord());
            if (game.getHistorySaveError() != null) {
                System.out.println("Aviso: " + game.getHistorySaveError());
            }

            System.out.println("\n=== HISTORIAL ACTUAL ===");
            for (String linea : game.getRawHistory()) {
                System.out.println(linea);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}