-- Quiz 1: General Knowledge
INSERT INTO quiz (title, description)
SELECT 'General Knowledge', 'A mix of random facts.'
WHERE NOT EXISTS (SELECT 1 FROM quiz WHERE title = 'General Knowledge');


-- Q1: Capital of France
INSERT INTO abstract_question (question_type, text, points, quiz_id, correct_answer)
SELECT 'MULTIPLE_CHOICE', 'What is the capital of France?', 10, q.id, 'Paris'
FROM quiz q WHERE q.title = 'General Knowledge'
AND NOT EXISTS (SELECT 1 FROM abstract_question WHERE text = 'What is the capital of France?');

-- Options for Q1
INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'London'
FROM abstract_question q WHERE q.text = 'What is the capital of France?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'London' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Berlin'
FROM abstract_question q WHERE q.text = 'What is the capital of France?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Berlin' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Paris'
FROM abstract_question q WHERE q.text = 'What is the capital of France?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Paris' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Madrid'
FROM abstract_question q WHERE q.text = 'What is the capital of France?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Madrid' AND multiple_choice_question_id = q.id);

-- Q2: Sky is blue
INSERT INTO abstract_question (question_type, text, points, quiz_id, correct_answer)
SELECT 'TRUE_FALSE', 'The sky is blue because of Rayleigh scattering.', 10, q.id, TRUE
FROM quiz q WHERE q.title = 'General Knowledge'
AND NOT EXISTS (SELECT 1 FROM abstract_question WHERE text = 'The sky is blue because of Rayleigh scattering.');

-- Q3: Red Planet
INSERT INTO abstract_question (question_type, text, points, quiz_id, correct_answer)
SELECT 'MULTIPLE_CHOICE', 'Which planet is known as the Red Planet?', 10, q.id, 'Mars'
FROM quiz q WHERE q.title = 'General Knowledge'
AND NOT EXISTS (SELECT 1 FROM abstract_question WHERE text = 'Which planet is known as the Red Planet?');

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Venus' FROM abstract_question q WHERE q.text = 'Which planet is known as the Red Planet?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Venus' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Mars' FROM abstract_question q WHERE q.text = 'Which planet is known as the Red Planet?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Mars' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Jupiter' FROM abstract_question q WHERE q.text = 'Which planet is known as the Red Planet?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Jupiter' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'Saturn' FROM abstract_question q WHERE q.text = 'Which planet is known as the Red Planet?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'Saturn' AND multiple_choice_question_id = q.id);


-- Quiz 2: Java Programming
INSERT INTO quiz (title, description)
SELECT 'Java Programming', 'Test your Java skills.'
WHERE NOT EXISTS (SELECT 1 FROM quiz WHERE title = 'Java Programming');

-- Q1: Java compiled
INSERT INTO abstract_question (question_type, text, points, quiz_id, correct_answer)
SELECT 'TRUE_FALSE', 'Java is a compiled language.', 10, q.id, TRUE
FROM quiz q WHERE q.title = 'Java Programming'
AND NOT EXISTS (SELECT 1 FROM abstract_question WHERE text = 'Java is a compiled language.');

-- Q2: Class keyword
INSERT INTO abstract_question (question_type, text, points, quiz_id, correct_answer)
SELECT 'MULTIPLE_CHOICE', 'Which keyword is used to define a class in Java?', 10, q.id, 'class'
FROM quiz q WHERE q.title = 'Java Programming'
AND NOT EXISTS (SELECT 1 FROM abstract_question WHERE text = 'Which keyword is used to define a class in Java?');

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'struct' FROM abstract_question q WHERE q.text = 'Which keyword is used to define a class in Java?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'struct' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'class' FROM abstract_question q WHERE q.text = 'Which keyword is used to define a class in Java?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'class' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'object' FROM abstract_question q WHERE q.text = 'Which keyword is used to define a class in Java?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'object' AND multiple_choice_question_id = q.id);

INSERT INTO multiple_choice_question_options (multiple_choice_question_id, options)
SELECT q.id, 'type' FROM abstract_question q WHERE q.text = 'Which keyword is used to define a class in Java?'
AND NOT EXISTS (SELECT 1 FROM multiple_choice_question_options WHERE options = 'type' AND multiple_choice_question_id = q.id);
