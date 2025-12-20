-- USE digital_skills_wales;

SET FOREIGN_KEY_CHECKS = 0;
DROP TABLE IF EXISTS team_users;
DROP TABLE IF EXISTS team_managers;
DROP TABLE IF EXISTS info_page_submission;
DROP TABLE IF EXISTS teams;
DROP TABLE IF EXISTS assessment_item_transferable_skills;
DROP TABLE IF EXISTS transferable_skills;
DROP VIEW IF EXISTS user_authorities;
DROP TABLE IF EXISTS users_roles;
DROP TABLE IF EXISTS roles;
DROP TABLE IF EXISTS user_assessment_status;
DROP TABLE IF EXISTS users;
DROP TABLE IF EXISTS assessment_item_digital_service_standard;
DROP TABLE IF EXISTS assessment_item;
DROP TABLE IF EXISTS digital_service_standard;
DROP TABLE IF EXISTS outcome;
SET FOREIGN_KEY_CHECKS = 1;





CREATE TABLE outcome (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         title VARCHAR(255) NOT NULL UNIQUE,
                         description VARCHAR(255) NOT NULL,
                         PRIMARY KEY (id)
);

CREATE TABLE assessment_item (
                                 id BIGINT NOT NULL AUTO_INCREMENT,
                                 title VARCHAR(255) NOT NULL UNIQUE,
                                 capability VARCHAR(255) NOT NULL, -- an assessment_item only has one capability so store it here. These are different for each assessment_item so store it here directly.
                                 description TEXT NOT NULL,
                                 outcome_id BIGINT NOT NULL, -- an assessment_item only has one outcome so store it here. These can be the same for many assessment_items so store an id here to avoid duplication.
                                 PRIMARY KEY (id),
                                 FOREIGN KEY (outcome_id) REFERENCES outcome (id) ON DELETE CASCADE
);


CREATE TABLE digital_service_standard (
                                          id BIGINT NOT NULL AUTO_INCREMENT,
                                          title VARCHAR(255) NOT NULL UNIQUE,
                                          description VARCHAR(255) NOT NULL,
                                          PRIMARY KEY (id)
);

-- An assessment_item can have more than one digital_service_standard so this table links assessment_item to their digital_service_standards.
CREATE TABLE assessment_item_digital_service_standard (
                                                          assessment_item_id BIGINT NOT NULL,
                                                          digital_service_standard_id BIGINT NOT NULL,
                                                          PRIMARY KEY (assessment_item_id, digital_service_standard_id),
                                                          FOREIGN KEY (assessment_item_id) REFERENCES assessment_item (id) ON DELETE CASCADE,
                                                          FOREIGN KEY (digital_service_standard_id) REFERENCES digital_service_standard (id) ON DELETE CASCADE
);

-- In the Java code you will have:
-- AssessmentItemController --> AssessmentItemService --> AssessmentItemRepo --> gets all of the entries in the assessment_item table.

-- Create the users table
CREATE TABLE users (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       username VARCHAR(255) NOT NULL UNIQUE,
                       password VARCHAR(255) NOT NULL,
                       email VARCHAR(255) NOT NULL UNIQUE,
                       full_name VARCHAR(255) NOT NULL,
                       telephone VARCHAR(25),
                       theme VARCHAR(20) DEFAULT 'light',
                       high_contrast BOOLEAN DEFAULT FALSE,
                       language VARCHAR(5) DEFAULT 'en',
                       PRIMARY KEY (id)
);

CREATE TABLE roles (
                       id INT NOT NULL AUTO_INCREMENT,
                       name VARCHAR(50) NOT NULL UNIQUE,
                       PRIMARY KEY (id)
);

CREATE TABLE users_roles (
                             user_id BIGINT NOT NULL,
                             role_id INT NOT NULL,
                             PRIMARY KEY (user_id, role_id),
                             FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
                             FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
);

CREATE VIEW IF NOT EXISTS user_authorities AS
SELECT
    u.username AS username,
    r.name AS authority
FROM
    users u
        INNER JOIN
    users_roles ur ON u.id = ur.user_id
        INNER JOIN
    roles r ON ur.role_id = r.id;



CREATE TABLE transferable_skills (
                                     id BIGINT NOT NULL AUTO_INCREMENT,
                                     title VARCHAR(255) NOT NULL UNIQUE,
                                     description VARCHAR(255) NOT NULL,
                                     PRIMARY KEY (id)
);

CREATE TABLE assessment_item_transferable_skills (
                                                     assessment_item_id BIGINT NOT NULL,
                                                     transferable_skills_id BIGINT NOT NULL,
                                                     PRIMARY KEY (assessment_item_id, transferable_skills_id),
                                                     FOREIGN KEY (assessment_item_id) REFERENCES assessment_item (id) ON DELETE CASCADE,
                                                     FOREIGN KEY (transferable_skills_id) REFERENCES transferable_skills (id) ON DELETE CASCADE
);

CREATE TABLE teams (
                       id BIGINT NOT NULL AUTO_INCREMENT,
                       title VARCHAR(100) NOT NULL UNIQUE,
                       description TEXT,
                       date_created DATETIME DEFAULT CURRENT_TIMESTAMP,
                       PRIMARY KEY (id)
);


CREATE TABLE info_page_submission (
                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                      name VARCHAR(255) NOT NULL,
                                      email VARCHAR(255) NOT NULL,
                                      phone_number VARCHAR(50),
                                      created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                                      PRIMARY KEY (id)
);

CREATE TABLE user_assessment_status
(
    user_id            BIGINT  NOT NULL,
    assessment_item_id BIGINT  NOT NULL,
    is_complete        BOOLEAN NOT NULL DEFAULT FALSE,
    status_level       VARCHAR(50),
    last_updated       DATETIME,
    PRIMARY KEY (user_id, assessment_item_id),
    FOREIGN KEY (user_id) REFERENCES users (id) ON DELETE CASCADE,
    FOREIGN KEY (assessment_item_id) REFERENCES assessment_item (id) ON DELETE CASCADE
);

CREATE TABLE team_managers (
                               team_id BIGINT NOT NULL,
                               user_id BIGINT NOT NULL,
                               PRIMARY KEY (team_id, user_id),
                               FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
                               FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

CREATE TABLE team_users (
                              team_id BIGINT NOT NULL,
                              user_id BIGINT NOT NULL,
                              PRIMARY KEY (team_id, user_id),
                              FOREIGN KEY (team_id) REFERENCES teams(id) ON DELETE CASCADE,
                              FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);