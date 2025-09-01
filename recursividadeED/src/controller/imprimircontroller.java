package controller;

public class Imprimircontroller{

			public Imprimircontroller(){
				super();
			}
			public void imprimir(int numero){
				if ( numero >= 10 ) return;
				System.out.println("Numero: " + numero);
				imprimir(++numero);
			}
}
