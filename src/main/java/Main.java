import elements.Symbol;
import parser.Parser;
import java.util.Scanner;

import static java.lang.System.out;

import automata.DeterministicFA;

void main() throws Exception {
  var automata = Parser.parse("dfa.toml");
  var scanner = new Scanner(System.in);

  while(true){
    out.print("> ");
    var word = Symbol.getListSymbol(scanner.nextLine().trim());
    var output = ((DeterministicFA) automata).accepts(word);
    System.out.println(output);
  }
}


