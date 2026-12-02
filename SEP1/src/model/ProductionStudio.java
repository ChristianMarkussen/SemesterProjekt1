package model;

public class ProductionStudio
{
  private String name;

  public ProductionStudio(String name){
    setName(name);
  }
  public String getName(){
    return name;
  }
  public void setName(String name){
    if (name == null || name.isBlank()){
      throw new IllegalArgumentException("Name cannot be null");
    }
    this.name = name;
  }
  @Override public String toString(){
    return "Name: "+getName();
  }
  @Override public boolean equals(Object obj){
    if (obj == null || getClass() != obj.getClass()){
      return false;
    }
    ProductionStudio other = (ProductionStudio) obj;
    return name.equals(other.name);
  }
}
