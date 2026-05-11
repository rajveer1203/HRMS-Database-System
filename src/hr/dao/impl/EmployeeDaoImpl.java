package hr.dao.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import hr.dao.BaseDto;
import hr.dao.EmployeeDao;
import hr.dao.EmployeeDto;
import hr.dao.exception.DaoException;
import util.jdbc.JdbcConnection;

/**
 * EmployeeDaoImpl
 *
 * Implements EmployeeDao; extends BaseDaoImpl.
 * Provides full CRUD access to the Employee table in the HRMS schema.
 *
 * Employee columns (from EERD):
 *   EmployeeID, FirstName, LastName, Email, Phone, HireDate,
 *   EmploymentStatus, ManagerID, DepartmentID, JobRoleID, LocationID
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Full implementation for HRMS Milestone 4
 */
public class EmployeeDaoImpl extends BaseDaoImpl implements EmployeeDao {

    String     _tableName  = "Employee";
    String     _primaryKey = "EmployeeID";
    Properties _queries    = null;

    public EmployeeDaoImpl() {
        super();
        _queries = new Properties();
        try {
            _queries.load(this.getClass().getClassLoader()
                    .getResourceAsStream("hr/sql/sql.properties"));
        } catch (IOException io) {
            System.out.println("Exception loading sql.properties: " + io);
        }
    }

    public EmployeeDto get(Integer id) throws DaoException {
        return (EmployeeDto) super.get(id);
    }

    public EmployeeDto getRow(String field, Object value) throws DaoException {
        return (EmployeeDto) super.getRow(field, value);
    }

    @SuppressWarnings("unchecked")
    public List<EmployeeDto> getRows(String field, Object value) throws DaoException {
        return (List<EmployeeDto>) super.getRows(field, value);
    }

    @SuppressWarnings("unchecked")
    public List<EmployeeDto> getAll() throws DaoException {
        return (List<EmployeeDto>) super.getAll();
    }

    public void save(EmployeeDto t) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getInsertQuery());
            stmt.setString(1,  t.getFirstName());
            stmt.setString(2,  t.getLastName());
            stmt.setString(3,  t.getEmail());
            stmt.setString(4,  t.getPhone());
            stmt.setString(5,  t.getHireDate());
            stmt.setString(6,  t.getEmploymentStatus());
            stmt.setInt   (7,  t.getManagerId());
            stmt.setInt   (8,  t.getDepartmentId());
            stmt.setInt   (9,  t.getJobRoleId());
            stmt.setInt   (10, t.getLocationId());
            stmt.executeUpdate();
            System.out.println("Employee saved: " + t.getFirstName() + " " + t.getLastName());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    public void update(EmployeeDto t, String[] params) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getUpdateQuery());
            for (int i = 0; i < params.length; i++) {
                stmt.setString(i + 1, params[i]);
            }
            stmt.setInt(params.length + 1, t.getEmployeeId());
            stmt.executeUpdate();
            System.out.println("Employee updated: id=" + t.getEmployeeId());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    public void delete(EmployeeDto t) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getDeleteQuery());
            stmt.setInt(1, t.getEmployeeId());
            stmt.executeUpdate();
            System.out.println("Employee deleted: id=" + t.getEmployeeId());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    @Override
    void convertRStoDto(ResultSet rs, BaseDto dto) throws DaoException {
        EmployeeDto e = (EmployeeDto) dto;
        try {
            e.setEmployeeId      (rs.getInt   ("EmployeeID"));
            e.setFirstName       (rs.getString("FirstName"));
            e.setLastName        (rs.getString("LastName"));
            e.setEmail           (rs.getString("Email"));
            e.setPhone           (rs.getString("Phone"));
            e.setHireDate        (rs.getString("HireDate"));
            e.setEmploymentStatus(rs.getString("EmploymentStatus"));
            e.setManagerId       (rs.getInt   ("ManagerID"));
            e.setDepartmentId    (rs.getInt   ("DepartmentID"));
            e.setJobRoleId       (rs.getInt   ("JobRoleID"));
            e.setLocationId      (rs.getInt   ("LocationID"));
        } catch (SQLException se) {
            throw new DaoException(se.getMessage());
        }
    }

    @Override String getAllRowsQuery() { return _queries.getProperty("EMP_GET_ALL");   }
    @Override String getInsertQuery()  { return _queries.getProperty("EMP_INSERT");    }
    @Override String getDeleteQuery()  { return _queries.getProperty("EMP_DELETE_ID"); }
    @Override String getUpdateQuery()  { return _queries.getProperty("EMP_UPDATE_ID"); }
    @Override String getPrimaryKey()   { return _primaryKey; }
    @Override BaseDto getDto()         { return new EmployeeDto(); }

    private void closeStatement(PreparedStatement stmt) {
        if (stmt != null) {
            try { stmt.close(); }
            catch (SQLException se) {
                System.out.println("Error closing stmt: " + se.getMessage());
            }
        }
    }
}
