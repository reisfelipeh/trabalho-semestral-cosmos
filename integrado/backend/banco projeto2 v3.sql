
-- ==========================================
-- 1. TABELA DE ANIMAIS
-- ==========================================

CREATE TABLE animais (
    animal_id SERIAL PRIMARY KEY,
    animal_nome VARCHAR(100) NOT NULL,
    animal_img VARCHAR(255) NOT NULL
);


-- ==========================================
-- 2. CADASTRO DOS ANIMAIS
-- ==========================================

INSERT INTO animais (animal_nome, animal_img)
VALUES
('Cachorro', 'imagens/cachorro.png'),
('Cavalo', 'imagens/cavalo.png'),
('Coelho', 'imagens/coelho.png'),
('Elefante', 'imagens/elefante.png'),
('Galinha', 'imagens/galinha.png'),
('Gato', 'imagens/gato.png'),
('Girafa', 'imagens/girafa.png'),
('Leão', 'imagens/leao.png'),
('Logo', 'imagens/logo.png'),
('Macaco', 'imagens/macaco.png'),
('Ovelha', 'imagens/ovelha.png'),
('Panda', 'imagens/panda.png'),
('Pato', 'imagens/pato.png'),
('Pinguim', 'imagens/pinguim.png'),
('Porco', 'imagens/porco.png'),
('Tigre', 'imagens/tigre.png'),
('Urso', 'imagens/urso.png'),
('Vaca', 'imagens/vaca.png'),
('Zebra', 'imagens/zebra.png');


-- ==========================================
-- 3. TABELA DE USUARIOS
-- ==========================================

CREATE TABLE usuarios (
    usuario_id SERIAL PRIMARY KEY,

    usuario_nome VARCHAR(50) NOT NULL,

    usuario_email VARCHAR(100) NOT NULL UNIQUE,

    usuario_senha VARCHAR(255) NOT NULL,

    usuario_criado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);


-- ==========================================
-- 4. TABELA DE RANKING
-- ==========================================

CREATE TABLE ranking (
    ranking_id SERIAL PRIMARY KEY,

    usuario_id INT NOT NULL,

    dificuldade VARCHAR(10) NOT NULL,

    melhor_tempo INT NOT NULL,

    menor_tentativas INT NOT NULL,

    atualizado_em TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    CONSTRAINT fk_ranking_usuario
        FOREIGN KEY (usuario_id)
        REFERENCES usuarios(usuario_id)
        ON DELETE CASCADE,

    CONSTRAINT chk_dificuldade
        CHECK (dificuldade IN ('facil', 'medio', 'dificil')),

    CONSTRAINT chk_tempo
        CHECK (melhor_tempo >= 0),

    CONSTRAINT chk_tentativas
        CHECK (menor_tentativas >= 0),

    CONSTRAINT uk_usuario_dificuldade
        UNIQUE (usuario_id, dificuldade)
);


-- ==========================================
-- 5. CONSULTAR TODOS OS ANIMAIS
-- ==========================================

SELECT * FROM animais;


-- ==========================================
-- 6. CONSULTAR TODOS OS USUARIOS
-- ==========================================

SELECT * FROM usuarios;


-- ==========================================
-- 7. CONSULTAR RANKING DE UM USUARIO
-- ==========================================

SELECT
    dificuldade,
    melhor_tempo,
    menor_tentativas,
    atualizado_em
FROM ranking
WHERE usuario_id = 1
ORDER BY
    CASE dificuldade
        WHEN 'facil' THEN 1
        WHEN 'medio' THEN 2
        WHEN 'dificil' THEN 3
    END;
