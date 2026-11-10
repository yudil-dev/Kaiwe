create table if not exists accounts(
	username varchar(255) not null unique,
	password varchar(255) not null
);

create table if not exists decks(
	id serial not null unique,
	name varchar(255) not null unique,
	foreign key (account) references accounts(username)
		on delete cascade
);

create table if not exists cards(
	id serial not null unique,
	prompt varchar(255) not null,
	answer varchar(255) not null,
	foreign key (deck) references accounts(decks)
		on delete cascade
);
