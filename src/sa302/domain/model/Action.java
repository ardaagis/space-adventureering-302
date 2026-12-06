package sa302.domain.model;

/**
 * Design alternative 5.1: every object offers Action objects instead of one switch statement.
 * A new action is a new class; existing classes do not change.
 */
public interface Action {
    Result execute(Object target, Hero hero);
}
