-- Student Profile Management System
-- Student Name: Muhammad Hafiz bin Mohlarom
-- Student ID: 2025152201
-- Database: StudentProfilesDB
-- Database Engine: Apache Derby
-- Schema: APP

CREATE TABLE APP.PROFILE (
    studentID VARCHAR(50) PRIMARY KEY,
    name VARCHAR(100),
    programme VARCHAR(100),
    email VARCHAR(150),
    hobbies VARCHAR(500),
    introduction VARCHAR(2000)
);

