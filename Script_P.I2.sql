create database Cinemix;
use cinemix;

-- CRIANDO AS TABELAS -- 

create table administradores(
ID int not null auto_increment primary key,
Nome varchar(100) not null,
Email varchar(144) not null,
Cargo varchar(100) not null
)default charset utf8mb4;


create table cliente(
ID int not null auto_increment primary key,
Nome varchar(100) not null,
Email varchar(144) not null,
Telefone char(20) not null,
CPF char(20) not null
)default charset utf8mb4;

create table filme(
ID int not null auto_increment primary key,
Titulo varchar(244) not null,
Genero char(40) not null,
Ano date,
Duracao time,
Faixa_etaria char(3)
)default charset utf8mb4;


create table pagamento(
ID int not null auto_increment primary key,
Metodo varchar(45) not null
)default charset utf8mb4;

create table compra(
ID int not null auto_increment primary key,
Valor decimal(10,2),
Data_compra date
)default charset utf8mb4;


create table aluguel(
ID int not null auto_increment primary key,
Data_inicio date,
Data_devolucao date
)default charset utf8mb4;
alter table aluguel
add column valor decimal(10,2);

-- ADICIONANDO CHAVES ESTRANGEIRAS --

-- pagamento --
alter table pagamento
add column ID_cliente int,
add foreign key (ID_cliente) references cliente(id);
select * from pagamento;

-- compra -- 
alter table compra
add column ID_cliente int,
add column ID_filme int,
add column ID_pagamento int,
add foreign key (ID_cliente) references cliente(id),
add foreign key (ID_filme) references filme(id),
add foreign key (ID_pagamento) references pagamento(id);
select * from compra;

-- aluguel --
alter table aluguel
add column ID_cliente int,
add column ID_filme int,
add column ID_pagamento int,
add foreign key (ID_cliente) references cliente(id),
add foreign key (ID_filme) references filme(id),
add foreign key (ID_pagamento) references pagamento(id);
select * from aluguel;

-- INSERINDO DADOS NAS TABELAS --

-- administradores --
insert into administradores (nome, email, cargo) values
('Thales Alberto','Thalesal90@gmail.com','ADM_SUPER'),
('Roger Tavares','Rogertav1999@gmail.com','Moderador'),
('Samantha Teixeira','Teixsamantha@gmail.com','Moderador'),
('Jhonatan Alves','jhon_alvs@gmail.com','Moderador');


-- cliente --
insert into cliente (nome, email, telefone, CPF) values
('Roberta Silva','roberta20@gmail.com','(11) 97620-7135', '332.215.723-65'),
('Joaquim Tavares','joaquim78@gmail.com','(61) 98027-9220', '278.673.768-90'),
('Pedro Ferreira','pedrofe2910@gmail.com','(11) 97689-9021', '952.097.258-25'),
('Monica De Souza','monisouza90@gmail.com','(21) 95023-8230', '214.531.703-10');


-- filme --
insert into filme (titulo, genero, ano, duracao, faixa_etaria) values
('Pecadores', 'Ação, Terror, Suspense', '2025-04-17', '02:17:00', '+16'),
('O Chamado da Floresta', 'Aventura, Drama', '2020-02-20', '01:40:00', '+12'),
('Homem-Aranha', 'Ação, Ficção', '2002-05-17', '02:06:00', 'L'),
('Interestelar', 'Ficção científica, Aventura', '2014-11-06', '02:49:00', '+10');


-- pagamento --
insert into pagamento (ID_cliente, metodo) values
('2', 'Cartão de Crédito'),
('3','pix'),
('2','Cartão de Débito'),
('1','PIX');

update pagamento set metodo = 'Boleto' where id = 2;
update pagamento set ID_cliente = '1' where id = 1;
update pagamento set ID_cliente = '2' where id = 2;
update pagamento set ID_cliente = '3' where id = 3;
update pagamento set ID_cliente = '4' where id = 4;

-- compra --
insert into compra (ID_cliente, ID_Filme, ID_pagamento, valor, data_compra) values
('1','2','1','18.50','2025-03-09'),
('2','1','2','20.90','2025-06-10'),
('3','4','3','15.80','2025-10-29'),
('4','3','4','10.00','2025-09-15');

