package hr.dao.impl;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Properties;

import hr.dao.BaseDto;
import hr.dao.DepartmentDao;
import hr.dao.DepartmentDto;
import hr.dao.exception.DaoException;
import util.jdbc.JdbcConnection;

/**
 * DepartmentDaoImpl
 *
 * Implements DepartmentDao; extends BaseDaoImpl.
 * Provides full CRUD access to the Department table in the HRMS schema.
 *
 * Department columns (from EERD):
 *   DepartmentID, DepartmentName, LocationID
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Full implementation for HRMS Milestone 4
 */
public class DepartmentDaoImpl extends BaseDaoImpl implements DepartmentDao {

    String     _tableName  = "Department";
    String     _primaryKey = "DepartmentID";
    Properties _queries    = null;

    public DepartmentDaoImpl() {
        super();
        _queries = new Properties();
        try {
            _queries.load(this.getClass().getClassLoader()
                    .getResourceAsStream("hr/sql/sql.properties"));
        } catch (IOException io) {
            System.out.println("Exception loading sql.properties: " + io);
        }
    }

    public DepartmentDto get(Integer id) throws DaoException {
        return (DepartmentDto) super.get(id);
    }

    public DepartmentDto getRow(String field, Object value) throws DaoException {
        return (DepartmentDto) super.getRow(field, value);
    }

    @SuppressWarnings("unchecked")
    public List<DepartmentDto> getRows(String field, Object value) throws DaoException {
        return (List<DepartmentDto>) super.getRows(field, value);
    }

    @SuppressWarnings("unchecked")
    public List<DepartmentDto> getAll() throws DaoException {
        return (List<DepartmentDto>) super.getAll();
    }

    public void save(DepartmentDto t) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getInsertQuery());
            stmt.setString(1, t.getDepartmentName());
            stmt.setInt   (2, t.getLocationId());
            stmt.executeUpdate();
            System.out.println("Department saved: " + t.getDepartmentName());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    public void update(DepartmentDto t, String[] params) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getUpdateQuery());
            for (int i = 0; i < params.length; i++) {
                stmt.setString(i + 1, params[i]);
            }
            stmt.setInt(params.length + 1, t.getDepartmentId());
            stmt.executeUpdate();
            System.out.println("Department updated: id=" + t.getDepartmentId());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    public void delete(DepartmentDto t) throws DaoException {
        PreparedStatement stmt = null;
        try {
            Connection conn = JdbcConnection.getConnection();
            stmt = conn.prepareStatement(getDeleteQuery());
            stmt.setInt(1, t.getDepartmentId());
            stmt.executeUpdate();
            System.out.println("Department deleted: id=" + t.getDepartmentId());
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally { closeStatement(stmt); }
    }

    @Override
    void convertRStoDto(ResultSet rs, BaseDto dto) throws DaoException {
        DepartmentDto d = (DepartmentDto) dto;
        try {
            d.setDepartmentId  (rs.getInt   ("DepartmentID"));
            d.setDepartmentName(rs.getString("DepartmentName"));
            d.setLocationId    (rs.getInt   ("LocationID"));
        } catch (SQLException se) {
            throw new DaoException(se.getMessage());
        }
    }

    @Override String getAllRowsQuery() { return _queries.getProperty("DEPT_GET_ALL");   }
    @Override String getInsertQuery()  { return _queries.getProperty("DEPT_INSERT");    }
    @Override String getDeleteQuery()  { return _queries.getProperty("DEPT_DELETE_ID"); }
    @Override String getUpdateQuery()  { return _queries.getProperty("DEPT_UPDATE_ID"); }
    @Override String getPrimaryKey()   { return _primaryKey; }
    @Override BaseDto getDto()         { return new DepartmentDto(); }

    private void closeStatement(PreparedStatement stmt) {
        if (stmt != null) {
            try { stmt.close(); }
            catch (SQLException se) {
                System.out.println("Error closing stmt: " + se.getMessage());
            }
        }
    }
}
