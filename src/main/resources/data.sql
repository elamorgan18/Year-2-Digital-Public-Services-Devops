USE digital_skills_wales;


INSERT INTO outcome (title, description) VALUES ("Building a Team", "Bringing the right people together to collaborate effectively as a team");
INSERT INTO outcome (title, description) VALUES ("Designing a user journey", "Analysing user interactions and shaping each step for a smoother experience");
INSERT INTO outcome (title, description) VALUES ("Designing Content", "Creating clear and accessible content that helps users complete their tasks");
INSERT INTO outcome (title, description) VALUES ("Managing a service", "Ensuring a service runs smoothly and keeps improving to deliver real value");
INSERT INTO outcome (title, description) VALUES ("Managing technology for a service", "Overseeing the technology that keeps a service running effectively");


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


-- ALL 37 transferable skills

INSERT INTO transferable_skills (id, title, description) VALUES (1, "Stakeholder engagement", "Ability to build trust and maintain productive relationships with diverse stakeholders across projects.");
INSERT INTO transferable_skills (id, title, description) VALUES (2, "Interpersonal skills", "Skilled at fostering collaboration and rapport in team environments through empathy and clear communication.");
INSERT INTO transferable_skills (id, title, description) VALUES (3, "Decision-making", "Confident in analyzing complex information and making timely, strategic decisions under pressure.");
INSERT INTO transferable_skills (id, title, description) VALUES (4, "Adaptability", "Thrive in dynamic environments, quickly adjusting to new challenges and shifting priorities.");
INSERT INTO transferable_skills (id, title, description) VALUES (5, "Communication", "Articulate communicator with experience presenting ideas clearly to technical and non-technical audiences.");
INSERT INTO transferable_skills (id, title, description) VALUES (6, "Strategic thinking", "Adept at identifying long-term opportunities and aligning actions with organizational goals.");
INSERT INTO transferable_skills (id, title, description) VALUES (7, "Conflict management", "Skilled in resolving disputes constructively, promoting understanding and cooperation.");
INSERT INTO transferable_skills (id, title, description) VALUES (8, "Facilitation", "Experienced in guiding group discussions to productive outcomes, ensuring all voices are heard.");
INSERT INTO transferable_skills (id, title, description) VALUES (9, "Active listening", "Attentive listener who ensures understanding before responding, fostering trust and clarity.");
INSERT INTO transferable_skills (id, title, description) VALUES (10, "Problem-solving", "Resourceful in diagnosing issues and implementing effective, sustainable solutions.");
INSERT INTO transferable_skills (id, title, description) VALUES (11, "Positive attitude", "Bring enthusiasm and optimism to every task, boosting team energy and resilience.");
INSERT INTO transferable_skills (id, title, description) VALUES (12, "Emotional intelligence", "Navigate complex social dynamics with self-awareness and sensitivity to others.");
INSERT INTO transferable_skills (id, title, description) VALUES (13, "Organisation", "Effective management of time, resources, and tasks to ensure efficiency and timely project completion.");
INSERT INTO transferable_skills (id, title, description) VALUES (14, "Collaboration", "Proven ability to work harmoniously and productively with others toward a shared objective.");
INSERT INTO transferable_skills (id, title, description) VALUES (15, "Accountability", "Taking ownership of actions, decisions, and results, and being reliable to stakeholders.");
INSERT INTO transferable_skills (id, title, description) VALUES (16, "Data analysis", "Skill in inspecting, cleaning, transforming, and modeling data to discover useful information and support decision-making.");
INSERT INTO transferable_skills (id, title, description) VALUES (17, "Empathy", "Ability to understand and share the feelings of another, which aids in communication and teamwork.");
INSERT INTO transferable_skills (id, title, description) VALUES (18, "Critical thinking", "The objective analysis and evaluation of an issue in order to form a judgment.");
INSERT INTO transferable_skills (id, title, description) VALUES (19, "User engagement", "Designing interactions and experiences that capture attention and motivate users to interact with a product or service.");
INSERT INTO transferable_skills (id, title, description) VALUES (20, "Curiosity", "A strong desire to learn or know something, driving exploration and continuous improvement.");
INSERT INTO transferable_skills (id, title, description) VALUES (21, "Open-mindedness", "Willingness to consider new ideas, perspectives, or different ways of doing things, even when they conflict with prior beliefs.");
INSERT INTO transferable_skills (id, title, description) VALUES (22, "Prioritisation", "Skillful in assessing tasks, defining importance, and ordering activities to maximize efficiency and achieve key goals.");
INSERT INTO transferable_skills (id, title, description) VALUES (23, "Creativity", "The use of imagination or original ideas to generate new solutions, methods, or artistic works.");
INSERT INTO transferable_skills (id, title, description) VALUES (24, "Presenting", "Skilled in developing and delivering engaging presentations to various audiences, simplifying complex information and driving message retention.");
INSERT INTO transferable_skills (id, title, description) VALUES (25, "Transparency", "Committed to open and honest communication, ensuring stakeholders are fully informed about progress, challenges, and decisions.");
INSERT INTO transferable_skills (id, title, description) VALUES (26, "Influencing", "Ability to ethically and effectively persuade others to adopt a course of action, idea, or perspective, without relying on formal authority.");
INSERT INTO transferable_skills (id, title, description) VALUES (27, 'Storytelling', 'The skill of crafting narratives to communicate information, ideas, or results in a compelling and memorable way.');
INSERT INTO transferable_skills (id, title, description) VALUES (28, 'Analytical thinking', 'The ability to collect, process, and analyze information to solve problems and make decisions.');
INSERT INTO transferable_skills (id, title, description) VALUES (29, 'Attention to detail', 'Focusing on all the small particulars in a process or project, ensuring accuracy and quality.');
INSERT INTO transferable_skills (id, title, description) VALUES (30, 'Organisational awareness', 'Understanding the structure, culture, and power dynamics within an organization to navigate and drive change effectively.');
INSERT INTO transferable_skills (id, title, description) VALUES (31, 'Inclusivity', 'Ensuring all individuals, regardless of background or ability, are valued, respected, and have equal opportunities to participate.');
INSERT INTO transferable_skills (id, title, description) VALUES (32, 'Leadership', 'The capacity to guide, inspire, and motivate others toward a common goal.');
INSERT INTO transferable_skills (id, title, description) VALUES (33, 'Time management', 'The process of planning and exercising conscious control of time spent on specific activities to increase effectiveness, efficiency, and productivity.');
INSERT INTO transferable_skills (id, title, description) VALUES (34, 'Negotiation', 'Discussion aimed at reaching an agreement, used to resolve disputes or to produce a fair outcome.');
INSERT INTO transferable_skills (id, title, description) VALUES (35, 'Data Literacy', 'The ability to read, work with, analyze, and argue with data.');
INSERT INTO transferable_skills (id, title, description) VALUES (36, 'Goal-setting', 'The process of identifying something you want to accomplish and establishing measurable goals and targets.');
INSERT INTO transferable_skills (id, title, description) VALUES (37, 'Financial management', 'Planning, organizing, directing, and controlling financial activities to ensure efficient and effective utilization of funds.');



