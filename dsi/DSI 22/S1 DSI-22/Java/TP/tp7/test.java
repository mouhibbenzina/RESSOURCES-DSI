class test {

public static void main(String[] args){
magasin m=new magasin(0,0);
m.e[0]= new electromenager(12,15,"TV","LG",20);
m.e[1]=new electromenager(16,20,"TV","Samsung",20);
m.p[0]=new primeur (16,20,"aaa","bb",20);
m.p[1]=new primeur (16,20,"ii","bb",20);
m.description();
System.out.print(m.rendement());
}

}