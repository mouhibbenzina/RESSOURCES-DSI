class Menuisier extends Personne{

public Menuisier(String nom){
super(nom);
}

public void affiche(){
System.out.print("je suis "+super.nom+" le Menuisier");
}

}