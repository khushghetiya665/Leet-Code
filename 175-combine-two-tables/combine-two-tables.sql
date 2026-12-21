# Write your MySQL query statement below
select P.firstName firstName, P.lastName lastName, A.city city, A.state state
from Person P
left join Address A
on P.personId = A.personId