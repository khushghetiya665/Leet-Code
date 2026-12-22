# Write your MySQL query statement below
select p.product_name as product_name, sum(o.unit) as unit
from Products p join Orders o
on p.product_id = o.product_id
where o.order_date >= '2020-02-01' and '2020-03-01' > o.order_date
group by p.product_id
having sum(o.unit) >= 100