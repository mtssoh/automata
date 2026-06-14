package elements;

import java.util.Set;

public record State(String name, Set<StateProperty> props) {
  public enum StateProperty { INITIAL, FINAL }

  public State(String name, StateProperty... props) {
    this(name, Set.of(props));
  }

  public String name(){ return name; }

  public boolean isInitial() { return props.contains(StateProperty.INITIAL); }
  public boolean isFinal() { return props.contains(StateProperty.FINAL); }

  static public State findState(Set<State> states, String name){
    return states.stream()
      .filter(s -> s.name().equals(name))
      .findFirst()
      .orElseThrow();
  }
}
