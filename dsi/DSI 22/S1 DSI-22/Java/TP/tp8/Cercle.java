class Cercle extends Forme{

private double rayon;

public Cercle(double rayon){
this.rayon=rayon;
}

public double getSurface(){
return(rayon*rayon*3.14);
} 

}