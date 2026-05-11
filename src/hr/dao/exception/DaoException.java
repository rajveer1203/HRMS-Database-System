package hr.dao.exception;

/**
 * DaoException
 *
 * Exception class for Data Access Object exceptions.
 *
 * Modifications:
 *   04/20/2024 - jhui - Created
 */
public class DaoException extends Exception {

    public DaoException(String message) {
        super(message);
    }

    public DaoException(Exception e) {
        super(e);
    }
}
