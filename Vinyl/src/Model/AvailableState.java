package Model;

public class AvailableState implements VinylState {
  @Override
  public void reserve(Vinyl vinyl, String user) {
    vinyl.setReserver(user);
    vinyl.setState(new ReservedState());
  }

  @Override
  public void borrow(Vinyl vinyl, String user) {
    vinyl.setBorrower(user);
    vinyl.setState(new BorrowedState());
  }

  @Override
  public void returnVinyl(Vinyl vinyl, String user) {
    // Do nothing, already available
  }

  @Override
  public void remove(Vinyl vinyl) {
    vinyl.setActuallyRemoved(true);
  }

  @Override
  public String getStatusString() { return "Available"; }
}
