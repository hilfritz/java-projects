package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemIRSeq
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemIRSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sysaw.corba.SysawDissemIR&gt DissemIRSeq;
 * </pre>
 */
public final class DissemIRSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sysaw.corba.SysawDissemIR[] value;

public DissemIRSeqHolder () {
}

public DissemIRSeqHolder (final itransport.sysaw.corba.SysawDissemIR[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sysaw.corba.DissemIRSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sysaw.corba.DissemIRSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sysaw.corba.DissemIRSeqHelper.type();
}
}
