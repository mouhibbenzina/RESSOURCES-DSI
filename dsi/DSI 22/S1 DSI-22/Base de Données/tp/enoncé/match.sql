alter table joueur drop constraint fk1111;
alter table match drop constraint fk2222;
alter table match drop constraint fk3333;
alter table match drop constraint fk4444;
alter table marquer_but drop constraint fk5555;
drop table marquer_but;
drop table match;
drop table joueur;
drop table equipe;
drop table stade;
create table equipe(codeeq number primary key, nomeqp varchar(20));
create table joueur(idj number primary key, nom varchar(20), age number(2),codeq number,constraint fk1111 foreign key(codeq) references equipe(codeeq));
create table stade(codest number primary key, lieu varchar(20));
create table match(idm number primary key, codeeqp1 number, codeeqp2 number,datem date,codest number,constraint fk2222 foreign key (codeeqp1) references equipe(codeeq),constraint fk3333 foreign key (codeeqp2) references equipe(codeeq),constraint fk4444 foreign key(codest) references stade(codest));

create table marquer_but(idm number,idj number,nbr_but number,primary key(idm,idj), constraint fk5555 foreign key(idm) references match(idm),constraint fk6666 foreign key(idj) references joueur(idj));


insert into equipe values(1, 'CSS') ;
insert into equipe values(2, 'EST');
insert into equipe values(3, 'CA');
insert into equipe values(4, 'ESS');

insert into joueur values(1,'Aymen Dahmen',25,1);
insert into joueur values(2,'Sabri Ben Hessen',22,1);
insert into joueur values(3,'Ayoub Labidi',20,1);
insert into joueur values(4,'Houssem Dagdoug',25,1);
insert into joueur values(5,'Malik Raiah',27,1);
insert into joueur values(6,'Chadi Hammami',22,1);
insert into joueur values(7,'Malik Raiah',27,1);

insert into joueur values(13,'Farouk Ben Mustapha',23,2);
insert into joueur values(14,'Moez Ben Cherifia',21,2);
insert into joueur values(15,'Mohamed Sedki Debchi',21,2);
insert into joueur values(16,'Wassim Karoui',23,2);
insert into joueur values(17,'Abdelkader Bedrane',23,2);
insert into joueur values(18,'Mohamed Amine Tougai',20,2);
insert into joueur values(19,'Mohamed Ali Yaakoubi',28,2);
insert into joueur values(20,'Khalil Chemmam',29,2);
insert into joueur values(21,'Bilel Chabbar',22,2);
insert into joueur values(22,'Khalil Chemmam',22,2);

insert into joueur values(8,'Mouez Hassen',20,3);
insert into joueur values(9,'Ahmed Labidi',21,3);
insert into joueur values(10,'Nabil Lamara',22,3);
insert into joueur values(11,'Ghazi Abderrazzak',25,3);
insert into joueur values(12,'Mohamed Amine',24,3);
insert into joueur values(40,'Bilel Ifa',25,3);
insert into joueur values(41,'Hamza Agrebi',23,3);
insert into joueur values(42,'Chiheb Labidi',21,3);
insert into joueur values(43,'Saber Khalifa',22,3);
insert into joueur values(44,'Khalil Kassab',22,3);


insert into joueur values(23,'Ali Jemal',20,4);
insert into joueur values(24,'Rami Gabsi',21,4);
insert into joueur values(25,'Saddam Ben Aziza',22,4);
insert into joueur values(26,'Bahaeddine Sellami',25,4);
insert into joueur values(27,'Boualem Masmoudi',24,4);
insert into joueur values(28,'Hani Amamou',25,4);
insert into joueur values(29,'Abdelrazek Bouazra',23,4);
insert into joueur values(30,'Youcef Amine Laouafi',21,4);
insert into joueur values(31,'Baligh Jemmali',22,4);
insert into joueur values(32,'Houssem Souissi',22,4);


insert into stade values(1,'RADES');
insert into stade values(2,'EL_MANZAH');
insert into stade values(3,'OLYMPIQUE_SOUSSE');

insert into match values(1,1,3,'12/01/2020',1);
insert into match values(2,1,2,'02/02/2020',2);
insert into match values(3,1,4,'24/03/2020',3);
insert into match values(4,3,2,'08/03/2021',1);
insert into match values(5,2,4,'10/12/2021',3);
insert into match values(6,1,4,'30/08/2021',2);
insert into match values(7,4,3,'07/11/2021',3);
insert into match values(8,1,4,'09/05/2021',3);



insert into marquer_but values (1,7,1);
insert into marquer_but values (1,2,1);
insert into marquer_but values (1,8,1);
insert into marquer_but values (2,40,1);
insert into marquer_but values(2,20,1);
insert into marquer_but values(2,43,1);
insert into marquer_but values(2,6,1);
insert into marquer_but values(4,40,2);
insert into marquer_but values(5,40,1);
insert into marquer_but values(5,20,1);
insert into marquer_but values(5,43,1);
insert into marquer_but values(5,30,1);
insert into marquer_but values(6,30,1);
insert into marquer_but values(6,5,1);
insert into marquer_but values(7,40,1);
insert into marquer_but values(7,30,1);
insert into marquer_but values(7,32,1);
insert into marquer_but values(8,5,1);


	
	
	
	
	
	
	


    
 

	
	



	

	
	
