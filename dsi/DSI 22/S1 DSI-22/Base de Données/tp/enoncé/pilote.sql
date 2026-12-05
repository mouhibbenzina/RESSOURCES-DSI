
alter table avion drop constraint fk111;
alter table vol drop constraint fk222;
alter table vol drop constraint fk333;
alter table vol drop constraint fk444;
drop table vol;
drop table avion;
drop table pilote;
drop table marque_avion;
drop table aeroport;

create table pilote(nump number primary key, nom varchar(20),salaire number);
create table marque_avion (nummarq number primary key, nom varchar(20));
create table avion(numa number primary key, capacite varchar(20), nummarq number,constraint fk111 foreign key(nummarq) references marque_avion(nummarq));

create table aeroport(numap number primary key, ville varchar(20));

create table vol(numvol number primary key,numap_dep number,numap_arriv number, numa number,nump number,constraint fk222 foreign key(numap_dep) references aeroport(numap),constraint fk333 foreign key(numap_arriv) references aeroport(numap),constraint fk444 foreign key(numa) references avion(numa), constraint fk555 foreign key(nump) references pilote(nump) );


insert into pilote values (1,'Cicil Danmew',7000);

insert into pilote values (2,'Jamel Tounsi',10000);

insert into pilote values (3,'Philipe Dimi',8000);

insert into pilote values (4,'Lili Irani',4500);

insert into marque_avion values (1,'Booeing731');
insert into marque_avion values (2,'Airbus');
insert into marque_avion values (3,'Bristol');
insert into marque_avion values (4,'ATR');

insert into avion values (1,620,1);
insert into avion values (2,580,2);
insert into avion values (3,820,1);
insert into avion values (4,620,3);
insert into avion values (5,980,4);
insert into avion values (6,620,2);
insert into avion values (7,700,1);
insert into avion values (8,550,4);
insert into aeroport values(1,'Paris');
insert into aeroport values(2,'Nice');
insert into aeroport values(3,'Marseille');
insert into aeroport values(4,'Carthage');
insert into aeroport values(5,'Istanbul');

insert into vol values(1,4,1,1,1);
insert into vol values(2,4,1,1,1);
insert into vol values(3,4,1,3,1);
insert into vol values(4,5,4,4,2);
insert into vol values(5,4,2,4,2);
insert into vol values(6,5,4,2,2);
insert into vol values(7,3,4,4,2);
insert into vol values(8,5,3,4,2);
insert into vol values(9,3,5,2,2);
insert into vol values(10,5,3,3,3);
insert into vol values(11,3,4,2,4);
insert into vol values(12,5,3,1,2);
	
	
	
	
	


    
 

	
	



	

	
	
