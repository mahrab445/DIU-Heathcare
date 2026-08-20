-- Insert users one by one
INSERT INTO users (email, password, role) VALUES ('aysha.akhter@diuhealthcare.com', '$2a$10$xTq7SSVHCZlmKGI8agnX8.N7n1JF9FL4KyVFXfI3kOXQW3WU7jSgG', 'DOCTOR');
INSERT INTO users (email, password, role) VALUES ('sushanta.ghose@diuhealthcare.com', '$2a$10$xTq7SSVHCZlmKGI8agnX8.N7n1JF9FL4KyVFXfI3kOXQW3WU7jSgG', 'DOCTOR');
INSERT INTO users (email, password, role) VALUES ('fazlay.rabbi@diuhealthcare.com', '$2a$10$xTq7SSVHCZlmKGI8agnX8.N7n1JF9FL4KyVFXfI3kOXQW3WU7jSgG', 'DOCTOR');

-- Then insert doctors
INSERT INTO doctors (user_id, full_name, gender, phone, specialty, fee, profile_image, credentials, email) VALUES
(1, 'Dr. Aysha Akhter', 'Female', '+8801XXXXXXXXX', 'Medical Officer', 1000.00, 'aysha.jpg', 'M.B.B.S (Army Medical college Jashore), CMU', 'aysha.akhter@diuhealthcare.com'),
(2, 'Sushanta Kumar Ghose', 'Male', '+8801XXXXXXXXX', 'Physiotherapist', 800.00, 'shushanto.jpg', 'Physiotherapist', 'physiotherapist@daffodilvarsity.edu.bd'),
(3, 'Dr. Md. Fazlay Rabbi Rakib', 'Male', '+8801XXXXXXXXX', 'Medical Officer', 1000.00, 'rakib.jpg', 'MBBS(DU),CMU,NTOM, AO(SWITZERLAND)', 'fazlay.rabbi@diuhealthcare.com');
