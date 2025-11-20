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



-- inserting the transferable skills

INSERT INTO transferable_skills (title, description) VALUES ("Stakeholder engagement", "Ability to build trust and maintain productive relationships with diverse stakeholders across projects.");
INSERT INTO transferable_skills (title, description) VALUES ("Interpersonal skills", "Skilled at fostering collaboration and rapport in team environments through empathy and clear communication.");
INSERT INTO transferable_skills (title, description) VALUES ("Decision-making", "Confident in analyzing complex information and making timely, strategic decisions under pressure.");
INSERT INTO transferable_skills (title, description) VALUES ("Adaptability", "Thrive in dynamic environments, quickly adjusting to new challenges and shifting priorities.");
INSERT INTO transferable_skills (title, description) VALUES ("Communication", "Articulate communicator with experience presenting ideas clearly to technical and non-technical audiences.");
INSERT INTO transferable_skills (title, description) VALUES ("Strategic thinking", "Adept at identifying long-term opportunities and aligning actions with organizational goals.");
INSERT INTO transferable_skills (title, description) VALUES ("Conflict management", "Skilled in resolving disputes constructively, promoting understanding and cooperation.");
INSERT INTO transferable_skills (title, description) VALUES ("Facilitation", "Experienced in guiding group discussions to productive outcomes, ensuring all voices are heard.");
INSERT INTO transferable_skills (title, description) VALUES ("Active listening", "Attentive listener who ensures understanding before responding, fostering trust and clarity.");
INSERT INTO transferable_skills (title, description) VALUES ("Problem-solving", "Resourceful in diagnosing issues and implementing effective, sustainable solutions.");
INSERT INTO transferable_skills (title, description) VALUES ("Positive attitude", "Bring enthusiasm and optimism to every task, boosting team energy and resilience.");
INSERT INTO transferable_skills (title, description) VALUES ("Emotional intelligence", "Navigate complex social dynamics with self-awareness and sensitivity to others.");

INSERT INTO transferable_skills (title, description) VALUES ("Organisation", "Effective management of time, resources, and tasks to ensure efficiency and timely project completion.");
INSERT INTO transferable_skills (title, description) VALUES ("Collaboration", "Proven ability to work harmoniously and productively with others toward a shared objective.");
INSERT INTO transferable_skills (title, description) VALUES ("Accountability", "Taking ownership of actions, decisions, and results, and being reliable to stakeholders.");
INSERT INTO transferable_skills (title, description) VALUES ("Data analysis", "Skill in inspecting, cleaning, transforming, and modeling data to discover useful information and support decision-making.");
INSERT INTO transferable_skills (title, description) VALUES ("Empathy", "Ability to understand and share the feelings of another, which aids in communication and teamwork.");
INSERT INTO transferable_skills (title, description) VALUES ("Critical thinking", "The objective analysis and evaluation of an issue in order to form a judgment.");
INSERT INTO transferable_skills (title, description) VALUES ("User engagement", "Designing interactions and experiences that capture attention and motivate users to interact with a product or service.");
INSERT INTO transferable_skills (title, description) VALUES ("Curiosity", "A strong desire to learn or know something, driving exploration and continuous improvement.");
INSERT INTO transferable_skills (title, description) VALUES ("Open-mindedness", "Willingness to consider new ideas, perspectives, or different ways of doing things, even when they conflict with prior beliefs.");
INSERT INTO transferable_skills (title, description) VALUES ("Prioritisation", "Skillful in assessing tasks, defining importance, and ordering activities to maximize efficiency and achieve key goals.");
INSERT INTO transferable_skills (title, description) VALUES ("Creativity", "The use of imagination or original ideas to generate new solutions, methods, or artistic works.");

INSERT INTO transferable_skills (title, description) VALUES ("Presenting", "Skilled in developing and delivering engaging presentations to various audiences, simplifying complex information and driving message retention.");
INSERT INTO transferable_skills (title, description) VALUES ("Transparency", "Committed to open and honest communication, ensuring stakeholders are fully informed about progress, challenges, and decisions.");
INSERT INTO transferable_skills (title, description) VALUES ("Influencing", "Ability to ethically and effectively persuade others to adopt a course of action, idea, or perspective, without relying on formal authority.");


-- Inserts for connecting the assessment item to the transferable skill related to them

--assessment item 1
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 5);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 1);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 4);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 14);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 26);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 24);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 25);

-- assessment item 2
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 5);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 6);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 7);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 8);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 9);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 10);

-- assessment item 3
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (3, 18);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (3, 14);

-- assessment item 4
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 21);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 9);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 5);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 10);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 4);

-- assessment item 5

INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 5);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 1);
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 25);

-- assessment item 6

INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 1);


-- Inserts dummy user data into the users table
-- This can be deleted if not necessary/when not needed if useful in the meantime
INSERT INTO users (
    username,
    email,
    password_hash,
    role,
    first_name,
    last_name,
    telephone,
    created_at,
    updated_at
) VALUES (
             'user1',
             'user1@example.com',
             'comsc',
             'user',
             'John',
             'Doe',
             '07456342678',
             NOW(),
             NOW()
         );