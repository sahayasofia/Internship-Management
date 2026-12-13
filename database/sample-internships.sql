-- Sample internships for the InternSphere cloud database.
-- Adds only internship postings: no user accounts, nothing is dropped or deleted.
-- Safe to run more than once: an internship with the same title and company is skipped.
-- Run it against the database in your DB_URL (Aiven: defaultdb) AFTER the backend
-- has started once, so the tables exist.
-- Deadlines are set 30-100 days after the day you import the file.

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'Frontend Developer Intern', 'TechCorp Solutions', 'Work on building modern React-based web applications. You will collaborate with senior engineers to deliver features for our SaaS product.', 'Bangalore', 0, 20000.00, 3, 'React, JavaScript, CSS, HTML', 3, DATE_ADD(CURDATE(), INTERVAL 30 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'Frontend Developer Intern' AND `company_name` = 'TechCorp Solutions');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'Backend Java Intern', 'Infosys', 'Build and maintain RESTful APIs using Spring Boot. Gain hands-on experience with enterprise-grade Java development.', 'Hyderabad', 0, 18000.00, 6, 'Java, Spring Boot, MySQL, REST APIs', 5, DATE_ADD(CURDATE(), INTERVAL 40 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'Backend Java Intern' AND `company_name` = 'Infosys');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'Full Stack Intern', 'NeoAI Tech', 'End-to-end development using React and Node.js. Work directly with the product team on a live AI-powered application.', 'Remote', 1, 20000.00, 3, 'React, Node.js, JavaScript, MongoDB', 2, DATE_ADD(CURDATE(), INTERVAL 50 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'Full Stack Intern' AND `company_name` = 'NeoAI Tech');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'Data Science Intern', 'Analytics Hub', 'Work on real-world machine learning projects involving data cleaning, model building, and visualization.', 'Mumbai', 0, 12000.00, 4, 'Python, Pandas, Scikit-learn, SQL', 2, DATE_ADD(CURDATE(), INTERVAL 60 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'Data Science Intern' AND `company_name` = 'Analytics Hub');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'UI/UX Design Intern', 'DesignLab India', 'Create wireframes, prototypes, and final UI designs for mobile and web apps. Work closely with developers.', 'Pune', 0, 10000.00, 2, 'Figma, Adobe XD, Wireframing, Prototyping', 1, DATE_ADD(CURDATE(), INTERVAL 70 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'UI/UX Design Intern' AND `company_name` = 'DesignLab India');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'SDE intern', 'Google', 'abc', 'Mumbai', 1, 15000.00, 3, 'java sql ', 2, DATE_ADD(CURDATE(), INTERVAL 80 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'SDE intern' AND `company_name` = 'Google');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'Java Developer Intern', 'TechCorp', 'Backend Internship', 'Mumbai', 1, 15000.00, 6, 'Java, Spring Boot', 2, DATE_ADD(CURDATE(), INTERVAL 90 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'Java Developer Intern' AND `company_name` = 'TechCorp');

INSERT INTO `internships` (`title`, `company_name`, `description`, `location`, `is_remote`, `stipend`, `duration_months`, `skills_required`, `openings`, `deadline`, `status`, `created_at`, `updated_at`)
SELECT 'data analyst intern', 'Google', 'xyz', 'Mumbai', 1, 15000.00, 3, 'React, JavaScript, CSS, HTML', 3, DATE_ADD(CURDATE(), INTERVAL 100 DAY), 'OPEN', NOW(), NOW()
FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM `internships` WHERE `title` = 'data analyst intern' AND `company_name` = 'Google');
