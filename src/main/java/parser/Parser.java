package parser;

import com.moandjiezana.toml.Toml;

import automata.Automata;
import automata.DeltaMap;
import automata.DeterministicFA;
import automata.NonDeterministicFA;
import elements.Alphabet;
import elements.State;
import elements.Symbol;
import utils.Pair;

import java.io.File;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static java.util.stream.Collectors.toSet;
import static java.util.stream.Collectors.partitioningBy;
import static java.util.stream.Collectors.toMap;

public class Parser {
  public static Automata parse(String fileName) throws Exception {
    final var toml = new Toml().read(new File(fileName));
    final var automataType = getAutomataType(toml);

    if (automataType.isEmpty()) throw new Exception("Tipo de Automata no reconocido");

    var type = AutomataType.valueOf(automataType.get());

    return switch (type) {
      case NFA -> parseNfa(toml);
      case DFA -> parseDfa(toml);
      default -> throw new Exception("Tipo de Automata no reconocido");
    };

  }

  private static Optional<String> getAutomataType(Toml toml) {
    String automataType = toml.getString("automataType");
    return Optional.ofNullable(automataType);
  }

  private static DeterministicFA parseDfa(Toml toml){
    var initialStateToml =
      Objects.requireNonNull(toml.getString("initialState"), "falta initialState");
    
    List<String> statesToml =
      Objects.requireNonNull(toml.getList("states"), "falta states");

    var deltasToml =
      Objects.requireNonNull(toml.getTables("delta"), "falta deltas");

    List<String> alphabetToml =
      Objects.requireNonNull(toml.getList("alphabet"), "falta alphabet");

    List<String> finalStatesToml =
      Objects.requireNonNull(toml.getList("finalStates"), "falta finalStates");

    var states = statesToml.stream()
      .map(name -> {
        var isInitial = name.equals(initialStateToml);
        var isFinal = finalStatesToml.contains(name);

        var flags = Stream.of(
          isInitial ? State.StateProperty.INITIAL : null,
          isFinal ? State.StateProperty.FINAL : null 
        )
        .filter(Objects::nonNull)
        .collect(toSet());

        return new State(name, flags);
      })
      .collect(toSet());

    var finalStates = states.stream()
      .filter(State::isFinal)
      .collect(toSet());

    var initialState = states.stream()
      .filter(State::isInitial)
      .findFirst()
      .orElseThrow();

    var alphabet = new Alphabet(alphabetToml.stream()
      .map(a -> new Symbol(a.charAt(0)))
      .collect(toSet()));

    var deltaMap = new DeltaMap(deltasToml.stream()
    .collect(toMap(
        d -> new Pair<>(
            State.findState(states, d.getString("from")),
            new Symbol(d.getString("symbol").charAt(0))),
        d -> State.findState(states, d.getString("to"))
    )));

    return new DeterministicFA(alphabet, states, initialState, finalStates, deltaMap);

  }

  private static NonDeterministicFA parseNfa(Toml content){
    // TODO
    throw new UnsupportedOperationException();
  }


  private enum AutomataType { DFA, NFA }
}
