package ca.ACOII.forgeborn.core.schedule;

import ca.ACOII.forgeborn.core.runtime.ConstructState;

public interface RunAction {
    Action action();
    ConstructState apply(ConstructState construct);
}
