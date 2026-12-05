import java.util.Scanner;
class Tcompte{

public static int menu(){
Scanner entrer=new Scanner(System.in);
System.out.print("\n 1.créer compte \n 2.afficher nom \n 3.afficher solde \n 4.deposer argent \n 5.retirer argent \n 6.decrire compte \n 7.quitter\n");
int rep=entrer.nextInt();
return(rep);
}

public static void main(String[] a){
Scanner entrer=new Scanner(System.in);
compte c=new compte();
int rep;
boolean fin=false;
while(!fin){
switch(rep=menu()){
case 1:
System.out.print("donner le numero de compte\t");
int num=entrer.nextInt();
System.out.print("donner le nom du compte\t");
String nom=entrer.next();
c=new compte(num,nom,0);
break;

case 2:
System.out.print(c.getNom());
break;

case 3:
System.out.print(c.getSolde());
break;

case 4:
System.out.print("donner le montant a deposer\t");
double m=entrer.nextDouble();
c.deposerArgent(m);
break;

case 5:
System.out.print("donner le montant a retirer\t");
double mon=entrer.nextDouble();
double sol=c.getSolde();
if(mon>sol){
System.out.print("\nvous n'avez pas le montant a retire dans votre compte\n");
}
else{
c.retirerArgent(mon);
}
break;

case 6:
System.out.print(c.toString());
break;

case 7:
fin=true;
break;

}
}
}
}