class Personnel{

private String Nom;
private String Prenom;
private static final double Prime=200;
private Double Note;
private Double Salaire;

public Personnel(){
Nom="";
Prenom="";
Note=0.0;
Salaire=0.0;
}

public Personnel(String n,String p,Double Note,Double s){
Nom=n;
Prenom=p;
this.Note=Note;
Salaire=s;
}

public String getNom(){
return(Nom);
}

public String getPrenom(){
return(Prenom);
}

public void setNote(Double Note){
this.Note=Note;
}

public void setSalaire(Double Salaire){
this.Salaire=Salaire;
}

public Double calculSalaire(){
Salaire=Salaire+Prime;
return(Salaire);
}

public void Afficher(){
System.out.print("Je suis "+getNom()+" "+getPrenom()+" ayant comme note "+Note+" et comme salaire "+calculSalaire()+"\n");
}

}