package ownUtil;

public interface ObservableVonOumari {
	
	public void addObserverOumari(ObserverVonOumari obs);
	
	public void removeObserverOumari(ObserverVonOumari obs);
	
	public void notifyObserversOumari();
}
