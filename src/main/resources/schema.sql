

USE digital_skills_wales;

DROP TABLE IF EXISTS outcome_capability;
DROP TABLE IF EXISTS capability;
DROP TABLE IF EXISTS standard;
DROP TABLE IF EXISTS quiz_outcome;
DROP TABLE IF EXISTS outcome;
DROP TABLE IF EXISTS quiz;



CREATE TABLE quiz (
                      id BIGINT NOT NULL AUTO_INCREMENT,
                      title VARCHAR(150) NOT NULL,
                      description VARCHAR(255) NOT NULL,
                      created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
                      PRIMARY KEY (id)
);

CREATE TABLE outcome (
                         id BIGINT NOT NULL AUTO_INCREMENT,
                         title VARCHAR(150) NOT NULL,
                         description VARCHAR(255) NOT NULL,
                         PRIMARY KEY (id)

);

CREATE TABLE quiz_outcome (
                               quiz_id BIGINT NOT NULL,
                               outcome_id BIGINT NOT NULL,
                               PRIMARY KEY (quiz_id, outcome_id),
                               FOREIGN KEY (quiz_id) REFERENCES quiz(id) ON DELETE CASCADE,
                               FOREIGN KEY (outcome_id) REFERENCES outcome(id) ON DELETE CASCADE
);


CREATE TABLE standard (
                          id BIGINT NOT NULL AUTO_INCREMENT,
                          title VARCHAR(150) NOT NULL,
                          PRIMARY KEY (id)
);

CREATE TABLE capability (
                            id BIGINT NOT NULL AUTO_INCREMENT,
                            title VARCHAR(150) NOT NULL,
                            description TEXT NOT NULL,
                            assessment_item VARCHAR(255),
                            PRIMARY KEY (id)

);


CREATE TABLE capability_standard (
                                     capability_id BIGINT NOT NULL,
                                     standard_id BIGINT NOT NULL,
                                     PRIMARY KEY (capability_id, standard_id),
                                     FOREIGN KEY (standard_id) REFERENCES standard(id) ON DELETE CASCADE,
                                     FOREIGN KEY (capability_id) REFERENCES capability(id) ON DELETE CASCADE

);

CREATE TABLE outcome_capability (
                                    outcome_id BIGINT NOT NULL,
                                    capability_id BIGINT NOT NULL,
                                    PRIMARY KEY (outcome_id, capability_id),
                                    FOREIGN KEY (capability_id) REFERENCES capability(id) ON DELETE CASCADE,
                                    FOREIGN KEY (outcome_id) REFERENCES outcome(id) ON DELETE CASCADE
);






