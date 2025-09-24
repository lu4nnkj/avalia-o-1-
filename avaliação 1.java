import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        double[] notas = new double[8];

        // Entrada das 8 notas anuais
        System.out.println("Digite as 8 notas anuais do aluno:");
        for (int i = 0; i < 8; i++) {
            System.out.print((i + 1) + "º Nota: ");
            notas[i] = scanner.nextDouble();
        }

        // Calculando médias bimestrais (aqui as médias são as próprias notas, pois cada nota corresponde a um bimestre)
        double media1Bim = notas[0];
        double media2Bim = notas[1];
        double media3Bim = notas[2];
        double media4Bim = notas[3];
        double media5Bim = notas[4];
        double media6Bim = notas[5];
        double media7Bim = notas[6];
        double media8Bim = notas[7];

        // Porém, parece que o exercício quer médias bimestrais agrupadas em 4 bimestres, cada um com duas notas
        // Assim, as médias bimestrais são calculadas assim:
        double media1Bimestre = (notas[0] + notas[1]) / 2;
        double media2Bimestre = (notas[2] + notas[3]) / 2;
        double media3Bimestre = (notas[4] + notas[5]) / 2;
        double media4Bimestre = (notas[6] + notas[7]) / 2;

        // Médias semestrais (2 bimestres cada)
        double media1Semestre = (media1Bimestre + media2Bimestre) / 2;
        double media2Semestre = (media3Bimestre + media4Bimestre) / 2;

        // Média final (média dos 2 semestres)
        double mediaFinal = (media1Semestre + media2Semestre) / 2;

        // Apresentação dos resultados
        System.out.println("\nPráticas\n");
        System.out.printf("1º Bimestre: %.1f\n", media1Bimestre);
        System.out.printf("2º Bimestre: %.1f\n", media2Bimestre);
        System.out.printf("1º Semestre: %.1f\n", media1Semestre);
        System.out.println("----------------------");
        System.out.printf("3º Bimestre: %.1f\n", media3Bimestre);
        System.out.printf("4º Bimestre: %.1f\n", media4Bimestre);
        System.out.printf("2º Semestre: %.1f\n", media2Semestre);
        System.out.println("-----------------------");
        System.out.printf("Média Final: %.1f\n", mediaFinal);

        scanner.close();
    }
}
