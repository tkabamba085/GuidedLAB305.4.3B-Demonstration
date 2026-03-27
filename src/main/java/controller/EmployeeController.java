package controller;

import jakarta.persistence.TypedQuery;
import model.Employee;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.List;

public class EmployeeController {

    public static void main(String[] args) {
        findEmployeeByName();
        findEmployeeById();
        showOfficeCodesAsDepartment();
    }

    /**
     * Uses the "findEmployeeByName" named query to find an employee by their name.
     * Demonstrates passing a named parameter (:name) to a NamedQuery.
     */
    public static void findEmployeeByName() {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // ------------ Hibernate Named Query -------------
        TypedQuery<Employee> query = session.createNamedQuery("findEmployeeByName", Employee.class);
        query.setParameter("name", "Tom Thele");
        List<Employee> employees = query.getResultList();

        System.out.println("\n===== findEmployeeByName() =====");
        System.out.printf("%-10s%-22s%-14s%-14s%-16s%-10s%-10s%s%n",
                "ID", "Name", "Salary", "Job", "AddressLine", "Zipcode", "City", "StartDate");

        for (Employee e : employees) {
            System.out.printf("%-10d%-22s%-14d%-14s%-16s%-10s%-10s%s%n",
                    e.getId(), e.getName(), e.getSalary(), e.getJob(),
                    e.getAddressLine(), e.getZipcode(), e.getCity(), e.getStartDate());
        }

        session.close();
        factory.close();
    }

    /**
     * Uses the "getEmployeeById" named query to retrieve name, salary, and job
     * for a specific employee by ID. Returns an Object[] projection (partial fields).
     */
    public static void findEmployeeById() {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // ------------ Hibernate Named Query -------------
        TypedQuery<Object[]> query = session.createNamedQuery("getEmployeeById", Object[].class);
        query.setParameter("id", 3);
        List<Object[]> employee = query.getResultList();

        System.out.println("\n===== findEmployeeById() =====");
        System.out.printf("%-22s%-14s%s%n", "Name", "Salary", "Job");

        for (Object[] e : employee) {
            System.out.printf("%-22s%-14s%s%n", e[0], e[1], e[2]);
        }

        session.close();
        factory.close();
    }

    /**
     * Uses the "employeeDeptAlias" named query to display each employee's office code
     * mapped to a department name using a CASE expression in HQL.
     */
    public static void showOfficeCodesAsDepartment() {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();

        // ------------ Hibernate Named Query -------------
        TypedQuery<Object[]> query = session.createNamedQuery("employeeDeptAlias", Object[].class);
        List<Object[]> employees = query.getResultList();

        System.out.println("\n===== showOfficeCodesAsDepartment() =====");
        System.out.printf("%-15s%-17s%s%n", "OfficeCode", "Dep Name", "Employee Name");

        for (Object[] e : employees) {
            // e[0] = Employee entity, e[1] = officeCode, e[2] = name, e[3] = department alias
            System.out.printf(" %-15s%-17s%s%n", e[1], e[3], e[2]);
        }

        session.close();
        factory.close();
    }
}

