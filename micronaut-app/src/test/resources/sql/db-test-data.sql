DROP TABLE IF EXISTS wallet;
DROP TABLE IF EXISTS account;
CREATE TABLE account (
	id SERIAL PRIMARY KEY,
	email VARCHAR ( 50 ) NOT NULL,
	first_name VARCHAR ( 50 ) NOT NULL,
	last_name VARCHAR ( 50 ) NOT NULL,
	date_of_birth DATE NOT NULL,
	primary_currency VARCHAR ( 50 ) NOT NULL
);
CREATE TABLE wallet (
	id SERIAL PRIMARY KEY,
	account_id INT NOT NULL REFERENCES account (id),
	currency VARCHAR ( 50 ) NOT NULL,
	money_amount INT NOT NULL,
	UNIQUE (account_id, currency)
);

INSERT INTO account (id, email, first_name, last_name, date_of_birth, primary_currency) VALUES
    (DEFAULT, 'alice@mail.com', 'Alice', 'Anderson', '1991-01-21', 'USD'),
    (DEFAULT, 'bob@mail.com', 'Bob', 'Brown', '1992-02-22', 'USD'),
    (DEFAULT, 'conor@mail.com', 'Conor', 'Carter', '1993-03-23', 'USD'),
    (DEFAULT, 'dilan@mail.com', 'Dilan', 'Davis', '1994-04-24', 'USD'),
    (DEFAULT, 'eva@mail.com', 'Eva', 'Edwards', '1995-05-25', 'USD'),
    (DEFAULT, 'frank@mail.com', 'Frank', 'Fox', '1996-06-26', 'GBP'),
    (DEFAULT, 'grace@mail.com', 'Grace', 'Green', '1997-07-27', 'USD'),
    (DEFAULT, 'henry@mail.com', 'Henry', 'Hill', '1998-08-28', 'USD'),
    (DEFAULT, 'ivy@mail.com', 'Ivy', 'Irwin', '1999-09-29', 'USD'), -- no wallet in primary currency
    (DEFAULT, 'jack@mail.com', 'Jack', 'Jones', '2000-10-30', 'CHF'); -- no exchange rate for CHF

INSERT INTO wallet (account_id, currency, money_amount) VALUES
    (1, 'USD', 340),
    (2, 'USD', 573),
    (3, 'USD', 79),
    (4, 'USD', 33),
    (5, 'USD', 100),
    (6, 'GBP', 80),
    (7, 'USD', 200),
    (7, 'GBP', 60),
    (8, 'USD', 300),
    (9, 'EUR', 50),
    (10, 'CHF', 70),
    (8, 'GBP', 40); -- not next to the other wallet, rows of one account may come apart in a join
