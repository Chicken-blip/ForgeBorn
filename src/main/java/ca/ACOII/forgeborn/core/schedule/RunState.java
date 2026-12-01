package ca.ACOII.forgeborn.core.schedule;

import ca.ACOII.forgeborn.core.runtime.ConstructState;

public class RunState {
    int totalTurns, actionsPerTurn;
    ConstructState construct;
    int currentTurn;
    boolean complete;
    public RunState() {
        totalTurns = 10;
        actionsPerTurn = 1;
        construct = null;
        currentTurn = 0;
        complete = false;
    }

    public RunState(ConstructState construct, int totalTurns, int actionsPerTurn) {
        this();
        this.construct = construct;
        this.totalTurns = totalTurns;
        this.actionsPerTurn = actionsPerTurn;
    }

    public RunState(RunState runState) {
        this(runState.construct, runState.getTotalTurns(), runState.getActionsPerTurn());
        currentTurn = runState.getCurrentTurn();
        complete = runState.isComplete();
    }

    public static RunState start(ConstructState construct, int totalTurns, int actionsPerTurn) {
        return new RunState(construct, totalTurns, actionsPerTurn);
    }

    public RunState advance(RunState runState) {
        if (runState.complete) throw new IllegalStateException("Run has already completed");
        RunState newRunState = new RunState();
        newRunState.construct = runState.construct;
        newRunState.totalTurns = runState.totalTurns;
        newRunState.actionsPerTurn = runState.actionsPerTurn;
        newRunState.currentTurn = ++runState.currentTurn;
        newRunState.complete = (runState.currentTurn == runState.totalTurns);
        return newRunState;
    }

    public int getTotalTurns() {
        return totalTurns;
    }

    public void setTotalTurns(int totalTurns) {
        this.totalTurns = totalTurns;
    }

    public int getActionsPerTurn() {
        return actionsPerTurn;
    }

    public void setActionsPerTurn(int actionsPerTurn) {
        this.actionsPerTurn = actionsPerTurn;
    }

    public ConstructState getConstruct() {
        return construct;
    }

    public void setConstruct(ConstructState construct) {
        this.construct = construct;
    }

    public int getCurrentTurn() {
        return currentTurn;
    }

    public void setCurrentTurn(int currentTurn) {
        this.currentTurn = currentTurn;
    }

    public boolean isComplete() {
        return complete;
    }
}
