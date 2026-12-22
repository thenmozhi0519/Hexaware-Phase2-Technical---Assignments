USE sales_db;

SELECT p.product_name, SUM(oi.quantity * oi.unit_price) AS revenue
FROM order_items oi
JOIN products p ON p.product_id = oi.product_id
GROUP BY p.product_id, p.product_name
ORDER BY revenue DESC
LIMIT 5;

SELECT DATE_FORMAT(o.order_date, '%Y-%m') AS sales_month,
       COUNT(DISTINCT o.order_id) AS orders,
       SUM(oi.quantity * oi.unit_price) AS total_sales
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY DATE_FORMAT(o.order_date, '%Y-%m')
ORDER BY sales_month;

SELECT c.customer_name, COUNT(o.order_id) AS order_count
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
WHERE o.order_date >= '2026-10-01'
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 3
ORDER BY order_count DESC, c.customer_name;

SELECT c.city,
       COUNT(*) AS orders,
       ROUND(AVG(t.order_total), 2) AS avg_basket_value
FROM (SELECT order_id, SUM(quantity * unit_price) AS order_total
      FROM order_items
      GROUP BY order_id) t
JOIN orders o ON o.order_id = t.order_id
JOIN customers c ON c.customer_id = o.customer_id
GROUP BY c.city
ORDER BY avg_basket_value DESC;

SELECT o.order_id, c.customer_name, o.order_date
FROM orders o
JOIN customers c ON c.customer_id = o.customer_id
LEFT JOIN payments pay ON pay.order_id = o.order_id
WHERE pay.payment_id IS NULL
ORDER BY o.order_id;

SELECT c.customer_id, c.customer_name, c.city
FROM customers c
LEFT JOIN orders o ON o.customer_id = c.customer_id
WHERE o.order_id IS NULL
ORDER BY c.customer_id;

SELECT p.category,
       SUM(oi.quantity * oi.unit_price) AS category_revenue,
       ROUND(SUM(oi.quantity * oi.unit_price) * 100 /
             (SELECT SUM(quantity * unit_price) FROM order_items), 2)
             AS revenue_share_percent
FROM order_items oi
JOIN products p ON p.product_id = oi.product_id
GROUP BY p.category
ORDER BY category_revenue DESC;

SELECT o.order_date, SUM(oi.quantity * oi.unit_price) AS day_sales
FROM orders o
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_date
ORDER BY day_sales DESC
LIMIT 1;

SELECT CONCAT(UPPER(c.customer_name), ' - ', c.city) AS customer,
       DATE_FORMAT(o.order_date, '%d %b %Y') AS ordered_on,
       DATEDIFF('2026-12-31', o.order_date) AS days_since_order,
       SUM(oi.quantity * oi.unit_price) AS order_total,
       ROUND(SUM(oi.quantity * oi.unit_price) * 0.18, 2) AS gst_18_percent
FROM orders o
JOIN customers c ON c.customer_id = o.customer_id
JOIN order_items oi ON oi.order_id = o.order_id
GROUP BY o.order_id, c.customer_name, c.city, o.order_date
ORDER BY o.order_date DESC
LIMIT 8;

SELECT COUNT(*) AS total_orders,
       COUNT(discount) AS discount_orders,
       SUM(discount) AS total_discount,
       ROUND(AVG(discount), 2) AS avg_ignoring_null,
       ROUND(AVG(COALESCE(discount, 0)), 2) AS avg_null_as_zero
FROM orders;

SELECT c.customer_name, COUNT(o.order_id) AS order_count
FROM customers c
JOIN orders o ON o.customer_id = c.customer_id
GROUP BY c.customer_id, c.customer_name
HAVING COUNT(o.order_id) > 3
ORDER BY order_count DESC, c.customer_name;
