import java.util.Scanner;
class Bibliotheque{


public static int menu(){
Scanner entrer=new Scanner(System.in);
System.out.print("\n 1.ajouter document \n 2.ajouter document avec position \n 3.afficher document par numero\n 4.afficher la list de tous les documents \n 5.quitter\n");
int rep=entrer.nextInt();
return(rep);
}

public static void main(String[] a){
Scanner sc=new Scanner(System.in);

ListeDeDocument l= new ListeDeDocument();
int rep;
boolean fin=false;
while(!fin){
switch(rep=menu()){
case 1:
 String titre=sc.next();
 Document d= new Document(titre);
 l.ajoutDocument(d);
break;
case 2:
 String titre1=sc.next();
 int n=sc.nextInt();
 Document d1= new Document(titre1,n);
 l.ajoutDocument(d1);
break;
case 3:
 int x=sc.nextInt();
 System.out.print("le document est"+l.getDocument(x));
break;
case 4:
 System.out.print("la list des document :"+l.toString());
break;
case 5:
 fin=true;
break;

}
}}

}