-- FULL INSERTS for connecting the assessment item to the transferable skill related to them (using IDs 1-29)

-- Assessment Item 5: I can identify the capabilities needed in the team (Building a team)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 2); -- Interpersonal skills
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 3); -- Decision-making
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (5, 4); -- Adaptability

-- Assessment Item 1: I can establish clear roles and responsibilities (Building a team)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 6); -- Strategic thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 7); -- Conflict management
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 8); -- Facilitation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (1, 10); -- Problem-solving

-- Assessment Item 3: I can agree ways of working as a team (Building a team)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (3, 8); -- Facilitation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (3, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (3, 10); -- Problem-solving

-- Assessment Item 2: I can create the environment for team collaboration (Building a team)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 8); -- Facilitation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 7); -- Conflict management
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 11); -- Positive attitude
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 2); -- Interpersonal skills
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 12); -- Emotional intelligence
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (2, 5); -- Communication

-- Assessment Item 4: I can adapt ways of working based on feedback (Building a team)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 13); -- Organisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (4, 15); -- Accountability

-- Assessment Item 11: I can understand how users currently interact with the service (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 16); -- Data analysis
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 17); -- Empathy
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 18); -- Critical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 19); -- User engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 20); -- Curiosity
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 21); -- Open-mindedness
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (11, 14); -- Collaboration

