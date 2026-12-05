class enseignant{

protected int nbHeure;
protected String Nom;
protected static final int Prix=35;

public enseignant(String n,int hr){
nbHeure=hr;
Nom=n;
}

public String getNom(){
return(Nom);
}

public int hc(){
return(0);
}

public int retribution(){
int h=hc();
return(Prix*h);
}

}