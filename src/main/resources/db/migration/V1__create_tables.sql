CREATE TABLE category (
    id BIGSERIAL PRIMARY KEY,
    descricao VARCHAR(120) NOT NULL
);

CREATE TABLE task (
    id BIGSERIAL PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    descricao VARCHAR(2000),
    category_id BIGINT NOT NULL,
    data_hora TIMESTAMP NOT NULL,
    CONSTRAINT fk_task_category
        FOREIGN KEY (category_id)
        REFERENCES category (id)
);
