class ListeDeDocument{

private Document[] Tableau;

public ListeDeDocument(){
Tableau=new Document[1];
}

public void ajoutDocument(Document d){
if(d.getNumero()<Tableau.length){
int c=Tableau.length*4;
Tableau=new Document[c];
}
Tableau[d.getNumero()]=d;
}

public Document getDocument(int index){
return(Tableau[index]);
}

public String toString(){
String ch="";
for(int i=0;i<Tableau.length-1;i++){
ch=ch+Tableau[i].toString()+"\n";
}
return ch;
}

}