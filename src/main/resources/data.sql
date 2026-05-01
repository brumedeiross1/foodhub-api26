CREATE TABLE IF NOT EXISTS users (
                       id SERIAL PRIMARY KEY,
                       nome VARCHAR(100),
                       email VARCHAR(100) UNIQUE,
                       login VARCHAR(50),
                       senha VARCHAR(100),
                       endereco VARCHAR(255),
                       tipo VARCHAR(30),
                       data_ultima_alteracao TIMESTAMP
);

INSERT INTO users (nome, email, login, senha, endereco, tipo)
SELECT 'Bruno', 'bruno@mail.com', 'bms1234', '123456', 'Rua das Flores', 'CLIENTE'
WHERE NOT EXISTS (
    SELECT 1 FROM users WHERE email = 'bruno@mail.com'
);
