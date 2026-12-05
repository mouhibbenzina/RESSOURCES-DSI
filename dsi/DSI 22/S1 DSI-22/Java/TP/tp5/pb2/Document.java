class Document{

private String Titre;
private int Numero;
private static int Suivant=0;

public Document(String Titre){
this.Titre=Titre;
Numero=Suivant;
Suivant++;
}

public Document(String Titre,int n){
this.Titre=Titre;
if(n<Suivant){
n=Suivant;
}
Numero=n;
Suivant=Numero+1;
}

public String getTitre(){
return(Titre);
}

public int getNumero(){
return(Numero);
}

public String toString(){
return(Numero+" "+Titre+"\n");
}

}