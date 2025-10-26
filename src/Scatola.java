public class Scatola<T> {

  private T contenuto;

  public Scatola(T contenuto) {
    this.contenuto = contenuto;
  }

  public T getContenuto() {
    return contenuto;
  }

  @Override
  public String toString() {
    return "Scatola{" +
      "contenuto=" + contenuto +
      '}';
  }

  public void apri() {
    System.out.println("Nella scatola c'è " + contenuto);
  }
}
