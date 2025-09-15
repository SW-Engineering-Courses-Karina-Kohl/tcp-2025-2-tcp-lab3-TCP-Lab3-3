public class TrianguloEquilatero extends FiguraGeometrica{

  private double lado;

  public void TrianguloEquilatero(String cor, double lado){
    super(cor);
    this.lado = lado;
  }

  public double getLado(){
    return this.lado;
  }
  public void setLado(double lado){
    this.lado = lado;
  }
  //calcular area

  public double calcularPerimetro(){
    return 3 * this.lado;
  }
  public String getTipoFigura(){
    return "Triângulo Equilátero";
  }
  public string getDetalhes(){
    return "Lados: " /*+ this.lados*/;
  }
  @override
  public String getInfo(){
    return "ID: " /*+ this.id*/ + ", Cor: " /* this.cor*/ + ", Tipo: " + this.getTipoFigura() + ", Lados: " /*+ this.lado*/ + ", Área: " /*+ this.calcularArea()*/ + ", Perímetro: " /*+ this.calcularPerimetro()*/;
  }
  //ID: 2, Cor: Azul, Tipo: Retângulo, Largura: 10.00, Altura: 5.00, Área: 50.00, Perímetro: 30.00
}
