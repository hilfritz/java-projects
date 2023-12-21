package itransport.oim.intf.kpe.formular;

import itransport.oim.intf.kpe.persistent.operation.vo.KPEITMapping;

/**
 * <p>Title: KPE Interface</p>
 * <p>Description: Handing of data transmission</p>
 * <p>Copyright: Copyright (c) 2005</p>
 * <p>Company: ST Electronics(Info-Comm)</p>
 * @author Tao Xuesong
 * @version 1.0
 */

public class Template {
  private KPEITMapping mapping ;
  private float staticValue ;
  private String[] plus ;
  private String[] minus ;

  public void setKPEITMapping(KPEITMapping _mapping) { this.mapping = _mapping; }
  public KPEITMapping getKPEITMapping() { return this.mapping; }

  public void setStaticValue(float _staticValue){ this.staticValue = _staticValue; }
  public float getStaticValue(){ return this.staticValue; }

  public void setMinus(String[] _minus) { this.minus = _minus; }
  public String[] getMinus(){ return this.minus; }

  public void setPlus(String[] _plus){ this.plus = _plus; }
  public String[] getPlus(){ return this.plus; }
}