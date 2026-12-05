class electromenager extends article implements vendPiece, vendSolde {

private double nbStock;

public electromenager(double pa, double pv, String n, String f, double nb){
super(pa, pv, n, f);
nbStock=nb;
}

public void remplirStock(double nb){
nbStock=nbStock+nb;
}

public void description(){
super.description();
System.out.print(" se trouve comme stock "+nbStock);
}

public double vendre(double qt){
nbStock=nbStock-qt;
return(qt*rendement());
}

public void lanceSolde(double pourcentage){
prixV=prixV-((prixV*pourcentage)/100);
}

public void terminerSolde(double pourcentage){
prixV=prixV+((prixV*pourcentage)/100);
}

}