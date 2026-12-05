class primeur extends article implements vendKilo {

private double kgStock;

public primeur(double pa, double pv, String n, String f, double kg){
super(pa, pv, n, f);
kgStock=kg;
}

public void remplirStock(double kg){
kgStock=kgStock+kg;
}

public void description(){
super.description();
System.out.print(" se trouve comme stock "+kgStock);
}

public double vendre(double qt){
kgStock=kgStock-qt;
return(qt*rendement());
}

}