package hr.dao;

import java.util.List;
import hr.dao.exception.DaoException;

/**
 * DepartmentDao
 *
 * Interface for the Department Data Access Object.
 *
 * Modifications:
 *   04/20/2024 - jhui        - Created
 *   05/2026    - rskhurana   - Adapted for HRMS schema
 */
public interface DepartmentDao {

    DepartmentDto get(Integer id) throws DaoException;

    DepartmentDto getRow(String field, Object value) throws DaoException;

    List<DepartmentDto> getRows(String field, Object value) throws DaoException;

    List<DepartmentDto> getAll() throws DaoException;

    void save(DepartmentDto t) throws DaoException;

    void update(DepartmentDto t, String[] params) throws DaoException;

    void delete(DepartmentDto t) throws DaoException;
}
