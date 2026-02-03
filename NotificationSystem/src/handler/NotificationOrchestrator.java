package handler;

import repository.InMemoryNotificationStore;

public class NotificationOrchestrator {

    private final RuleEngine ruleEngine;
    private final InMemoryNotificationStore inMemoryNotificationStore;
    public NotificationOrchestrator(RuleEngine ruleEngine, RuleEngine ruleEngine1, InMemoryNotificationStore inMemoryNotificationStore) {

        this.ruleEngine = ruleEngine1;
        this.inMemoryNotificationStore = inMemoryNotificationStore;
    }
}
