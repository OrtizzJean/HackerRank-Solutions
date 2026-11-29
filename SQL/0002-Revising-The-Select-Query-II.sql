/*
 * Desafio: Revising the Select Query Ii
 * Plataforma: HackerRank
 * Trilha: SQL - Basic Select (Easy)
 * SGBD: MySQL
 * https://www.hackerrank.com/challenges/revising-the-select-query-2/problem?isFullScreen=true
 * Descrição:
 * Query the NAME field for all American cities in the CITY table with populations larger than 120000. The CountryCode for America is USA.

The CITY table is described as follows:
 */

SELECT NAME
FROM CITY
WHERE COUNTRYCODE = 'USA'
AND POPULATION > 120000;
