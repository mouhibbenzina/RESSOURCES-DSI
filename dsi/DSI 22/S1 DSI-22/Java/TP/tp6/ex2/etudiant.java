class etudiant extends intervenant{

static final int max=96;

public etudiant(String n,int nb){
super(n,nb);
}

public int hc(){
int n;
if(nbHeure>max){
n=max;
}
else{
n=nbHeure;
}
return(n);
}

}