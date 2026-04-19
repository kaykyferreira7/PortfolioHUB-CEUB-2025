
drop table if exists Comercio;
drop table if exists Cidade;

create table Cidade(
  id int not null AUTO_INCREMENT,
  nome varchar(100) not null,
  uf varchar(2) not null,
  capital boolean not null,  
  PRIMARY KEY ( ID )
);

create table Comercio(
  id int not null AUTO_INCREMENT,
  nome_comercio varchar(120) not null,
  nome_responsavel varchar(120) not null,
  tipo varchar(30) not null,
  id_cidade int not null,
  PRIMARY KEY ( ID ),
  CONSTRAINT FK_COMERCIO_CIDADE FOREIGN KEY (id_cidade) REFERENCES Cidade(id)
);
