class Plombier extends Personne{

public Plombier(String nom){
super(nom);
}

public void affiche(){
System.out.print("je suis "+super.nom+" le Plombier");
}

}