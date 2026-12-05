class article {

protected double prixA;
protected double prixV;
protected String nom;
protected String fournisseur;

public article(double pa, double pv, String n, String f){
prixA=pa;
prixV=pv;
nom=n;
fournisseur=f;
}

public double rendement(){
return(prixV-prixA);
}

public void description(){
System.out.print("l'article "+nom+" est achete de "+fournisseur+" avec prix "+prixA+" et vendu avec prix "+prixV+" donc le rendemant est egal a "+rendement());
}

}