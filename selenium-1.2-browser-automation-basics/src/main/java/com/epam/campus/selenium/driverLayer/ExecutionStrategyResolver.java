package com.epam.campus.selenium.driverLayer;

public class ExecutionStrategyResolver {
    public static ExecutionStrategy resolve(DriverConfig config) {

        if (config.getExecutionType()==ExecutionType.REMOTE) {
            return new RemoteExecutionStrategy();
        }

        return new LocalExecutionStrategy();
    }
}
