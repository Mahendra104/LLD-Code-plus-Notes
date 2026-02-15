package domain.state;

public class InvalidStateTransition extends RuntimeException {
    public InvalidStateTransition(String message) {
        super(message);
    }

    public InvalidStateTransition(String currentState, String attemptedTransition) {
        super("Invalid transition from " + currentState + " to " + attemptedTransition);
    }
}
