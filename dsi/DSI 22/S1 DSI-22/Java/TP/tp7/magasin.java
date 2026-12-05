class magasin {

public double depense;
public double revenue;
public electromenager[] e;
public primeur[] p;

public magasin(double d,double r){
depense=d;
revenue=r;
e=new electromenager[2];
p=new primeur[2];
}

public void description(){
double sd=0;
double sr=0;
for(int i=0;i<2;i++){
e[i].description();
sd=sd+e[i].prixA;
sr=sr+e[i].prixV;
}
for(int i=0;i<2;i++){
p[i].description();
sd=sd+p[i].prixA;
sr=sr+p[i].prixV;
}
System.out.print(" le coût d'achat des produits ="+sd+" les revenus après la vente des produits="+sr);
double ss=sr-sd;
System.out.print(" le rendement de la magasin ="+ss);
}

public double rendement(){
double rend=0;
for(int i=0;i<2;i++){
rend=rend+e[i].rendement();
}
for(int i=0;i<2;i++){
rend=rend+p[i].rendement();
}
return(rend);
}

}