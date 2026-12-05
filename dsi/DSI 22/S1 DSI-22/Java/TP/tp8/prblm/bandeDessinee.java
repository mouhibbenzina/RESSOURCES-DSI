class bandeDessinee extends livre{

private boolean couleur;

public bandeDessinee(boolean c,String t,String a,double p,int nb){
super(t,a,p,nb);
couleur=c;
}

public void echanger(bandeDessinee bd1, bandeDessinee bd2){
	if((bd1.proprietaire!="")&&(bd2.proprietaire!="")&&(bd1.proprietaire!=bd2.proprietaire)){
		if(bd1.prix==bd2.prix){
			String b=bd1.proprietaire;
			bd1.proprietaire=bd2.proprietaire;
			bd2.proprietaire=b;
		}
		else{
			System.out.print("le prix n est pas egale pour echanger");
		}
	}
	else{
		if(bd1.proprietaire==bd2.proprietaire) System.out.print("le proprietaire est le meme");
		else System.out.print("un des bd est neuf");	
	}
}


}