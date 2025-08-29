package com.bajajfin.webhook.service;

import org.springframework.stereotype.Service;

/**
 * Service class for providing the SQL solution for Question 2.
 */
@Service
public class SqlQuestionService {
    
    /**
     * Get the SQL solution for Question 2.
     * This is the predetermined solution that calculates the number of employees 
     * who are younger than each employee, grouped by their respective departments.
     */
    public String getSQLSolution() {
        return """
            SELECT 
                e1.EMP_ID,
                e1.FIRST_NAME,
                e1.LAST_NAME,
                d.DEPARTMENT_NAME,
                COUNT(e2.EMP_ID) AS YOUNGER_EMPLOYEES_COUNT
            FROM EMPLOYEE e1
            JOIN DEPARTMENT d ON e1.DEPARTMENT = d.DEPARTMENT_ID
            LEFT JOIN EMPLOYEE e2 ON e1.DEPARTMENT = e2.DEPARTMENT 
                AND e2.DOB > e1.DOB
            GROUP BY e1.EMP_ID, e1.FIRST_NAME, e1.LAST_NAME, d.DEPARTMENT_NAME
            ORDER BY e1.EMP_ID DESC;
            """;
    }
    
    /**
     * Get the question description for Question 2.
     */
    public String getQuestionDescription() {
        return "Calculate the number of employees who are younger than each employee, " +
               "grouped by their respective departments. " +
               "Return employee_id, first_name, last_name, department_name, and count of younger employees.";
    }
    
    /**
     * Get the solution explanation for Question 2.
     */
    public String getSolutionExplanation() {
        return "This query uses a self-join approach to compare each employee with others in the same department. " +
               "It joins EMPLOYEE with DEPARTMENT to get department names, then performs a LEFT JOIN with EMPLOYEE " +
               "again to find younger employees (e2.DOB > e1.DOB) within the same department. " +
               "The COUNT function counts these younger employees, and GROUP BY ensures the count is per employee. " +
               "Results are ordered by employee ID in descending order.";
    }
} 