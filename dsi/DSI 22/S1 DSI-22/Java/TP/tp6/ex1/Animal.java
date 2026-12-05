class Animal{

protected int nbPattes;

public Animal(int nb){
nbPattes=nb;
}

public String toString(){
return("Ceci est un animal de "+nbPattes+" pattes");
}

public void affiche(){
System.out.print(toString());
}

}