package itransport.sysaw.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/sysaw_tim.idl"
 * <li> <b>IDL Name</b>      ::itransport::sysaw::corba::DissemAlarmSeq
 * <li> <b>Repository Id</b> IDL:itransport/sysaw/corba/DissemAlarmSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.sysaw.corba.SysawDissemTechAlarm&gt DissemAlarmSeq;
 * </pre>
 */
public final class DissemAlarmSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.sysaw.corba.SysawDissemTechAlarm[] value;

public DissemAlarmSeqHolder () {
}

public DissemAlarmSeqHolder (final itransport.sysaw.corba.SysawDissemTechAlarm[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.sysaw.corba.DissemAlarmSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.sysaw.corba.DissemAlarmSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.sysaw.corba.DissemAlarmSeqHelper.type();
}
}
