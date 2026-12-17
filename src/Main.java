public class Main {
  public static void main(String[] args) {
    BetterCoffeeLine line = new BetterCoffeeLine();
    line.join("Ana");
    line.join("Ben");
    line.join("Chen");
    line.join("Dana");       // should be turned away
    // line.add(0, "Eve");   // compile error: BetterCoffeeLine has no add method

    System.out.println("Line: " + line);
    System.out.println("Size: " + line.size());
    System.out.println("Now serving: " + line.serveNext());
  }
}
  
