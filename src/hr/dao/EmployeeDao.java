package hr.dao;

import java.util.List;
import hr.dao.exception.DaoException;

/**
 * EmployeeDao
 *
 * Interface for the Employee Data Access Object.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Adapted for HRMS schema
 */
public interface EmployeeDao {

    EmployeeDto get(Integer id) throws DaoException;

    EmployeeDto getRow(String field, Object value) throws DaoException;

    List<EmployeeDto> getRows(String field, Object value) throws DaoException;

    List<EmployeeDto> getAll() throws DaoException;

    void save(EmployeeDto t) throws DaoException;

    void update(EmployeeDto t, String[] params) throws DaoException;

    void delete(EmployeeDto t) throws DaoException;
}
