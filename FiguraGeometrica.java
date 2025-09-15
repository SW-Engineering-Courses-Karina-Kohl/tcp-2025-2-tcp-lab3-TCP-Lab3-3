public abstract class FiguraGeometrica implements CalculosGeometricos{

  private String cor;
  private int  id;
  private static int totalFiguras = 0;

  void FiguraGeometrica(String cor){
    this.cor = cor;
    this.id = ++this.totalFiguras;
  }

  public String getCor(){
    return this.cor;
  }
  public void setCor(String cor){
    this.cor = cor;
  }
  public static int getTotalFiguras(){
    return this.totalFiguras;
  }
  public String getInfo(){
    return "ID: " /*+ this.id*/ + ", Cor: " /* this.cor*/;
  }
  //ID: 2, Cor: Azul, Tipo: Retângulo, Largura: 10.00, Altura: 5.00, Área: 50.00, Perímetro: 30.00
  public abstract string getDetalhes();
  
  
}
