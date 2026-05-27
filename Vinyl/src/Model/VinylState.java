package Model;

public interface VinylState {
  void reserve(Vinyl vinyl, String user);
  void borrow(Vinyl vinyl, String user);
  void returnVinyl(Vinyl vinyl, String user);
  void remove(Vinyl vinyl);
  String getStatusString();
}
