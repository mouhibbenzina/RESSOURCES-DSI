class Groupe{

private String Nom;
private int Max=0;
private int I=0;
private Etudiant[] ETDS;

public Groupe(String N){
Nom=N;
Max=30;
I=0;
ETDS=new Etudiant[Max];
}

public boolean estSature(){
return(I==Max);
}

public void ajoutEtudiant(Etudiant ET){
if(estSature()){
System.out.print("Classe sature");
}
else{

ETDS[I]=ET;I++;
}
}

public void afficherGroupe(){
System.out.print("Nom groupe: "+Nom);
for(int y=0;y<I;y++){
System.out.print(ETDS[y].toString());
}
}

public double calculMoy(){
double cumul=0;
for(int y=0;y<I;y++){
cumul=cumul+ETDS[y].getMoyenne();
}
return(cumul/(double)I);
}

}