import java.util.ArrayList;

// Version 1: built with INHERITANCE
public class CoffeeLine extends ArrayList<String> {
  private static final int MAX_PEOPLE = 3;

  // Rule: join at the back, and only if there is room.
  @Override
  public boolean add(String name) {
    if (size() >= MAX_PEOPLE) {
      System.out.println("Sorry " + name + ", the line is full.");
      return false;
    }
    return super.add(name);
  }

  // Rule: serve whoever has waited longest.
  public String serveNext() {
    return remove(0);
  }
}