-- Assessment Item 9: I can ideate potential solutions (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 22); -- Prioritisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 23); -- Creativity
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 21); -- Open-mindedness
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 26); -- Influencing (Persuasion)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (9, 4); -- Adaptability

-- Assessment Item 10: I can test potential solutions with users (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 21); -- Open-mindedness
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 18); -- Critical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (10, 17); -- Empathy

-- Assessment Item 7: I can implement solutions that have been tested (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 28); -- Analytical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 19); -- User engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (7, 1); -- Stakeholder engagement

-- Assessment Item 6: I can share improvements to the service (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 27); -- Storytelling
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 26); -- Influencing
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 24); -- Presenting
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (6, 25); -- Transparency

-- Assessment Item 8: I can improve a service regularly (Designing a user journey)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 16); -- Data analysis
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (8, 19); -- User engagement

-- Assessment Item 15: I can understand how users interact with content (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 16); -- Data analysis
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 17); -- Empathy
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (15, 30); -- Organisational awareness

-- Assessment Item 13: I can plan accessible and bilingual content (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 31); -- Inclusivity
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 30); -- Organisational awareness
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 22); -- Prioritisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (13, 23); -- Creativity

-- Assessment Item 12: I can test content with users and peers (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 21); -- Open-mindedness
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 28); -- Analytical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (12, 17); -- Empathy

-- Assessment Item 14: I can publish content appropriately (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 13); -- Organisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (14, 15); -- Accountability

-- Assessment Item 17: I can share improvements to the content (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 27); -- Storytelling
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 26); -- Influencing
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 24); -- Presenting
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (17, 25); -- Transparency

-- Assessment Item 16: I can improve our content regularly (Designing Content)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 16); -- Data analysis
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (16, 19); -- User engagement

-- Assessment Item 24: I can identify users and their needs (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (24, 17); -- Empathy
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (24, 9); -- Active listening
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (24, 20); -- Curiosity
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (24, 28); -- Analytical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (24, 5); -- Communication

-- Assessment Item 19: I can create a clear, shared vision (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 6); -- Strategic thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 3); -- Decision-making
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 4); -- Adaptability
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 32); -- Leadership
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (19, 15); -- Accountability

-- Assessment Item 22: I can consider the Well-being of Future Generations Act (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (22, 6); -- Strategic thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (22, 32); -- Leadership
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (22, 14); -- Collaboration
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (22, 15); -- Accountability

-- Assessment Item 20: I can measure progress toward outcomes (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (20, 18); -- Critical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (20, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (20, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (20, 35); -- Data Literacy
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (20, 36); -- Goal-setting

-- Assessment Item 23: I can plan improvements to the service (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 13); -- Organisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 23); -- Creativity
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 6); -- Strategic thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (23, 15); -- Accountability

-- Assessment Item 21: I can prioritise and manage work (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (21, 3); -- Decision-making
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (21, 33); -- Time management
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (21, 22); -- Prioritisation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (21, 34); -- Negotiation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (21, 15); -- Accountability

-- Assessment Item 18: I can communicate progress and decisions with evidence (Managing a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 5); -- Communication
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 27); -- Storytelling
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 35); -- Data Literacy
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 3); -- Decision-making
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (18, 25); -- Transparency

