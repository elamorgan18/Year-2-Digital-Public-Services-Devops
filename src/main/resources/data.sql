USE digital_skills_wales;


INSERT INTO quiz (title, description) VALUES
    ('Skills Self Assessment', 'A quiz to assess your current digital and professional skills level.');


INSERT INTO outcome (title, description) VALUES ('Building a team', 'Building a team description.');
INSERT INTO outcome (title, description) VALUES ('Designing a user journey', 'Designing a user journey description.');


INSERT INTO quiz_outcome (quiz_id, outcome_id) VALUES (1, 1);
INSERT INTO quiz_outcome (quiz_id, outcome_id) VALUES (1, 2);

INSERT INTO standard (title) VALUES ("Focus on the current and future wellbeing of people in Wales");
INSERT INTO standard (title) VALUES ("Design services in Welsh and English");

INSERT INTO capability (title, description, assessment_item) VALUES ("Understand how users currently interact with the service", "Users can blah blah", "I can understand how users interact with our service");

INSERT INTO outcome_capability (outcome_id, capability_id) VALUES (1, 1);

INSERT INTO capability_standard (capability_id, standard_id) VALUES (1, 1);