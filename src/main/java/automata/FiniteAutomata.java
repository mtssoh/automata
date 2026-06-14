package automata;

import java.util.Set;

import elements.Alphabet;
import elements.State;

public abstract sealed class FiniteAutomata extends Automata permits DeterministicFA, NonDeterministicFA {
  private final Alphabet alphabet;
  private final Set<State> states;
  private final State initialState;
  private final Set<State> finalStates;
  private final DeltaMap deltaMap;

  public FiniteAutomata(Alphabet a, Set<State> s, State i, Set<State> f, DeltaMap d) {
    alphabet = a;
    states = s;
    initialState = i;
    finalStates = f;
    deltaMap = d;
  }

  public Alphabet alphabet() { return alphabet; }
  public Set<State> states() { return states; }
  public State initialState() { return initialState; }
  public Set<State> finalStates() { return finalStates; }
  public DeltaMap deltaMap() { return deltaMap; }
}
