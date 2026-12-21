CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(50) NOT NULL,
    role VARCHAR(20) NOT NULL
);

CREATE TABLE IF NOT EXISTS students (
    student_id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    email VARCHAR(100),
    phone VARCHAR(20),
    department VARCHAR(50),
    cgpa DOUBLE PRECISION,
    graduation_year INT,
    user_id INT REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS resumes (
    resume_id SERIAL PRIMARY KEY,
    student_id INT REFERENCES students(student_id),
    file_name VARCHAR(255),
    file_path TEXT,
    uploaded_date TIMESTAMP
);

CREATE TABLE IF NOT EXISTS aptitude_scores (
    score_id SERIAL PRIMARY KEY,
    student_id INT REFERENCES students(student_id),
    test_name VARCHAR(100),
    test_date DATE,
    total_questions INT,
    correct_answers INT,
    score INT,
    percentage DOUBLE PRECISION
);

CREATE TABLE IF NOT EXISTS mock_interviews (
    interview_id SERIAL PRIMARY KEY,
    student_id INT REFERENCES students(student_id),
    company_name VARCHAR(100),
    interview_date DATE,
    interviewer VARCHAR(100),
    technical_score DOUBLE PRECISION,
    communication_score DOUBLE PRECISION,
    overall_score DOUBLE PRECISION,
    feedback TEXT
);

CREATE TABLE IF NOT EXISTS companies (
    company_id SERIAL PRIMARY KEY,
    company_name VARCHAR(100) UNIQUE,
    minimum_cgpa DOUBLE PRECISION,
    minimum_aptitude_percentage DOUBLE PRECISION,
    required_department VARCHAR(50)
);
