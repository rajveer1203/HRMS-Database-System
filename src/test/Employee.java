package test;

import java.util.List;

import hr.dao.EmployeeDao;
import hr.dao.EmployeeDto;
import hr.dao.impl.EmployeeDaoImpl;

/**
 * Employee
 *
 * Test class for EmployeeDao / EmployeeDaoImpl.
 * Exercises all 7 DAO methods: get, getRow, getRows, getAll, save, update, delete.
 *
 * Actor: HR Manager
 * Action: View, add, update, and remove employee records.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Full test suite for HRMS Milestone 4
 */
public class Employee {

    public static void main(String[] args) {
        System.out.println("=== HRMS Milestone 4 - Employee Test ===\n");

        EmployeeDao       dao  = new EmployeeDaoImpl();
        EmployeeDto       dto  = null;
        List<EmployeeDto> list = null;

        try {

            // TEST 1: getAll
            System.out.println("--- TEST 1: getAll() ---");
            list = dao.getAll();
            System.out.println("Total employees: " + list.size());
            for (EmployeeDto e : list) {
                System.out.println(e.toString());
            }

            // TEST 2: get by primary key
            System.out.println("\n--- TEST 2: get(1) ---");
            dto = dao.get(1);
            System.out.println(dto.toJson());

            // TEST 3: getRow by field
            System.out.println("\n--- TEST 3: getRow(\"LastName\", \"Smith\") ---");
            dto = dao.getRow("LastName", "Smith");
            System.out.println(dto.toString());

            // TEST 4: getRows by field
            System.out.println("\n--- TEST 4: getRows(\"DepartmentID\", 1) ---");
            list = dao.getRows("DepartmentID", 1);
            System.out.println("Employees in department 1: " + list.size());
            for (EmployeeDto e : list) {
                System.out.println(e.toString());
            }

            // TEST 5: save
            System.out.println("\n--- TEST 5: save() ---");
            EmployeeDto newEmp = new EmployeeDto();
            newEmp.setFirstName("Jane");
            newEmp.setLastName("Doe");
            newEmp.setEmail("jane.doe@hrms.com");
            newEmp.setPhone("415-555-0199");
            newEmp.setHireDate("2025-05-01");
            newEmp.setEmploymentStatus("Active");
            newEmp.setManagerId(1);
            newEmp.setDepartmentId(1);
            newEmp.setJobRoleId(2);
            newEmp.setLocationId(1);
            dao.save(newEmp);
            System.out.println("Save complete.");

            // TEST 6: update
            System.out.println("\n--- TEST 6: update() ---");
            EmployeeDto toUpdate = dao.get(1);
            String[] params = {
                toUpdate.getFirstName(),
                toUpdate.getLastName(),
                toUpdate.getEmail(),
                toUpdate.getPhone(),
                toUpdate.getHireDate(),
                "On Leave",
                String.valueOf(toUpdate.getManagerId()),
                String.valueOf(toUpdate.getDepartmentId()),
                String.valueOf(toUpdate.getJobRoleId()),
                String.valueOf(toUpdate.getLocationId())
            };
            dao.update(toUpdate, params);
            System.out.println("Update complete. Verifying...");
            System.out.println(dao.get(1).toString());

            // TEST 7: delete
            System.out.println("\n--- TEST 7: delete() ---");
            list = dao.getAll();
            EmployeeDto last = list.get(list.size() - 1);
            System.out.println("Deleting employee id=" + last.getEmployeeId());
            dao.delete(last);
            System.out.println("Delete complete.");

        } catch (Throwable th) {
            System.out.println("ERROR: " + th.getMessage());
            th.printStackTrace();
        }

        System.out.println("\n=== Employee Test Complete ===");
    }
}
