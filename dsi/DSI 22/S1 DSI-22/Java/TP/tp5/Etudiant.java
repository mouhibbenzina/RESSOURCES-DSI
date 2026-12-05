class Etudiant{

private static int NCE=0;
private String Nom;
private String Prenom;
private double Moyenne;

public Etudiant(String M,String P,double y){
NCE=NCE+1;
Nom=M;
Prenom=P;
Moyenne=y;
}

public String getNom(){
return Nom;
}

public String getPrenom(){
return Prenom;
}

public String toString(){
return(NCE+" "+Nom+" "+Prenom+" "+Moyenne);
}

public double getMoyenne(){
return Moyenne;
}

public void setMoyenne(double M){
Moyenne=M;
}

}