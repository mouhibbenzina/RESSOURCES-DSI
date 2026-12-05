class Carre extends Forme{

private double cote;

public Carre(double cote){
this.cote=cote;
}

public double getSurface(){
return(cote*cote);
} 

}