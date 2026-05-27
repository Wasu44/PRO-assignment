package Model;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;

import java.util.ArrayList;
import java.util.List;

public class VinylLibraryModel implements PropertyChangeSubject
{
  private List<Vinyl> vinyls;
  private PropertyChangeSupport support;

  public VinylLibraryModel() {
    this.vinyls = new ArrayList<>();
    this.support = new PropertyChangeSupport(this);

    // Seed some initial data
    vinyls.add(new Vinyl("Dark Side of the Moon", "Pink Floyd", 1973));
    vinyls.add(new Vinyl("Abbey Road", "The Beatles", 1969));
    vinyls.add(new Vinyl("Rumours", "Fleetwood Mac", 1977));
  }

  public synchronized void reserve(Vinyl vinyl, String user) {
    vinyl.reserve(user);
    notifyChanges();
  }

  public synchronized void borrow(Vinyl vinyl, String user) {
    vinyl.borrow(user);
    notifyChanges();
  }

  public synchronized void returnVinyl(Vinyl vinyl, String user) {
    vinyl.returnVinyl(user);
    cleanUpRemoved();
    notifyChanges();
  }

  public synchronized void remove(Vinyl vinyl) {
    vinyl.remove();
    cleanUpRemoved();
    notifyChanges();
  }
  
  public synchronized void addVinyl(Vinyl vinyl) {
      this.vinyls.add(vinyl);
      notifyChanges();
  }

  private void cleanUpRemoved() {
    vinyls.removeIf(Vinyl::isActuallyRemoved);
  }

  private void notifyChanges() {
    // Send a fresh copy of the list to avoid concurrency issues in the View
    support.firePropertyChange("LibraryChanged", null, new ArrayList<>(vinyls));
  }

  @Override
  public void addPropertyChangeListener(String name, PropertyChangeListener listener) {
    support.addPropertyChangeListener(name, listener);
    // Fire immediately upon subscription (MVVM specific trick from Ex 6.1)
    listener.propertyChange(new java.beans.PropertyChangeEvent(this, name, null, new ArrayList<>(vinyls)));
  }

  @Override
  public void removePropertyChangeListener(String name, PropertyChangeListener listener) {
    support.removePropertyChangeListener(name, listener);
  }

  public List<Vinyl> getVinyls() { return vinyls; }

  public synchronized Vinyl getVinylByTitle(String title) {
    for (Vinyl v : vinyls) {
      if (v.getTitle().equals(title)) {
        return v;
      }
    }
    return null;
  }


}
