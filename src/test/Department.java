package test;

import java.util.List;

import hr.dao.DepartmentDao;
import hr.dao.DepartmentDto;
import hr.dao.impl.DepartmentDaoImpl;

/**
 * Department
 *
 * Test class for DepartmentDao / DepartmentDaoImpl.
 * Exercises all 7 DAO methods: get, getRow, getRows, getAll, save, update, delete.
 *
 * Actor: HR Manager
 * Action: View, add, update, and remove department records.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Full test suite for HRMS Milestone 4
 */
public class Department {

    public static void main(String[] args) {
        System.out.println("=== HRMS Milestone 4 - Department Test ===\n");

        DepartmentDao       dao  = new DepartmentDaoImpl();
        DepartmentDto       dto  = null;
        List<DepartmentDto> list = null;

        try {

            // TEST 1: getAll
            System.out.println("--- TEST 1: getAll() ---");
            list = dao.getAll();
            System.out.println("Total departments: " + list.size());
            for (DepartmentDto d : list) {
                System.out.println(d.toString());
            }

            // TEST 2: get by primary key
            System.out.println("\n--- TEST 2: get(1) ---");
            dto = dao.get(1);
            System.out.println(dto.toJson());

            // TEST 3: getRow by field
            System.out.println("\n--- TEST 3: getRow(\"DepartmentName\", \"Engineering\") ---");
            dto = dao.getRow("DepartmentName", "Engineering");
            System.out.println(dto.toString());

            // TEST 4: getRows by LocationID
            System.out.println("\n--- TEST 4: getRows(\"LocationID\", 1) ---");
            list = dao.getRows("LocationID", 1);
            System.out.println("Departments at location 1: " + list.size());
            for (DepartmentDto d : list) {
                System.out.println(d.toString());
            }

            // TEST 5: save
            System.out.println("\n--- TEST 5: save() ---");
            DepartmentDto newDept = new DepartmentDto();
            newDept.setDepartmentName("Data Science");
            newDept.setLocationId(2);
            dao.save(newDept);
            System.out.println("Save complete.");

            // TEST 6: update
            System.out.println("\n--- TEST 6: update() ---");
            DepartmentDto toUpdate = dao.get(1);
            String[] params = {
                "Engineering & Operations",
                String.valueOf(toUpdate.getLocationId())
            };
            dao.update(toUpdate, params);
            System.out.println("Update complete. Verifying...");
            System.out.println(dao.get(1).toString());

            // TEST 7: delete
            System.out.println("\n--- TEST 7: delete() ---");
            list = dao.getAll();
            DepartmentDto last = list.get(list.size() - 1);
            System.out.println("Deleting department id=" + last.getDepartmentId());
            dao.delete(last);
            System.out.println("Delete complete.");

        } catch (Throwable th) {
            System.out.println("ERROR: " + th.getMessage());
            th.printStackTrace();
        }

        System.out.println("\n=== Department Test Complete ===");
    }
}
