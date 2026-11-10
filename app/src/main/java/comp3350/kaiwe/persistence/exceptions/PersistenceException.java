package comp3350.kaiwe.persistence.exceptions;
/**
 * java.sql.SQLException is a checked exception, but our interface doesn't have any
 * checked exceptions, so wrap java.sql.SQLException in an unchecked java.lang.RuntimeException
 * so we can throw them around, but not *have* to catch them if we don't want to.
 *
 * Note to graders: this Class is taken from the A00-G00 Example Project on the course's GitLab page.
 */
public class PersistenceException extends RuntimeException {
    public PersistenceException(final Exception cause) {
        super(cause);
    }
}
