import java.util.Scanner;
class ex3{

  public static int nbv(String ch)
  {
   int nb=0;
   String voy="AEIOUYaeiouy";
   for(int i=0;i<ch.length();i++)
      {
	if(voy.indexOf(ch.charAt(i))!=-1)
        {
	  nb++;
	}
      }
   return nb;
  }

  public static void main (String[] args){
	Scanner s=new Scanner(System.in);
        String c=s.nextLine();
	int nb =nbv(c);
	System.out.print("nombre des voyelles ="+nb);
	Double total=((double)nb/(double)c.length())*100;
	System.out.print("\ntaille moyenne des mots ="+total);
  }
}
