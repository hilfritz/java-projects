package itransport.oim.intf.kpe.persistent.operation.vo;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class KPEITMapping{
  private String kpeRoadName ;
  private int kpeDir ;
  private int kpeLocCode;
  private String kpeLocDetail;
  private String itptRoadName;
  private int itptLocCode;
  private int itptDir;
  private String itptLocDetail;
  private int itptCreateFlag;
  private String symbol ;
  private float slipLen ;
  private float itptRefKM;
  private String formularPlus;
  private String formularMinus;

  public void setKpeRoadName(String _kpeRoadName) { this.kpeRoadName = _kpeRoadName; }
  public String getKpeRoadName() { return this.kpeRoadName; }

  public void setKpeDir(int _kpeDir) { this.kpeDir = _kpeDir; }
  public int getKpeDir() { return this.kpeDir; }

  public void setKpeLocCode(int _kpeLocCode) { this.kpeLocCode = _kpeLocCode; }
  public int getKpeLocCode(){ return this.kpeLocCode; }

  public void setKpeLocDetail(String _kpeLocDetail) { this.kpeLocDetail = _kpeLocDetail; }
  public String getKpeLocDetail(){ return this.kpeLocDetail; }

  public void setItptRoadName(String _itptRoadName) { this.itptRoadName = _itptRoadName; }
  public String getItptRoadName() { return this.itptRoadName; }

  public void setItptLocCode(int _itptLocCode) { this.itptLocCode = _itptLocCode; }
  public int getItptLocCode() { return this.itptLocCode; }

  public void setItptDir(int _itptDir) { this.itptDir = _itptDir; }
  public int getItptDir(){ return this.itptDir; }

  public void setItptLocDetail(String _itptLocDetail) { this.itptLocDetail = _itptLocDetail; }
  public String getItptLocDetail() { return this.itptLocDetail; }

  public void setItptCreateFlag(int _flag) { this.itptCreateFlag = _flag; }
  public int getItptCreateFlag(){ return this.itptCreateFlag; }

  public void setSymbol(String _symbol) { this.symbol = _symbol; }
  public String getSymbol() { return this.symbol; }

  public void setSlipLen(float len) { this.slipLen = len; }
  public float getSlipLen() { return this.slipLen; }

  public void setItptRefKM(float _refKM) { this.itptRefKM = _refKM; }
  public float getItptRefKM() { return this.itptRefKM; }

  public void setFormularPlus(String _plus) { this.formularPlus = _plus; }
  public String getFormularPlus() { return this.formularPlus; }

  public void setFormularMinus(String _minus) { this.formularMinus = _minus; }
  public String getFormularMinus() { return this.formularMinus; }

  public String toString(){
    final StringBuffer buffer = new StringBuffer("itransport.kpe.persistant.operation.vo.KPEITMappingEntity {");
    buffer.append("kpeRoadName=" + kpeRoadName);
    buffer.append(", kpeLocCode=" + kpeLocCode);
    buffer.append(", kpeLocDetail=" + kpeLocDetail);
    buffer.append(", kpeDir=" + kpeDir);
    buffer.append(", itptRoadName=" + itptRoadName);
    buffer.append(", itptDir=" + itptDir);
    buffer.append(", itptLocCode=" + itptLocCode);
    buffer.append(", itptLocDetail=" + itptLocDetail);
    buffer.append(", itptCreateFlag=" + itptCreateFlag);
    buffer.append(", symbol=" + symbol);
    buffer.append(", slipLen=" + slipLen);
    buffer.append(", itptRefKM=" + itptRefKM);
    buffer.append(", formularPlus=" + formularPlus);
    buffer.append(", formularMinus=" + formularMinus + "}");
    return buffer.toString();
  }
}