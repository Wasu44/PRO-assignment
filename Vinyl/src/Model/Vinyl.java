package Model;

public class Vinyl {
  private String title;
  private String artist;
  private int year;
  private transient VinylState currentState;
  private String stateName;

  private String borrower;
  private String reserver;
  private boolean markedForRemoval;
  private boolean actuallyRemoved;

  public Vinyl(String title, String artist, int year) {
    this.title = title;
    this.artist = artist;
    this.year = year;
    this.currentState = new AvailableState();
    this.stateName = currentState.getStatusString();
    this.borrower = null;
    this.reserver = null;
    this.markedForRemoval = false;
    this.actuallyRemoved = false;
  }

  public void reserve(String user) { currentState.reserve(this, user); }
  public void borrow(String user) { currentState.borrow(this, user); }
  public void returnVinyl(String user) { currentState.returnVinyl(this, user); }
  public void remove() { currentState.remove(this); }

  // State Mutators
  void setState(VinylState state) { 
      this.currentState = state; 
      this.stateName = state.getStatusString();
  }
  void setBorrower(String borrower) { this.borrower = borrower; }
  void setReserver(String reserver) { this.reserver = reserver; }
  void setMarkedForRemoval(boolean marked) { this.markedForRemoval = marked; }
  void setActuallyRemoved(boolean removed) { this.actuallyRemoved = removed; }

  // Getters
  public String getTitle() { return title; }
  public String getBorrower() { return borrower; }
  public String getReserver() { return reserver; }
  public boolean isMarkedForRemoval() { return markedForRemoval; }
  public boolean isActuallyRemoved() { return actuallyRemoved; }
  
  public String getStateName() { return stateName; }
  
  public String getStateString() {
      if (currentState != null) {
          return currentState.getStatusString();
      }
      return stateName; // Fallback if reconstructed by Gson
  }

  @Override
  public String toString() {
    String base = title + " by " + artist + " (" + year + ") - " + getStateString();
    if (borrower != null) base += " [Borrowed by: " + borrower + "]";
    if (reserver != null) base += " [Reserved by: " + reserver + "]";
    if (markedForRemoval) base += " (MARKED FOR REMOVAL)";
    return base;
  }

  public String getArtist()
  {
    return artist;
  }

  public int getYear()
  {
    return year;
  }
}
