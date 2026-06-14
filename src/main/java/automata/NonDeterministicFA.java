package automata;

import java.util.List;
import java.util.Set;

import elements.Alphabet;
import elements.State;
import elements.Symbol;
import utils.Pair;

public final class NonDeterministicFA
    extends FiniteAutomata
    implements NonDeterministicDelta {

  public NonDeterministicFA(Alphabet a, Set<State> s, State i, Set<State> f, DeltaMap d) {
    super(a, s, i, f, d);
  }

  public Set<State> delta(Pair<State, Symbol> input) {
    throw new UnsupportedOperationException("TODO");
  }

  public Set<State> deltaStar(State state, List<Symbol> word) {
    throw new UnsupportedOperationException("TODO");
  }

  public boolean accepts(List<Symbol> word) {
    throw new UnsupportedOperationException("TODO");
  }
}
