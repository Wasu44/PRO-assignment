package Model;

import java.util.List;
import java.util.Random;

public class Simulator implements Runnable {
  private VinylLibraryModel model;
  private Random random;
  private String[] dummyUsers = {"Alice", "Bob", "Charlie"};

  public Simulator(VinylLibraryModel model) {
    this.model = model;
    this.random = new Random();
  }

  @Override
  public void run() {
    while (true) {
      try {
        Thread.sleep(3000 + random.nextInt(4000)); // Sleep 3-7 seconds
        List<Vinyl> currentVinyls = model.getVinyls();

        if (!currentVinyls.isEmpty()) {
          Vinyl randomVinyl = currentVinyls.get(random.nextInt(currentVinyls.size()));
          String randomUser = dummyUsers[random.nextInt(dummyUsers.length)];
          int action = random.nextInt(4);

          switch (action) {
            case 0: model.reserve(randomVinyl, randomUser); break;
            case 1: model.borrow(randomVinyl, randomUser); break;
            case 2: model.returnVinyl(randomVinyl, randomUser); break;
            case 3:
              // Only occasional random removals
              if (random.nextInt(10) > 8) model.remove(randomVinyl);
              break;
          }
        }
      } catch (InterruptedException e) {
        e.printStackTrace();
      }
    }
  }
}
