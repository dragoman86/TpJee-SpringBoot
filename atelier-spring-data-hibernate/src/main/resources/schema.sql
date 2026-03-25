drop table if exists Courses;
CREATE TABLE Courses
(
    id BIGINT NOT NULL PRIMARY KEY ,
    name VARCHAR(50) NOT NULL ,
    author VARCHAR(50) NOT NULL
);