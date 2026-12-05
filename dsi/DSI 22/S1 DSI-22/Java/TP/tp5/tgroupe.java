import java.util.Scanner;
class tgroupe{

public static int menu(){
System.out.print("\n 1.creer groupe \n 2.ajout etudiant \n 3.afficher groupe \n 4.calcul moyenne groupe \n 5.quitter \n");
Scanner s=new Scanner(System.in);
return(s.nextInt());
}

public static void main(String[] args){
Scanner s=new Scanner(System.in);
boolean fin=false;
Groupe g=new Groupe("");
while(!fin){
switch(menu()){

case 1:
System.out.print("donner le nom du groupe \n");
String N=s.next();
g=new Groupe(N);
break;

case 2:
Etudiant ET;
System.out.print("donner nom puis prenom puis moyenne");
ET=new Etudiant(s.next(),s.next(),s.nextDouble());
g.ajoutEtudiant(ET);
break;

case 3:
g.afficherGroupe();
break;

case 4:
double moyen=g.calculMoy();
System.out.print(moyen);
break;

case 5:
fin=true;
break;
}
}
}

}