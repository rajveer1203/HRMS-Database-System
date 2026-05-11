package hr.dao;

/**
 * EmployeeDto
 *
 * Data Transfer Object for the Employee table in the HRMS schema.
 * Maps to: Employee(EmployeeID, FirstName, LastName, Email, Phone,
 *           HireDate, EmploymentStatus, ManagerID, DepartmentID,
 *           JobRoleID, LocationID)
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Updated attributes to match HRMS EERD exactly
 */
public class EmployeeDto extends BaseDto {

    int    employeeId;
    String firstName;
    String lastName;
    String email;
    String phone;
    String hireDate;
    String employmentStatus;
    int    managerId;
    int    departmentId;
    int    jobRoleId;
    int    locationId;

    public EmployeeDto() {
        super();
    }

    public void setEmployeeId(int id)         { employeeId = id; }
    public int  getEmployeeId()               { return employeeId; }

    public void setFirstName(String s)        { firstName = s; }
    public String getFirstName()              { return firstName; }

    public void setLastName(String s)         { lastName = s; }
    public String getLastName()               { return lastName; }

    public void setEmail(String s)            { email = s; }
    public String getEmail()                  { return email; }

    public void setPhone(String s)            { phone = s; }
    public String getPhone()                  { return phone; }

    public void setHireDate(String s)         { hireDate = s; }
    public String getHireDate()               { return hireDate; }

    public void setEmploymentStatus(String s) { employmentStatus = s; }
    public String getEmploymentStatus()       { return employmentStatus; }

    public void setManagerId(int id)          { managerId = id; }
    public int  getManagerId()                { return managerId; }

    public void setDepartmentId(int id)       { departmentId = id; }
    public int  getDepartmentId()             { return departmentId; }

    public void setJobRoleId(int id)          { jobRoleId = id; }
    public int  getJobRoleId()                { return jobRoleId; }

    public void setLocationId(int id)         { locationId = id; }
    public int  getLocationId()               { return locationId; }
}
