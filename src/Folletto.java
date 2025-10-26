public class Folletto {

  private String name;

  public Folletto(String name) {
    this.name = name;
  }

  public void incartaRegalo(Scatola<?> regalo) {

    System.out.println(name + " incarta il regalo " + regalo.getContenuto());
  }
}
