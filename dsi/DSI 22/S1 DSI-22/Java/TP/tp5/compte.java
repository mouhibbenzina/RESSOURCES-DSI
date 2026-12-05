class compte{

private int Num;
private String Nom;
private double solde;

public compte(){
Num=0;
Nom="";
solde=0;
}

public compte(int n,String m,double s){
Num=n;
Nom=m;
solde=s;
}

public String toString(){
return(Num+" "+Nom+" "+solde);
}

public String getNom(){
return(Nom);
}

public void setNom(String m){
Nom=m;
}

public double getSolde(){
return(solde);
}

public void deposerArgent(double montant){
solde=solde+montant;
}

public void retirerArgent(double montant){
solde=solde-montant;
}

}