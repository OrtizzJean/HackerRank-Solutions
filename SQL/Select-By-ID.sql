/*
 * Desafio: Select By ID.
 * Plataforma: HackerRank
 * Trilha: SQL - Basic Select (Easy)
 * SGBD: MySQL
 * https://www.hackerrank.com/challenges/select-by-id/problem?isFullScreen=true
 * Descrição:
 * Query all columns for a city in CITY with the ID 1661.
 * The CITY table is described as follows:

 * | Field       | Type         |
 * |-------------|--------------|
 * | ID          | NUMBER       |
 * | NAME        | VARCHAR2(17) |
 * | COUNTRYCODE | VARCHAR2(3)  |
 * | DISTRICT    | VARCHAR2(20) |
 * | POPULATION  | NUMBER       |
 */

SELECT *
FROM CITY
WHERE ID = '1661';
