class universite{

public static void main(String[] args){

enseignant i=new intervenant("ali",100);
System.out.print("l'enseignant "+i.getNom()+" a comme retribution "+i.retribution()+"\n");
enseignant x=new interne("monji",200);
System.out.print("l'enseignant "+x.getNom()+" a comme retribution "+x.retribution()+"\n");
intervenant y=new etudiant("oumayma",98);
System.out.print("l'enseignant "+y.getNom()+" a comme retribution "+y.retribution()+"\n");
}

}