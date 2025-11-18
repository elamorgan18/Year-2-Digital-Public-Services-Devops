USE digital_skills_wales;

INSERT INTO outcome (title, description) VALUES ("Building a Team", "building a team description");
INSERT INTO outcome (title, description) VALUES ("Designing a user journey", "designing a user journey description");
INSERT INTO outcome (title, description) VALUES ("Deigning Content", "Designing content description");
INSERT INTO outcome (title, description) VALUES ("Managing a service", "Managing a service description");
INSERT INTO outcome (title, description) VALUES ("Managing technology for a service", "Managing technolofy for a service description");
INSERT INTO outcome (title, description) VALUES ("Managing data for a service", "Managing data for a service description");


INSERT INTO digital_service_standard (title, description) VALUES ("Focus on the current and future wellbeing of people in Wales", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Design services in Welsh and English", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Understand users and their needs", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Provide a joined experience", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Make sure everyone can use the service", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Have an empowered service owner", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Have a multidiciplinary team", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Iterate and improve frequently", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Work in the open", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Use scalable technology", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Consider ethics privacy and security throughout", "description of this");
INSERT INTO digital_service_standard (title, description) VALUES ("Use data to make desicions", "description of this");

INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can share improvments to the service", "Share imporvements", "Users can ....", 2);
INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can establish clear roles and responsibilities", "Establish clear roles adn responsibilities", "Users can ....",1 );
INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can understand security risks and mitigate them", "Understand security risks", "Users can ....", 5 );
INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can test content with users and peers", "Test your content", "Users can .... ", 3 );
INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can communicatate progress and decisions with evidence", "Communicate progress and decisions", "Users can ...", 4);
INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can ensure technology meets relevant standards", "Ensure technology meets relevant Standards", "Users can ....", 5);

-- Need the rest in here

INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (1, 9);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (2, 7);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (3, 11);
-- assessment_item 4 has 5 digital service standards attached
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (4, 1);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (4, 2);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (4, 3);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (4, 5);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (4, 12);

-- assessment_item 5 has 4 digital service standards attached
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (5, 6);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (5, 8);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (5, 9);
INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (5, 12);

INSERT INTO assessment_item_digital_service_standard (assessment_item_id, digital_service_standard_id) VALUES (6, 10);

-- Inserts dummy user data into the users table
-- This can be deleted if not necessary/when not needed if useful in the meantime
INSERT INTO users (
    username,
    email,
    password_hash,
    role,
    first_name,
    last_name,
    created_at,
    updated_at
) VALUES (
             'user1',
             'user1@example.com',
             'comsc',
             'user',
             'John',
             'Doe',
             NOW(),
             NOW()
         );