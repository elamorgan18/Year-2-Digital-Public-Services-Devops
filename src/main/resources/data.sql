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

-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can share improvments to the service", "Share imporvements", "Users can ....", 2);
-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can establish clear roles and responsibilities", "Establish clear roles adn responsibilities", "Users can ....",1 );
-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can understand security risks and mitigate them", "Understand security risks", "Users can ....", 5 );
-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can test content with users and peers", "Test your content", "Users can .... ", 3 );
-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can communicatate progress and decisions with evidence", "Communicate progress and decisions", "Users can ...", 4);
-- INSERT INTO assessment_item (title, capability, description, outcome_id) VALUES ("I can ensure technology meets relevant standards", "Ensure technology meets relevant Standards", "Users can ....", 5);

-- A. Building a Team (outcome_id = 1)
INSERT INTO assessment_item (id, title, capability, description, outcome_id) VALUES
(1, 'I can establish clear roles and responsibilities', 'Establish clear roles and responsibilities', 'Users can define their team structure and roles.', 1),
(2, 'I can create the environment for team collaboration', 'Create the environment for team collaboration', 'Users can foster an open and collaborative atmosphere.', 1),
(3, 'I can agree ways of working as a team', 'Agree ways of working', 'Users can set clear processes for team deliverables.', 1),
(4, 'I can adapt ways of working based on feedback', 'Adapt ways of working based on feedback', 'Users can adjust team processes based on performance data.', 1),
(5, 'I can identify the capabilities needed in the team', 'Identify the capabilities needed in the team', 'Users can map existing skills against requirements.', 1);

-- B. Designing a user journey (outcome_id = 2)
INSERT INTO assessment_item (id, title, capability, description, outcome_id) VALUES
(6, 'I can share improvements to the service', 'Share improvements', 'Users can communicate changes and benefits widely.', 2),
(7, 'I can implement solutions that have been tested', 'Implement solutions', 'Users can deploy tested and validated solutions.', 2),
(8, 'I can improve a service regularly', 'Improve a service regularly', 'Users can follow a cycle of continuous improvement.', 2),
(9, 'I can ideate potential solutions', 'Ideate potential solutions', 'Users can generate creative options for service challenges.', 2),
(10, 'I can test potential solutions with users', 'Test potential solutions with users', 'Users can validate ideas directly with target users.', 2),
(11, 'I can understand how users currently interact with the service', 'Understand how users currently interact', 'Users can map existing user behaviours.', 2);

-- C. Designing Content (outcome_id = 3)
INSERT INTO assessment_item (id, title, capability, description, outcome_id) VALUES
(12, 'I can test content with users and peers', 'Test your content', 'Users can validate content clarity and effectiveness.', 3),
(13, 'I can plan accessible and bilingual content', 'Plan accessible and bilingual content', 'Users can ensure compliance with language and accessibility standards.', 3),
(14, 'I can publish content appropriately', 'Publish your content', 'Users can deploy content using the correct governance and channels.', 3),
(15, 'I can understand how users interact with content', 'Understand how users interact with content', 'Users can analyse content usage data.', 3),
(16, 'I can improve our content regularly', 'Improve your content regularly', 'Users can refine content based on analytics and user needs.', 3),
(17, 'I can share improvements to the content', 'Share improvements', 'Users can communicate content updates across the team.', 3);

-- D. Managing a service (outcome_id = 4)
INSERT INTO assessment_item (id, title, capability, description, outcome_id) VALUES
(18, 'I can communicate progress and decisions with evidence', 'Communicate progress and decisions', 'Users can justify decisions with clear data.', 4),
(19, 'I can create a clear, shared vision', 'Create a clear, shared vision', 'Users can articulate the long-term goal of the service.', 4),
(20, 'I can measure progress toward outcomes', 'Measure progress toward outcomes', 'Users can define and track key performance indicators.', 4),
(21, 'I can prioritise and manage work', 'Prioritise and manage work', 'Users can organize and sequence team tasks efficiently.', 4),
(22, 'I can consider the Well-being of Future Generations Act', 'Consider the Well-being of Future Generations Act', 'Users can integrate wellbeing principles into service design.', 4),
(23, 'I can plan improvements to the service', 'Plan improvements to the service', 'Users can define future service enhancements.', 4),
(24, 'I can identify users and their needs', 'Identify users and their needs', 'Users can conduct basic user research and needs analysis.', 4);

-- E. Managing technology for a service (outcome_id = 5)
INSERT INTO assessment_item (id, title, capability, description, outcome_id) VALUES
(25, 'I can understand security risks and mitigate them', 'Understand security risks and mitigate them', 'Users can assess and minimize technological security risks.', 5),
(26, 'I can ensure technology meets relevant standards', 'Ensure technology meets relevant standards', 'Users can verify technical compliance.', 5),
(27, 'I can identify what technology is needed', 'Identify what technology is needed', 'Users can select appropriate tools and platforms.', 5),
(28, 'I can ensure compliance with legislation', 'Ensure compliance with legislation', 'Users can verify legal and regulatory adherence.', 5),
(29, 'I can decide whether to buy or build a technology solution', 'Decide whether to buy or build a technology solution', 'Users can perform make-or-buy analysis.', 5);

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