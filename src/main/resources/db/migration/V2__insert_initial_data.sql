INSERT INTO times (nome, cidade, fundacao) VALUES
                                               (
                                                   'São Paulo FC',
                                                   'São Paulo',
                                                   '1930-01-25'
                                               ),
                                               (
                                                   'SC Corinthians Paulista',
                                                   'São Paulo',
                                                   '1910-09-01'
                                               ),
                                               (
                                                   'SE Palmeiras',
                                                   'São Paulo',
                                                   '1914-08-26'
                                               ),
                                               (
                                                   'Santos FC',
                                                   'Santos',
                                                   '1912-04-14'
                                               );


INSERT INTO jogadores (nome, posicao, numero_camisa, time_id) VALUES
    ('Lucas Moura', 'Meia-Atacante', 7, 1),
    ('Jonathan Calleri', 'Atacante', 9, 1),
    ('Rafinha', 'Lateral-Direito', 13, 1);

INSERT INTO jogadores (nome, posicao, numero_camisa, time_id) VALUES
    ('Cássio', 'Goleiro', 12, 2),
    ('Fagner', 'Lateral-Direito', 23, 2),
    ('Yuri Alberto', 'Atacante', 9, 2);

INSERT INTO jogadores (nome, posicao, numero_camisa, time_id) VALUES
    ('Gustavo Gómez', 'Zagueiro', 15, 3),
    ('Raphael Veiga', 'Meia', 23, 3),
    ('Endrick', 'Atacante', 9, 3);

INSERT INTO jogadores (nome, posicao, numero_camisa, time_id) VALUES
    ('João Paulo', 'Goleiro', 34, 4),
    ('Furch', 'Atacante', 11, 4),
    ('Soteldo', 'Ponta', 10, 4);


INSERT INTO users (username, password, enabled, roles) VALUES (
    'admin',
    '$2a$10$FWxsMhierk48LRcSJ9GS7OdHzTEvMSUuj7jHmdH7tSzJn/4OJrEOy',
    TRUE,
    'ADMIN'
    ),
    (
    'user',
    '$2a$10$FWxsMhierk48LRcSJ9GS7OdHzTEvMSUuj7jHmdH7tSzJn/4OJrEOy',
    TRUE,
    'USER'
    );