package automata;

import java.util.Optional;
import java.util.Set;
import java.util.List;

import elements.Alphabet;
import elements.State;
import elements.Symbol;
import utils.Pair;

public final class DeterministicFA
    extends FiniteAutomata
    implements DeterministicDelta {

  public DeterministicFA(Alphabet a, Set<State> s, State i, Set<State> f, DeltaMap d) {
    super(a, s, i, f, d);
  }

  public Optional<State> delta(Pair<State, Symbol> input) {
    return Optional.ofNullable(deltaMap().map().get(input));
  }

  public Optional<State> deltaStar(State state, List<Symbol> word) {
    if (word.isEmpty()) return Optional.of(state);
    var stateResult = delta(new Pair<>(state, word.getFirst()));
    if (stateResult.isEmpty()) return Optional.empty();
    return deltaStar(stateResult.get(), word.subList(1, word.size()));
  }

  public boolean accepts(List<Symbol> word) {
    var state = deltaStar(initialState(), word);
    return state.isPresent() && state.get().isFinal();
  }
}
