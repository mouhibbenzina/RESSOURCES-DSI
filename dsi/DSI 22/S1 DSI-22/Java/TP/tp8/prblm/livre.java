class livre{

protected String proprietaire;
protected String titre;
protected String auteur;
protected double prix;
protected int nbPages;

public livre(String t,String a,double p,int nb){
proprietaire="";
titre=t;
auteur=a;
prix=p;
nbPages=nb;
}

public void acheter(String nom){
if(proprietaire==""){
proprietaire=nom;
}
else{
System.out.print("le livre est deja acheter");
}
}

public void revendre(String nom){
proprietaire=nom;
}

}