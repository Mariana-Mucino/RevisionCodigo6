import java.util.Scanner;//Se importa el scanner

/* Nos muestra un conjunto de números al azar y al seleccionar 1 nos devuelve el mismo conjunto 
 pero con los números múltiplos de 5 resaltados en [] y al seleccionar 2 hace lo mismo pero resaltando los múltiplos de 7*/

public class Codigo6 {//Se corrige el nombre de la clase con mayúscula
	  
	public static void main(String[] args) {//se agrega el método main
	    int[] n = new int[20]; //Se agrega el new

	    for (int i = 0; i < 20; i++) {//Se agrega + para el incremento
	      n[i] = (int)(Math.random() * 381) + 20;
	      System.out.print(n[i] + " ");//Se agrega el .out
	    }
	    
	    System.out.println("\n¿Qué números quiere resaltar? ");//Se corrige el println 
	    System.out.print("(1 – los múltiplos de 5, 2 – los múltiplos de 7): ");
	    
	    Scanner s = new Scanner(System.in);
	    int opcion = s.nextInt();//Se cambia a scanner ya que system.console arrojaba null

	    int multiplo = (opcion == 1)?5:7; //Se cambian de lugar los símbolos del operador terniario

	    for (int e : n) {//Se corrige el foreach a for y el char a int
	      if (e % multiplo == 0) {
	        System.out.print("[" + e + "] ");
	      } else { //Se cierra el if
	        System.out.print(e + " "); //Se cambia in por out
	      }
	    }
	  s.close();//Se cierra el scanner
	}
}

