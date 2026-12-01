package ca.ACOII.forgeborn.core.schedule;

import java.util.List;

public class RunLoop {
    public static RunState createRun(RunState runState, List<RunAction> actions) {
        RunState newState = new RunState(runState);
        for (RunAction action : actions) {
            switch (action.action()) {
                case TRAIN -> newState.setConstruct(action.apply(newState.getConstruct()));
                default -> throw new UnsupportedOperationException("Unsupported action: " + action);
            }
            newState = newState.advance(newState);
        }
        return newState;
    }
}