-- Assessment Item 27: I can identify what technology is needed (Managing technology for a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (27, 28); -- Analytical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (27, 10); -- Problem-solving
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (27, 5); -- Communication

-- Assessment Item 29: I can decide whether to buy or build a technology solution (Managing technology for a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (29, 3); -- Decision-making
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (29, 34); -- Negotiation
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (29, 37); -- Financial management

-- Assessment Item 26: I can ensure technology meets relevant standards (Managing technology for a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (26, 29); -- Attention to detail
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (26, 1); -- Stakeholder engagement

-- Assessment Item 25: I can understand security risks and mitigate them (Managing technology for a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (25, 18); -- Critical thinking
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (25, 14); -- Collaboration

-- Assessment Item 28: I can ensure compliance with legislation (Managing technology for a service)
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (28, 1); -- Stakeholder engagement
INSERT INTO assessment_item_transferable_skills (assessment_item_id, transferable_skills_id) VALUES (28, 15); -- Accountability


-- Users, Roles, Teams, and Status Data (Unchanged from original structure)
INSERT INTO roles (id, name) VALUES (1, 'ROLE_USER');
INSERT INTO roles (id, name) VALUES (2, 'ROLE_ADMIN');
INSERT INTO roles (id, name) VALUES (3,'ROLE_MANAGER');

-- robbie password - user
-- admin password - admin
-- team manager 1 password - Password!123
-- team manager 2 password - Password!456
-- team manager 3 password - Password!789

INSERT INTO users (id, username, password, email, full_name, telephone) VALUES
                                                                            (1, 'robbie11', '$2a$12$J1s9zHrJiu9VKV8J7FFXJ.U0ArVGE.9h3R94.a0OGx7a7ast0bcYi', 'robbie@example.com', 'Rob Bryan', '+447911123456'),
                                                                            (2, 'adminuser', '$2a$12$zKMHlbOC7UXOLCdq5ZibC.ANCzcxgpoGbode97Dc2Fi1zakG2fP6O', 'admin@example.com', 'Admin User', '+442912345678'),
                                                                            (3,'teammanager1', '$2a$10$u1.5ZvmDkF35Ymjkxh9Cv.5Jjt5rQHImky2HXGZWyaXdjVNQwfnZK', 'teammanager1@gmail.com', 'Team Manager 1', '+447485493849'),
                                                                            (4,'teammanager2', '$2a$10$5hDeqTEJO3TYIm7QCqik7uK8kPaXHevTUmioQKQSosEWdwqfQQlTy', 'teammanager2@gmail.com', 'Team Manager 2', '+447485493867'),
                                                                            (5,'teammanager3', '$2a$10$o09kK5PhhKj9N8tDGGUYMuqBUdkWiJ9lkyOhEB1JwQFN/eogqBSl.', 'teammanager3@gmail.com', 'Team Manager 3', '+447485493843');

-- additional users inserts
INSERT INTO users (id, username, password, email, full_name, telephone) VALUES
                                                                            (6, 'user1', '$2a$10$K4ncvP0qB8aw6UKqRHwzH.7R9Qqf2pTnV1GK6xQy5VCCX7YbRz5ve', 'user1@example.com', 'User One', '+447512345678'),
                                                                            (7, 'user2', '$2a$10$w9mTaP2Yj8Q6hA3wO3fTsOa7GJ6bD9oWJx6pI6xBfWcKfS9xL1nce', 'user2@example.com', 'User Two', '+447523456789'),
                                                                            (8, 'user3', '$2a$10$eG4rTcX9rUuB2eIYcZy9Y.8bZC30mXpazXyS8.9XkXcZ1yS7Q3Q2y', 'user3@example.com', 'User Three', '+447534567891'),
                                                                            (9, 'user4', '$2a$10$H5rGcP4kJ7tW6XUeQxL2Q.Ok4F31yD7G8uW9jXyTqQ0B5bLkS3Oae', 'user4@example.com', 'User Four', '+447545678912'),
                                                                            (10, 'user5', '$2a$10$N2cDfE7pM5qA8BNeXcP3F.0P1B9jW2fUoJmL8rXfOqV6ZsBvWbYDe', 'user5@example.com', 'User Five', '+447556789123');

-- Rob Bryan is a normal user
INSERT INTO users_roles (user_id, role_id) VALUES (1, 1);

-- Additional users role assignment (role_id = 1 for normal users)
INSERT INTO users_roles (user_id, role_id) VALUES
                                               (6, 1),
                                               (7, 1),
                                               (8, 1),
                                               (9, 1),
                                               (10, 1);

-- Admin User has admin role
INSERT INTO users_roles (user_id, role_id) VALUES (2, 2);

-- Team Manager has manager role
INSERT INTO users_roles (user_id, role_id) VALUES (3, 3);
INSERT INTO users_roles (user_id, role_id) VALUES (4, 3);
INSERT INTO users_roles (user_id, role_id) VALUES (5, 3);

INSERT INTO teams (title, description)
VALUES ('Human Resources', 'Staffing and employee relations'),
       ('Finance', 'Budgeting, payroll, and accounts'),
       ('IT Support', 'Internal technical assistance'),
       ('Service Design', 'Designing user journeys'),
       ('Operations', 'Day-to-day logistics'),
       ('Data Team', 'Analytics and reporting'),
       ('Cyber Security', 'Protecting systems and data'),
       ('Legal', 'Compliance and contracts');

INSERT INTO team_managers (team_id, user_id) VALUES
                                                 (1, 3), -- Manager 1
                                                 (2, 3), -- Manager 1
                                                 (3, 4), -- Manager 2
                                                 (4, 4), -- Manager 2
                                                 (5, 5), -- Manager 3
                                                 (6, 5), -- Manager 3
                                                 (7, 3), -- Manager 1
                                                 (8, 4); -- Manager 2

INSERT INTO team_users (team_id, user_id) VALUES

-- Human Resources
(1, 6),  -- User One
(1, 7),  -- User Two

-- Finance
(2, 8),  -- User Three

-- IT Support
(3, 9),  -- User Four

-- Service Design
(4, 10), -- User Five

-- Operations
(5, 6),  -- User One

-- Data Team
(6, 7),  -- User Two

-- Cyber Security
(7, 8),  -- User Three

-- Legal
(8, 9);  -- User Four


-- 1. CLEANUP: Wipe previous assessment data for "user1" to "user5" (IDs 6-10)
DELETE FROM user_assessment_status WHERE user_id BETWEEN 6 AND 10;

-- =================================================================================
-- USER 1 (ID 6) - Archetype: "The Diplomat"
-- Skills: Stakeholder Engagement (1), Empathy (17), Accountability (15)
-- =================================================================================
INSERT IGNORE INTO user_assessment_status (user_id, assessment_item_id, is_complete, status_level, last_updated) VALUES
-- >> Skill: Stakeholder Engagement (ID 1) - Items: 5, 6, 7, 8, 17
(6, 5, TRUE, 'YES', NOW()),
(6, 6, TRUE, 'YES', NOW()),
(6, 7, TRUE, 'YES', NOW()),
(6, 8, TRUE, 'YES', NOW()),
(6, 17, TRUE, 'YES', NOW()),

-- >> Skill: Empathy (ID 17) - Items: 10, 11, 12, 15, 24
(6, 10, TRUE, 'YES', NOW()),
(6, 11, TRUE, 'YES', NOW()),
(6, 12, TRUE, 'YES', NOW()),
(6, 15, TRUE, 'YES', NOW()),
(6, 24, TRUE, 'YES', NOW()),

-- >> Skill: Accountability (ID 15) - Items: 4, 14, 19, 22, 23
(6, 4, TRUE, 'YES', NOW()),
(6, 14, TRUE, 'YES', NOW()),
(6, 19, TRUE, 'YES', NOW()),
(6, 22, TRUE, 'YES', NOW()),
(6, 23, TRUE, 'YES', NOW());


-- =================================================================================
-- USER 2 (ID 7) - Archetype: "The Technical Analyst"
-- Skills: Attention to Detail (29), Decision-Making (3), Accountability (15)
-- =================================================================================
INSERT IGNORE INTO user_assessment_status (user_id, assessment_item_id, is_complete, status_level, last_updated) VALUES
-- >> Skill: Attention to Detail (ID 29) - Items: 7, 10, 12, 13, 15
(7, 7, TRUE, 'YES', NOW()),
(7, 10, TRUE, 'YES', NOW()),
(7, 12, TRUE, 'YES', NOW()),
(7, 13, TRUE, 'YES', NOW()),
(7, 15, TRUE, 'YES', NOW()),

-- >> Skill: Decision-Making (ID 3) - Items: 5, 18, 19, 21, 29
(7, 5, TRUE, 'YES', NOW()),
(7, 18, TRUE, 'YES', NOW()),
(7, 19, TRUE, 'YES', NOW()),
(7, 21, TRUE, 'YES', NOW()),
(7, 29, TRUE, 'YES', NOW()),

-- >> Skill: Accountability (ID 15) - Items: 14, 21, 22, 23, 28
-- (Note: Item 21 counts for both Accountability and Decision-Making in this data set)
(7, 14, TRUE, 'YES', NOW()),
(7, 22, TRUE, 'YES', NOW()),
(7, 23, TRUE, 'YES', NOW()),
(7, 28, TRUE, 'YES', NOW());
-- Item 21 is already inserted above for Decision-Making


-- =================================================================================
-- USER 3 (ID 8) - Archetype: "The User Researcher"
-- Skills: Empathy (17), Attention to Detail (29), Stakeholder Engagement (1)
-- =================================================================================
INSERT IGNORE INTO user_assessment_status (user_id, assessment_item_id, is_complete, status_level, last_updated) VALUES
-- >> Skill: Empathy (ID 17) - Items: 10, 11, 12, 15, 24
(8, 10, TRUE, 'YES', NOW()),
(8, 11, TRUE, 'YES', NOW()),
(8, 12, TRUE, 'YES', NOW()),
(8, 15, TRUE, 'YES', NOW()),
(8, 24, TRUE, 'YES', NOW()),

-- >> Skill: Attention to Detail (ID 29) - Items: 7, 13, 14, 20, 26
(8, 7, TRUE, 'YES', NOW()),
(8, 13, TRUE, 'YES', NOW()),
(8, 14, TRUE, 'YES', NOW()),
(8, 20, TRUE, 'YES', NOW()),
(8, 26, TRUE, 'YES', NOW()),

-- >> Skill: Stakeholder Engagement (ID 1) - Items: 5, 6, 8, 18, 28
(8, 5, TRUE, 'YES', NOW()),
(8, 6, TRUE, 'YES', NOW()),
(8, 8, TRUE, 'YES', NOW()),
(8, 18, TRUE, 'YES', NOW()),
(8, 28, TRUE, 'YES', NOW());


-- =================================================================================
-- USER 4 (ID 9) - Archetype: "The Project Lead"
-- Skills: Decision-Making (3), Stakeholder Engagement (1), Accountability (15)
-- =================================================================================
INSERT IGNORE INTO user_assessment_status (user_id, assessment_item_id, is_complete, status_level, last_updated) VALUES
-- >> Skill: Decision-Making (ID 3) - Items: 5, 18, 19, 21, 29
(9, 5, TRUE, 'YES', NOW()),
(9, 18, TRUE, 'YES', NOW()),
(9, 19, TRUE, 'YES', NOW()),
(9, 21, TRUE, 'YES', NOW()),
(9, 29, TRUE, 'YES', NOW()),

-- >> Skill: Stakeholder Engagement (ID 1) - Items: 6, 7, 8, 16, 23
-- (Item 5, 18 are already inserted above, so we need others to hit 5 points if distinct,
-- but since we removed DISTINCT in Java, simply answering YES to shared items counts.
-- However, for safety, I will add unique items for this skill too).
(9, 6, TRUE, 'YES', NOW()),
(9, 7, TRUE, 'YES', NOW()),
(9, 8, TRUE, 'YES', NOW()),
(9, 16, TRUE, 'YES', NOW()),
(9, 23, TRUE, 'YES', NOW()),

-- >> Skill: Accountability (ID 15) - Items: 4, 14, 22, 28, 15
(9, 4, TRUE, 'YES', NOW()),
(9, 14, TRUE, 'YES', NOW()),
(9, 15, TRUE, 'YES', NOW()), -- Adding item 15 (Accountability)
(9, 22, TRUE, 'YES', NOW()),
(9, 28, TRUE, 'YES', NOW());


-- =================================================================================
-- USER 5 (ID 10) - Archetype: "The Quality Assurance"
-- Skills: Attention to Detail (29), Empathy (17), Decision-Making (3)
-- =================================================================================
INSERT IGNORE INTO user_assessment_status (user_id, assessment_item_id, is_complete, status_level, last_updated) VALUES
-- >> Skill: Attention to Detail (ID 29) - Items: 7, 10, 14, 15, 20
(10, 7, TRUE, 'YES', NOW()),
(10, 10, TRUE, 'YES', NOW()),
(10, 14, TRUE, 'YES', NOW()),
(10, 15, TRUE, 'YES', NOW()),
(10, 20, TRUE, 'YES', NOW()),

-- >> Skill: Empathy (ID 17) - Items: 11, 12, 24
-- (Items 10 and 15 are already inserted above)
(10, 11, TRUE, 'YES', NOW()),
(10, 12, TRUE, 'YES', NOW()),
(10, 24, TRUE, 'YES', NOW()),

-- >> Skill: Decision-Making (ID 3) - Items: 5, 18, 19, 21, 29
(10, 5, TRUE, 'YES', NOW()),
(10, 18, TRUE, 'YES', NOW()),
(10, 19, TRUE, 'YES', NOW()),
(10, 21, TRUE, 'YES', NOW()),
(10, 29, TRUE, 'YES', NOW());