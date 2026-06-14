package automata;

import java.util.Map;

import elements.State;
import elements.Symbol;
import utils.Pair;

public record DeltaMap(Map<Pair<State, Symbol>, State> map) {}
