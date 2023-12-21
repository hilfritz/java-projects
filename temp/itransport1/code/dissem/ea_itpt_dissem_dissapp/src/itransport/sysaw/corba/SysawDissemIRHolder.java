package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::SysawDissemIR
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/SysawDissemIR:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SysawDissemIR {
  ...
};
 * </pre>
 */
public final class SysawDissemIRHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sysaw.corba.SysawDissemIR value;

public SysawDissemIRHolder () {
}

public SysawDissemIRHolder (final itransport.sysaw.corba.SysawDissemIR _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sysaw.corba.SysawDissemIRHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sysaw.corba.SysawDissemIRHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sysaw.corba.SysawDissemIRHelper.type();
}
}
