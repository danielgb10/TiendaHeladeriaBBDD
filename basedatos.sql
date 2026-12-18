create database if not exists heladeria;
--
use heladeria;
--
create table if not exists helados (
	idhelado int auto_increment primary key,
    tamano varchar(50) not null,
    sabor varchar(50) not null,
    tipocono varchar(50) not null,
    numbolas int not null,
    toppings varchar(50) not null,
    fechacompra date,
    precio float not null);
--
create table clientes (
	idcliente int auto_increment primary key,
    nombre varchar(50) not null,
    apellidos varchar(100) not null,
    telefono varchar(9) not null,
    correoelectronico varchar(100) not null,
    tipocliente varchar(50));
--
create table pedidos (
	idpedido int auto_increment primary key,
    idcliente int not null,
    fechapedido date not null,
    fechaentrega date not null,
    importetotal float not null,
    estado varchar(50));
--
alter table pedidos
add foreign key(idcliente) references clientes(idcliente);
--
delimiter ||
create function existeHelado(f_sabor varchar(50))
returns bit
reads sql data
begin
	declare i int;
    set i = 0;
    
    while (i<(select max(idhelado) from helados)) do
		if ((select sabor from helados
			where idhelado = (i + 1)) like f_sabor)
			then return 1;
        end if;
        
        set i = i + 1;
        end while;
        
        return 0;
end; ||
delimiter ;
--
delimiter ||
create function existeCliente(f_nombre varchar(150))
returns bit
reads sql data
begin
	declare i int;
    set i = 0;
    
    while (i<(select max(idcliente) from clientes)) do
		if ((select concat(apellidos, ", ", nombre) from clientes
			where idcliente = (i + 1)) like f_nombre)
		then return 1;
        end if;
        
        set i = i + 1;
	end while;
    
    return 0;
end ||
delimiter ;
--
delimiter ||
create function existePedido(f_idpedido int)
returns bit
reads sql data
begin
	declare i int;
    set i = 0;
    
   while (i<(select max(idpedido) from pedidos)) do
      if ((select idpedido from pedidos
           where idpedido=(i+1)) = f_idpedido)
      then return 1;
      end if;
        
        set i = i + 1;
	end while;
    
    return 0;
end ||
delimiter ;