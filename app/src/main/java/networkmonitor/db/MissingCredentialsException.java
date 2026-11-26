package networkmonitor.db;

import java.io.Serial;

/**
 * Thrown when {@link DatabaseConfig} cannot resolve a database user or password
 * from either the environment or the local properties file.
 * The message only ever names the missing setting; it never contains a credential value.
 */
public final class MissingCredentialsException extends RuntimeException {
    @Serial
    private static final long serialVersionUID = 1L;


    public MissingCredentialsException(String message) {
        super(message);
    }
}