class album extends livre{

private boolean[] couleur;

public album(String t,String a,double p,int nb){
super(t,a,p,nb);
for(int i=0;i<nb;i++){
couleur[i]=false;
}
}

public void colorer(int np){
	if(np-1>nbPages){
	System.out.print("l album ne contient que "+nbPages+" pages");
	}
	else{
		if(couleur[np-1]==true){
		System.out.print("la page est deja colore");
		}
		else{
		couleur[np-1]=true;
		}
	}
}



}