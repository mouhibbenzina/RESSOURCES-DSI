ALTER TABLE Etudiant DROP CONSTRAINT fk205;
ALTER TABLE Enseignant DROP CONSTRAINT fk206;
ALTER TABLE Encadrer_Pfe DROP CONSTRAINT fk207;
ALTER TABLE Encadrer_Pfe DROP CONSTRAINT fk208;
drop table Encadrer_Pfe;
drop table Pfe;
drop table Enseignant;
drop table Etudiant;
drop table Departement1;

create table Departement1(NumDept number primary key, NomDept varchar(20));
create table Etudiant (CIN number primary key, Nom varchar(20),Adresse varchar(20),age number,NumDept number,constraint fk205 foreign key (numdept) references Departement1(numdept));
create table Enseignant (Matricule number primary key,Nom varchar(20),Adresse varchar(20),NumDept number,constraint fk206 foreign key (numdept) references Departement1(numdept));
create table Pfe(IdPfe number,Sujet varchar(200)) ;
create table Encadrer_Pfe(IdPfe number, Matricule number, Cin number,constraint fk207 foreign key (matricule) references enseignant(matricule),constraint fk208 foreign key (cin) references Etudiant(cin),primary key(idpfe,cin,matricule));

insert into Departement1 values(1,'informatique');
insert into Departement1 values(2,'GP');
insert into Departement1 values(3,'GM');

insert into Etudiant values(03287412,'Sami Allani','Kélibia',19,1);
insert into Etudiant values(03287413,'Salma sallami','Ben Arous',18,1);
insert into Etudiant values(03287414,'Amira Mekni','Menzel Tmim',20,1);
insert into Etudiant values(03287415,'Aymen Ben Younes','Gafsa',19,2);
insert into Etudiant values(03287416,'Wassim Jebali','Béja',18,1);
insert into Etudiant values(03287417,'Saida Tounsi','Mannouba',20,3);
insert into Etudiant values(03287418,'Kamel Rajhi','Nabeul',21,1);
insert into Etudiant values(03287419,'Haithem Midouni','Sousse',28,2);
insert into Etudiant values(03287420,'Salima Rahhali','Monastir',18,3);
insert into Etudiant values(03287421,'Yassine Yazidi','Mahdia',18,1);
insert into Etudiant values(03287422,'Samir Mallak','Tunis',22,2);
insert into Etudiant values(03287423,'Emna Kouki','Kairouan',21,1);

insert into Enseignant values(03287424,'Anis Ben Yahia','Kairouan',1);
insert into Enseignant values(07122125,'Rami Tounsi','Ksour Essef',2);
insert into Enseignant values(03287426,'Raja Kefi','Kef',3);
insert into Enseignant values(03287427,'Kamel Ben Ammar','Menzel Tmim',1);
insert into Enseignant values(03287428,'Ramla Ayechi','Mannouba',1);
insert into Enseignant values(03287429,'Nader Ayedi','Ben Arous',2);
insert into Enseignant values(03287430,'Gazi Mimouni','El manzah',2);
insert into Enseignant values(03287431,'Aymen Ayari','Rades',3);
insert into Enseignant values(03287432,'Asma Sallami','Mourouj',3);

insert into Pfe values(1,'Developpement dune application de gestion des Ressources Humaine');
insert into Pfe values(2,'Simulation numérique de lemboutissage dun évier à un bac');
insert into Pfe values(3,'Conception de support dune machine à commande numérique à 3 axes');
insert into Pfe values(4,'Analyse du comportement numérique dune poutreconsole endommagé');
insert into Pfe values(5,'Site web dune société de livraison');
insert into Pfe values(6,'Developpement dun jeu 3D');
insert into Pfe values(7,'Developpement dune application mobile de suivi des colis');
insert into Pfe values(8,'Developpement pour la gestion des commandes');
insert into Pfe values(9,'Aplication E-commerce');
insert into Pfe values(10,'Valorisation des eaux blanches');
insert into Pfe values(11,'Mise en place dISO 22000');
insert into Pfe values(12,'Developpement dune application mobile de gestion des commandes');
insert into Pfe values(13,'Developpement dune plateforme délections électorales');


insert into Encadrer_Pfe values(1,03287424,03287413);
insert into Encadrer_Pfe values(2,03287432,03287417);
insert into Encadrer_Pfe values(3,03287432,03287420);
insert into Encadrer_Pfe values(11,07122125,03287415);
insert into Encadrer_Pfe values(13,03287428,03287420);
insert into Encadrer_Pfe values(12,03287426,03287417);
insert into Encadrer_Pfe values(4,03287424,03287414);
insert into Encadrer_Pfe values(7,03287428,03287423);
insert into Encadrer_Pfe values(9,03287427,03287412);
