/* Remove a coluna antiga */
ALTER TABLE tasks DROP COLUMN task_date;

/* Adiciona a nova coluna de data e hora */
ALTER TABLE tasks ADD COLUMN task_datetime TIMESTAMP WITH TIME ZONE NOT NULL;