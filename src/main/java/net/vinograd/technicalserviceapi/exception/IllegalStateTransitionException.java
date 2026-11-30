package net.vinograd.technicalserviceapi.exception;

import lombok.Getter;

@Getter
public class IllegalStateTransitionException extends RuntimeException {

    private final String firstState;

    private final String secondState;

    public IllegalStateTransitionException(String firstState, String secondState) {
        super("Invalid transition requested: " + firstState + " -> " + secondState);
        this.firstState = firstState;
        this.secondState = secondState;
    }

}