-- aluguel --
insert into aluguel (ID_cliente, ID_Filme, ID_pagamento, valor, Data_inicio,
Data_devolucao) values
('1', '2', '1', '9.25', '2025-09-10', '2021-09-18'),
('2', '1', '2', '10.45', '2025-10-02', '2025-10-10'),
('3', '4', '3', '7.09', '2025-01-22', '2025-01-30'),
('4', '3', '4', '7.00', '2025-08-30', '2025-09-05');


-- EXIBIÇÃO DE DADOS COM SELECT E WHERE --
-- administradores --
select nome, cargo, email 
from administradores;

select * from administradores
where cargo = 'moderador';

-- cliente -- 
select nome, email, telefone, cpf
from cliente;

select * from cliente 
where telefone like '(1%';

-- filme --
select titulo, genero, ano, duracao, faixa_etaria
from filme;

select * from filme
where ano >= '2020-01-01';

-- pagamento --
select c.nome, p.metodo
from pagamento p
join cliente c on c.id = p.id_cliente;

-- compra --
select c.nome, f.titulo, p.metodo, cl.valor
from compra cl
join cliente c on c.id = cl.id_cliente
join filme f on f.id = cl.id_filme
join pagamento p on p.id = cl.id_pagamento
where valor > 10.00;

-- aluguel --
select c.nome, f.titulo, p.metodo, a.valor
from aluguel a 
join cliente c on c.id = a.id_cliente
join filme f on f.id = a.id_filme
join pagamento p on p.id = a.id_pagamento
where valor > '5.00';


-- EDIÇÃO DOS DADOS (UPDATE/DELETE) --
-- Administradores --
update administradores 
set cargo = 'ADM_Super'
where id = '3';
select * from administradores;

delete from administradores
where id = '2';
select * from administradores;

-- aluguel --
update aluguel
set valor = '5.00'
where id = '4';

delete from aluguel
where ID_cliente = '2';
delete from aluguel
where ID_filme = '1';

delete from aluguel
where ID_filme = '4';
select * from aluguel;

-- compra --
update compra
set data_compra = '2025-10-29'
where id = '3';

delete from compra
where ID_cliente = '2';
delete from compra 
where id_filme = '1';

delete from compra
where ID_filme = '4';
select * from compra;

-- pagamento --
update pagamento
set metodo = 'Cartão de Crédito'
where id = '2';

delete from pagamento
where ID_cliente = '2';
select * from pagamento;

-- cliente --
update cliente
set telefone = '(11) 8657-8910'
where id = '3';

delete from cliente
where ID = '2';
select * from cliente;

-- filme -- 
update filme 
set faixa_etaria = '+13'
where id = '3';

delete from filme
where id = '4';
select * from filme;



-- AJUSTANDO PARA O P.I 2 --

-- ALTERANDO A TABELA DOS FILMES --
ALTER TABLE filme
MODIFY COLUMN Genero VARCHAR(244);

ALTER TABLE filme
MODIFY COLUMN Faixa_etaria VARCHAR(3);

-- ADM'S --
ALTER TABLE administradores
DROP COLUMN Cargo;

ALTER TABLE administradores
ADD COLUMN Senha VARCHAR(244) NOT NULL;

ALTER TABLE administradores
ADD COLUMN conf_senha VARCHAR(244) NOT NULL;

ALTER TABLE administradores
MODIFY COLUMN Email VARCHAR(244) UNIQUE NOT NULL;

UPDATE administradores
set senha = 'thal90'
WHERE ID = '1';

UPDATE administradores
set senha = 'saTeixeira'
WHERE ID = '3';

UPDATE administradores
set senha = 'jhonAl'
WHERE ID = '4';

DELETE FROM administradores WHERE id =  '22';

select nome, email, senha
from administradores;

select * from administradores;

ALTER TABLE administradores DROP COLUMN conf_senha;

-- CLIENTE --
select * from cliente;

ALTER TABLE cliente
ADD COLUMN Senha VARCHAR(244) NOT NULL;

ALTER TABLE cliente
MODIFY COLUMN Email VARCHAR(244) UNIQUE NOT NULL;

ALTER TABLE cliente
DROP COLUMN Telefone;

ALTER TABLE cliente
DROP COLUMN CPF;

UPDATE cliente
set senha = 'monisouza90'
WHERE ID = '4';

-- PAGAMENTO --
SELECT * FROM pagamento;

select c.nome, p.metodo
from pagamento p
join cliente c on c.id = p.id_cliente;