CREATE TABLE IF NOT EXISTS times (
                                     id SERIAL PRIMARY KEY,
                                     nome VARCHAR(100) NOT NULL UNIQUE,
    cidade VARCHAR(50),
    fundacao DATE
    );

CREATE TABLE IF NOT EXISTS jogadores (
                                         id SERIAL PRIMARY KEY,
                                         nome VARCHAR(100) NOT NULL,
    posicao VARCHAR(50),
    numero_camisa INTEGER,

    time_id INTEGER NOT NULL,
    CONSTRAINT fk_jogador_time FOREIGN KEY (time_id) REFERENCES times(id)
    );

CREATE TABLE IF NOT EXISTS users (
                                     id SERIAL PRIMARY KEY,
                                     username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    enabled BOOLEAN NOT NULL DEFAULT TRUE,
    roles VARCHAR(20) NOT NULL
    );