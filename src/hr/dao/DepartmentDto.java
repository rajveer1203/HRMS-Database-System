package hr.dao;

/**
 * DepartmentDto
 *
 * Data Transfer Object for the Department table in the HRMS schema.
 * Maps to: Department(DepartmentID, DepartmentName, LocationID)
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Updated attributes to match HRMS EERD exactly
 */
public class DepartmentDto extends BaseDto {

    int    departmentId;
    String departmentName;
    int    locationId;

    public DepartmentDto() {
        super();
    }

    public void setDepartmentId(int id)       { departmentId = id; }
    public int  getDepartmentId()             { return departmentId; }

    public void setDepartmentName(String s)   { departmentName = s; }
    public String getDepartmentName()         { return departmentName; }

    public void setLocationId(int id)         { locationId = id; }
    public int  getLocationId()               { return locationId; }
}
