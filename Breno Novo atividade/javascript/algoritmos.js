// Função para verificar se um número é primo
function ehPrimo(n) {
    if (n <= 1) return false;
    for (let i = 2; i <= Math.sqrt(n); i++) {
        if (n % i === 0) return false;
    }
    return true;
}

// Função para calcular o somatório de um array
function somatorio(numeros) {
    let soma = 0;
    for (let n of numeros) {
        soma += n;
    }
    return soma;
}

// Função para calcular a sequência de Fibonacci até N termos
function fibonacci(n) {
    let a = 0, b = 1;
    let sequencia = [];
    for (let i = 0; i < n; i++) {
        sequencia.push(a);
        let temp = a + b;
        a = b;
        b = temp;
    }
    return sequencia;
}

// Função para calcular o Máximo Divisor Comum (MDC)
function mdc(a, b) {
    while (b !== 0) {
        let temp = b;
        b = a % b;
        a = temp;
    }
    return a;
}

// Função para ordenar um array usando QuickSort
function quicksort(arr) {
    if (arr.length <= 1) return arr;
    let pivo = arr[arr.length - 1];
    let esquerda = [], direita = [];
    for (let i = 0; i < arr.length - 1; i++) {
        if (arr[i] <= pivo) {
            esquerda.push(arr[i]);
        } else {
            direita.push(arr[i]);
        }
    }
    return [...quicksort(esquerda), pivo, ...quicksort(direita)];
}

// Função para contar quantos números inteiros estão entre arr[0] e N
function contagem(arr, N) {
    let inicio = arr[0];
    let contador = 0;
    for (let num of arr) {
        if (num >= inicio && num <= N) {
            contador++;
        }
    }
    return contador;
}

// ==========================
// Testes
// ==========================
console.log("Número 2 é primo?", ehPrimo(2));
console.log("Número 9 é primo?", ehPrimo(9));
console.log("Número 17 é primo?", ehPrimo(17));

console.log("Somatório de [1,2,3,4,5]:", somatorio([1, 2, 3, 4, 5]));
console.log("Somatório de [10,20,30]:", somatorio([10, 20, 30]));

console.log("Fibonacci (10 termos):", fibonacci(10));

console.log("MDC de 48 e 18:", mdc(48, 18));
console.log("MDC de 56 e 98:", mdc(56, 98));

let arr = [9, 4, 6, 2, 7, 1, 5];
console.log("Array antes do QuickSort:", arr);
console.log("Array depois do QuickSort:", quicksort(arr));

let numerosTeste = [5, 7, 10, 12, 15, 20];
let N = 15;
console.log("Quantidade de números entre", numerosTeste[0], "e", N, ":", contagem(numerosTeste, N));
