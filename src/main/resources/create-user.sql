DROP USER IF EXISTS 'comsc'@'localhost';
CREATE USER 'comsc'@'localhost' IDENTIFIED BY 'comsc';
GRANT SELECT, INSERT, DROP, UPDATE, DELETE, CREATE, CREATE VIEW on digital_skills_wales.* TO 'comsc'@'localhost';
FLUSH PRIVILEGES;
EXIT;