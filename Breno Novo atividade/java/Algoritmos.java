public class Algoritmos {

    // Função para verificar se um número é primo
    public static boolean ehPrimo(int n) {
        if (n <= 1) return false;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) return false;
        }
        return true;
    }

    // Função para calcular o somatório de um array
    public static int somatorio(int[] numeros) {
        int soma = 0;
        for (int n : numeros) {
            soma += n;
        }
        return soma;
    }

    // Função para calcular a sequência de Fibonacci até N termos
    public static void fibonacci(int n) {
        int a = 0, b = 1;
        System.out.print("Fibonacci (" + n + " termos): ");
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();
    }

    // Função para calcular o Máximo Divisor Comum (MDC)
    public static int mdc(int a, int b) {
        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    // Função para ordenar um array usando QuickSort
    public static void quicksort(int[] arr, int inicio, int fim) {
        if (inicio < fim) {
            int p = particionar(arr, inicio, fim);
            quicksort(arr, inicio, p - 1);
            quicksort(arr, p + 1, fim);
        }
    }

    // Função auxiliar do QuickSort (partição)
    public static int particionar(int[] arr, int inicio, int fim) {
        int pivo = arr[fim];
        int i = inicio - 1;
        for (int j = inicio; j < fim; j++) {
            if (arr[j] <= pivo) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        int temp = arr[i + 1];
        arr[i + 1] = arr[fim];
        arr[fim] = temp;
        return i + 1;
    }

    // Função para contar quantos números inteiros estão entre arr[0] e N
    public static int contagem(int[] arr, int N) {
        int inicio = arr[0];
        int contador = 0;
        for (int num : arr) {
            if (num >= inicio && num <= N) {
                contador++;
            }
        }
        return contador;
    }

    // Método principal
    public static void main(String[] args) {
        // Testes do Primo
        System.out.println("Número 2 é primo? " + ehPrimo(2));
        System.out.println("Número 9 é primo? " + ehPrimo(9));
        System.out.println("Número 17 é primo? " + ehPrimo(17));

        // Testes do Somatório
        int[] nums1 = {1, 2, 3, 4, 5};
        int[] nums2 = {10, 20, 30};
        System.out.println("Somatório de {1,2,3,4,5}: " + somatorio(nums1));
        System.out.println("Somatório de {10,20,30}: " + somatorio(nums2));

        // Teste do Fibonacci
        fibonacci(10); // imprime os 10 primeiros termos

        // Testes do MDC
        System.out.println("MDC de 48 e 18: " + mdc(48, 18));
        System.out.println("MDC de 56 e 98: " + mdc(56, 98));

        // Testes do QuickSort
        int[] arr = {9, 4, 6, 2, 7, 1, 5};
        System.out.print("Array antes do QuickSort: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        quicksort(arr, 0, arr.length - 1);

        System.out.print("Array depois do QuickSort: ");
        for (int n : arr) System.out.print(n + " ");
        System.out.println();

        // Teste da Contagem
        int[] numerosTeste = {5, 7, 10, 12, 15, 20};
        int N = 15;
        System.out.println("Quantidade de números entre " + numerosTeste[0] + " e " + N + ": " + contagem(numerosTeste, N));
    }
}
