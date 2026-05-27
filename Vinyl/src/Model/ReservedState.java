package Model;

class ReservedState implements VinylState {
  @Override
  public void reserve(Vinyl vinyl, String user) {
    // Cannot reserve, already reserved
  }

  @Override
  public void borrow(Vinyl vinyl, String user) {
    if (user.equals(vinyl.getReserver())) {
      vinyl.setReserver(null);
      vinyl.setBorrower(user);
      vinyl.setState(new BorrowedState());
    }
  }

  @Override
  public void returnVinyl(Vinyl vinyl, String user) {
    // Not borrowed, cannot return
  }

  @Override
  public void remove(Vinyl vinyl) {
    vinyl.setMarkedForRemoval(true);
  }

  @Override
  public String getStatusString() { return "Reserved"; }
}
