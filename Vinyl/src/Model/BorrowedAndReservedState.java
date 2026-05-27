package Model;

class BorrowedAndReservedState implements VinylState {
  @Override
  public void reserve(Vinyl vinyl, String user) {
    // Already reserved
  }

  @Override
  public void borrow(Vinyl vinyl, String user) {
    // Already borrowed
  }

  @Override
  public void returnVinyl(Vinyl vinyl, String user) {
    if (user.equals(vinyl.getBorrower())) {
      vinyl.setBorrower(null);
      vinyl.setState(new ReservedState());
    }
  }

  @Override
  public void remove(Vinyl vinyl) {
    vinyl.setMarkedForRemoval(true);
  }

  @Override
  public String getStatusString() { return "Borrowed & Reserved"; }
}
