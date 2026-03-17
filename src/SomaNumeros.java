import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

 class SomaNumeros {
     private List<Integer> listaNumeros = new ArrayList<>();


     public void adicionarNumero(int numero) {
             this.listaNumeros.add(numero);
     }

     public int calcularSoma() {
         int valorTotal = 0;
        if (!this.listaNumeros.isEmpty()) {
            for (Integer soma : this.listaNumeros) {
                valorTotal += soma;
            }
        } else {
            System.out.println("Lista vazia");
        }

         return valorTotal;
     }

     public int encontrarMaiorNumero() {
         Collections.sort(listaNumeros);
         int maiorNumero= 0;
         if (!this.listaNumeros.isEmpty()) {
           maiorNumero = listaNumeros.get(listaNumeros.size() -1);
         } else {
             System.out.println("Lista vazia");
         }

         return maiorNumero;
     }

     public int encontrarMenorNumero() {
         Collections.sort(listaNumeros);
         int menorNumero= 0;
         if (!this.listaNumeros.isEmpty()) {
             menorNumero = listaNumeros.get(0);
         } else {
             System.out.println("Lista vazia");
         }

         return menorNumero;
     }

     public void exibirNumeros() {
         if (!this.listaNumeros.isEmpty()) {
             System.out.println(listaNumeros);
         } else {
             System.out.println("Lista vazia");
         }
     }
 }


 void main(String[] args) {
     SomaNumeros somaNumeros = new SomaNumeros();

     somaNumeros.adicionarNumero(10);
     somaNumeros.adicionarNumero(20);
     somaNumeros.adicionarNumero(30);
     somaNumeros.adicionarNumero(40);
     somaNumeros.adicionarNumero(15);

     somaNumeros.calcularSoma();

     System.out.println(somaNumeros.calcularSoma());

     somaNumeros.encontrarMaiorNumero();

     System.out.println(somaNumeros.encontrarMaiorNumero());

     somaNumeros.encontrarMenorNumero();

     System.out.println(somaNumeros.encontrarMenorNumero());

     somaNumeros.exibirNumeros();
 }
