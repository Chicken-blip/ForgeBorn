package ca.ACOII.forgeborn.core.schedule;

import ca.ACOII.forgeborn.core.runtime.ConstructState;

public record TrainAction(String statId, int amount) implements RunAction {

    @Override
    public ConstructState apply(ConstructState construct) {
        ConstructState newConstruct = new ConstructState(construct);
        newConstruct.trainStat(statId, amount);
        return newConstruct;
    }
}
