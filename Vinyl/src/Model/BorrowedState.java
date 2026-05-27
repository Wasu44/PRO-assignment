package Model;

class BorrowedState implements VinylState
{

  @Override
  public void reserve(Vinyl vinyl, String user) {
    if (!vinyl.isMarkedForRemoval()) {
      vinyl.setReserver(user);
      vinyl.setState(new BorrowedAndReservedState());
    }
  }

  @Override
  public void borrow(Vinyl vinyl, String user) {
    // Already borrowed
  }

  @Override
  public void returnVinyl(Vinyl vinyl, String user) {
    if (user.equals(vinyl.getBorrower())) {
      vinyl.setBorrower(null);
      if (vinyl.isMarkedForRemoval()) {
        vinyl.setActuallyRemoved(true); // Swept by model
      } else {
        vinyl.setState(new AvailableState());
      }
    }
  }

  @Override
  public void remove(Vinyl vinyl) {
    vinyl.setMarkedForRemoval(true);
  }

  @Override
  public String getStatusString() { return "Borrowed"; }
}
