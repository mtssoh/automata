package automata;

import java.util.List;
import java.util.Optional;

import elements.State;
import elements.Symbol;
import utils.Pair;

public interface DeterministicDelta {
  Optional<State> delta(Pair<State, Symbol> input);
  Optional<State> deltaStar(State state, List<Symbol> word);
  boolean accepts(List<Symbol> word);
}
