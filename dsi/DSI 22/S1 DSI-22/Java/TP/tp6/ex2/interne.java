class interne extends enseignant{

static final int min=192;

public interne(String n,int nb){
super(n,nb);
}

public int hc(){
int n;
if(nbHeure<=min){
n=0;
}
else{
n=nbHeure-min;
}
return(n);
}

}