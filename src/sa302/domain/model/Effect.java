package sa302.domain.model;

/** Design alternative 5.1: an Action produces one or more Effects. */
public interface Effect {
    void apply(Object target, Hero hero);
}
