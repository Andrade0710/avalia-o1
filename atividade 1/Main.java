//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class CalculadoraMediasEscolares {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Array para armazenar as 8 notas anuais (2 por bimestre)
        double[] notas = new double[8];

        System.out.println("Sistema de Cálculo de Médias Escolares");
        System.out.println("Digite as 8 notas do aluno (2 por bimestre):");

        // Recebendo as notas do usuário
        for (int i = 0; i < notas.length; i++) {
            System.out.printf("Nota %d: ", i + 1);
            notas[i] = scanner.nextDouble();

            // Validação da nota (entre 0 e 10)
            while (notas[i] < 0 || notas[i] > 10) {
                System.out.println("Nota inválida! Digite um valor entre 0 e 10.");
                System.out.printf("Nota %d: ", i + 1);
                notas[i] = scanner.nextDouble();
            }
        }

        // Calculando médias bimestrais (cada bimestre tem 2 notas)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            int indiceNota1 = i * 2;
            int indiceNota2 = indiceNota1 + 1;
            mediasBimestrais[i] = (notas[indiceNota1] + notas[indiceNota2]) / 2;
        }

        // Calculando médias semestrais
        // Primeiro semestre: Bimestres 1 e 2 (notas 0 a 3)
        double mediaPrimeiroSemestre = 0;
        for (int i = 0; i < 4; i++) {
            mediaPrimeiroSemestre += notas[i];
        }
        mediaPrimeiroSemestre /= 4;

        // Segundo semestre: Bimestres 3 e 4 (notas 4 a 7)
        double mediaSegundoSemestre = 0;
        for (int i = 4; i < 8; i++) {
            mediaSegundoSemestre += notas[i];
        }
        mediaSegundoSemestre /= 4;

        // Calculando média final (todas as 8 notas)
        double mediaFinal = 0;
        for (double nota : notas) {
            mediaFinal += nota;
        }
        mediaFinal /= notas.length;

        // Exibindo os resultados
        System.out.println("\nResultados:");
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.printf("Média do %dº bimestre: %.2f\n", i + 1, mediasBimestrais[i]);
        }

        System.out.printf("\nMédia do primeiro semestre: %.2f\n", mediaPrimeiroSemestre);
        System.out.printf("Média do segundo semestre: %.2f\n", mediaSegundoSemestre);
        System.out.printf("\nMédia final anual: %.2f\n", mediaFinal);

        scanner.close();
    }
}