import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Main {
  public static void main(String[] args) throws IOException {
    new BufferedReader(new FileReader("formulario.txt"))
            .lines()
            .forEach(System.out::println);

  }
}

