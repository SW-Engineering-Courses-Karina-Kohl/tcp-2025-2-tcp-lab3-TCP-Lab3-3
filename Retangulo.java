public class Retangulo extends FiguraGeometrica{

  private double largura;
  private double altura;

  public void Retangulo(String cor, double largura, double altura){
    super(cor);
    this.largura = largura;
    this.altura = altura;
  }

  public double getLargura(){
    return this.largura;
  }
  public void setLargura(double largura){
    this.largura = largura;
  }
  public double getAltura(){
    return this.altura;
  }
  public void setAltura(double altura){
    this.altura = altura;
  }
  public double calcularArea(){
    return this.largura * this.altura;
  }
  public double calcularPerimetro(){
    return 2 * (this.largura + this.altura);
  }
  public String getTipoFigura(){
    return "Retângulo";
  }
  public string getDetalhes(){
    return "Largura: " + /*this.largura +*/ ", Altura: " /*+ 5.00*/;
  }
  @override
  public String getInfo(){
    return "ID: " /*+ this.id*/ + ", Cor: " /* this.cor*/ + ", Tipo: " + this.getTipoFigura() + ", Largura: " /*+ this.largura*/ + ", Altura: " /*+ this.altura*/ + ", Área: " /*+ this.calcularArea()*/ + ", Perímetro: " /*+ this.calcularPerimetro()*/;
  }
  
}
