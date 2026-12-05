import java.util.Scanner; 
public class EssaiException { 
public static void main(String[] args) { 
int a, b, res; 
Scanner clavier = new Scanner(System.in); 




 try {
a=0;b=0;
	if(clavier.hasNextInt())
	a = clavier.nextInt(); 
	if(clavier.hasNextInt())
	b = clavier.nextInt(); 
	res = a / b; 
	System.out.println("le résultat de " + a + " divisé par " + b + " est " + res);  
    }
 catch (ArithmeticException e) {
        System.out.println("Something went wrong.");
    }
   System.out.println("Fin du programme");
} 
} 