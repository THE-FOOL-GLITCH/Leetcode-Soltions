-- Write your PostgreSQL query statement below
select m.name 
from Employee m
join employee e
    on m.id = e.managerId
group by m.id,m.name
having count(e.id)>=5