import java.util.Scanner;
class ex2{

  public static int nbr(String ch)
  {
   int nb=0;
   for(int i=0;i<ch.length();i++)
      {
	if(ch.charAt(i)==' ')
        {
	  nb++;
	}
      }
   return nb+1;
  }

  public static void main (String[] args){
	Scanner s=new Scanner(System.in);
        String c=s.nextLine();
	int nb =nbr(c);
	System.out.print("nombre mot ="+nb);
	Double total=(double)c.length()-(nb-1);
	Double moyenne=(total/(double)nb);
	System.out.print("taille moyenne des mots ="+moyenne);
  }
}
