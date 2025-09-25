-- скрипт для создания базы данных lab3db с правильными правами
CREATE DATABASE lab3db;

-- подключение к базе данных
\c lab3db;

-- создание пользователя с правильными правами
CREATE USER lab3user WITH PASSWORD 'password';

-- выдача всех прав на базу данных
GRANT ALL PRIVILEGES ON DATABASE lab3db TO lab3user;

-- выдача прав на схему public
GRANT ALL ON SCHEMA public TO lab3user;

-- выдача прав на создание объектов в схеме public
GRANT CREATE ON SCHEMA public TO lab3user;

-- выдача прав на использование схемы public
GRANT USAGE ON SCHEMA public TO lab3user;

-- выдача прав на все таблицы в схеме public (существующие и будущие)
GRANT ALL PRIVILEGES ON ALL TABLES IN SCHEMA public TO lab3user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON TABLES TO lab3user;

-- выдача прав на последовательности (для auto increment)
GRANT ALL PRIVILEGES ON ALL SEQUENCES IN SCHEMA public TO lab3user;
ALTER DEFAULT PRIVILEGES IN SCHEMA public GRANT ALL ON SEQUENCES TO lab3user;
