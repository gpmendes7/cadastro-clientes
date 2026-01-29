DDL -> Data Definition Language
DML -> Data Manipulation Language

create table clientes (
	codigo varchar(100) not null primary key,
	nome varchar(100) not null,
	sexo char(1) not null,
	cpf varchar(11) not null,
	idade integer
);

drop table clientes;
alter table clientes rename column nome to nome_cliente;

insert into clientes (codigo, nome, sexo, cpf, idade)
values ('00001', 'Maria', 'F', '01234567890', 20);

insert into clientes (codigo, nome, sexo, cpf, idade)
values ('00002', 'Jose', 'M', '11234567899', 25);

select codigo, nome, sexo 
from clientes;

select *
from clientes
where nome = 'Maria';

select *
from clientes
where nome = 'Maria' and idade < 25;

delete from clientes where codigo = '00002';

update clientes 
set nome = 'Maria de Fatima'
where codigo = '00001';
