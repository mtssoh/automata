package automata;

import java.util.Set;
import java.util.List;

import elements.State;
import elements.Symbol;
import utils.Pair;

public interface NonDeterministicDelta {
  Set<State> delta(Pair<State, Symbol> input);
  Set<State> deltaStar(State state, List<Symbol> word);
  boolean accepts(List<Symbol> word);
}
