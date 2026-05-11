package hr.dao.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

import hr.dao.BaseDto;
import hr.dao.exception.DaoException;
import util.jdbc.JdbcConnection;

/**
 * BaseDaoImpl
 *
 * Base class for Data Access Object implementations.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Adapted for HRMS schema
 */
public abstract class BaseDaoImpl {

    public BaseDaoImpl() {
    }

    abstract void convertRStoDto(ResultSet results, BaseDto dto) throws DaoException;
    abstract String getAllRowsQuery();
    abstract String getInsertQuery();
    abstract String getDeleteQuery();
    abstract String getUpdateQuery();
    abstract String getPrimaryKey();
    abstract BaseDto getDto();

    public BaseDto get(Integer id) throws DaoException {
        List<BaseDto> all = null;
        all = getMultipleRows(getPrimaryKey(), id);
        return (BaseDto) all.get(0);
    }

    public BaseDto getRow(String field, Object value) throws DaoException {
        List<BaseDto> all = null;
        all = getMultipleRows(field, value);
        return (BaseDto) all.get(0);
    }

    public List getRows(String field, Object value) throws DaoException {
        List all = null;
        all = getMultipleRows(field, value);
        return all;
    }

    public List getAll() throws DaoException {
        List all = null;
        all = getMultipleRows(null, null);
        return all;
    }

    List<BaseDto> getMultipleRows(String field, Object value) throws DaoException {
        List<BaseDto> all = new ArrayList<BaseDto>();
        BaseDto dto = null;
        PreparedStatement stmt = null;
        ResultSet result = null;

        try {
            Connection conn = JdbcConnection.getConnection();
            String allRowsQuery = Objects.requireNonNull(getAllRowsQuery(),
                "Query not found for getAllRowsQuery() for class, " + this.getClass().getName());
            if (field != null) {
                allRowsQuery = allRowsQuery + " WHERE " + field + " = ?";
            }
            stmt = conn.prepareStatement(allRowsQuery);
            if (field != null) {
                stmt.setObject(1, value);
            }
            result = stmt.executeQuery();
            while (result.next()) {
                dto = getDto();
                all.add(dto);
                convertRStoDto(result, dto);
            }
        } catch (SQLException se) {
            throw new DaoException(se);
        } finally {
            if (result != null) {
                try { result.close(); }
                catch (SQLException se) {
                    System.out.println("Error closing ResultSet: " + se.getMessage());
                }
            }
            if (stmt != null) {
                try { stmt.close(); }
                catch (SQLException se) {
                    System.out.println("Error closing Statement: " + se.getMessage());
                }
            }
        }
        return all;
    }
}
