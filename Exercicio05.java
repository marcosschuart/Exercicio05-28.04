//Nome: Marcos Schuart Nobre de Lima Palhares
//Matrícula: 1261931350

public class Exercicio05 {

    public static double calcularMedia(int[] numeros) {
        int soma = 0;

        for (int i = 0; i < numeros.length; i++) {
            soma += numeros[i];
        }

        return (double) soma / numeros.length;
    }

    public static void main(String[] args) {
        int[] entrada1 = {5, 10, 15, 20};
        int[] entrada2 = {1, 2, 3};
        int[] entrada3 = {10, 7, 3};

        System.out.printf("Média: %.2f\n", calcularMedia(entrada1));
        System.out.printf("Média: %.2f\n", calcularMedia(entrada2));
        System.out.printf("Média: %.2f\n", calcularMedia(entrada3));
    }
}