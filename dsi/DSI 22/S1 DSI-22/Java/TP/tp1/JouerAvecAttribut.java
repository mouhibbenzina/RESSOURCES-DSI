class JouerAvecAttribut
{
private String maChaine;
public void afficher() 
{System.out.print(maChaine);
}
public static void main (String[] args){
JouerAvecAttribut s=new JouerAvecAttribut () ;
 s.maChaine="salut";
 s.afficher();
}
}