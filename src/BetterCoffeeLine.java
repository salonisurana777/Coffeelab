import java.util.ArrayList;
import java.util.List;

// Version 2: built with DELEGATION
public class BetterCoffeeLine {   // note: no "extends"
  private static final int MAX_PEOPLE = 3;
  private final List<String> people = new ArrayList<>();   // the delegate

  public boolean join(String name) {
    if (people.size() >= MAX_PEOPLE) {
      System.out.println("Sorry " + name + ", the line is full.");
      return false;
    }
    // TODO 1: ask `people` to add the name at the back
    return people.add(name);
  }

  public String serveNext() {
    // TODO 2: ask `people` to remove and return the first name
    return people.remove(0);
  }

  public int size() {
    // TODO 3: forward to people
    return people.size();
  }

  @Override
  public String toString() {
    // TODO 4: forward to people
    return people.toString();
  }
}