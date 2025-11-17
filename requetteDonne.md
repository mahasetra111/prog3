
1. Afficher l'id, first_name, last_name des employés qui n'ont pas d'équipe.
  --> SELECT id,first_name last_name FROM Employee WHERE team_id IS NULL;


2. Afficher l'id, first_name, last_name des employés qui n'ont jamais pris de congé de leur vie.
---> SELECT e.id,e.first_name,e.last_name FROM Employee e LEFT JOIN Leave l ON e.id = l.employee_id WHERE l.id IS NULL;


3. Afficher les congés de telle sorte qu'on voie l'id du congé, le début du congé, la fin du congé, le nom & prénom de l'employé qui prend congé et le nom de son équipe.

---->
SELECT
    l.id AS id_conge,
    l.start_date AS debut_conge,
    l.end_date AS fin_conge,
    e.first_name,
    e.last_name,
    t.name AS nom_equipe
FROM
    Leave l
JOIN
    Employee e ON l.employee_id = e.id
LEFT JOIN
    Team t ON e.team_id = t.id
ORDER BY
    l.start_date;


4. Affichez par le nombre d'employés par contract_type, vous devez afficher le type de contrat, et le nombre d'employés associés.

---> 
SELECT
    contract_type,
    COUNT(id) AS nombre_employes
FROM
    Employee
GROUP BY
    contract_type
ORDER BY
    nombre_employes DESC;

5. Afficher le nombre d'employés en congé aujourd'hui. La période de congé s'étend de start_date inclus jusqu'à end_date inclus.   

----> 

SELECT
    COUNT(DISTINCT employee_id) AS nb_employes_en_conge
FROM
    Leave
WHERE
    CURRENT_DATE BETWEEN start_date AND end_date;


 6. Afficher l'id, le nom, le prénom de tous les employés + le nom de leur équipe qui sont en congé aujourd'hui.

 --->

    SELECT
    e.id,
    e.first_name,
    e.last_name,
    t.name AS nom_equipe
FROM
    Employee e
JOIN
    Leave l ON e.id = l.employee_id -- Jointure avec la table des congés
LEFT JOIN
    Team t ON e.team_id = t.id -- Jointure avec la table des équipes (peut être NULL)
WHERE
    CURRENT_DATE BETWEEN l.start_date AND l.end_date
ORDER BY
    e.last_name, e.first_name;