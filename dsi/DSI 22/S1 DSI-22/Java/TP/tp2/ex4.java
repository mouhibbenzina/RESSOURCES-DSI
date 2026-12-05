import java.util.Scanner;
class ex4{

  public static int nbv(String ch)
  {
   int test=0;
	int i=0;
 while((i<ch.length())&&(test>=0)){
	if((ch.charAt(i)=='('))
        {
	  test++;
	}
	if((ch.charAt(i)==')'))
        {
	  test--;
	}
	i++;
	}

   return test;
  }

  public static void main (String[] args){
	Scanner s=new Scanner(System.in);
        String c=s.nextLine();
	int test =nbv(c);
	if(test==0)
	{
	System.out.print("cohérent" );
	}
	else
	{
	System.out.print("non cohérent" );
	}
  }
}
