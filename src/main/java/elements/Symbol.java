package elements;

import java.util.List;

public record Symbol(char value) {
  static public List<Symbol> getListSymbol(String string){
    return string.chars()
      .mapToObj(c -> new Symbol((char) c))
      .toList();
  }
}
