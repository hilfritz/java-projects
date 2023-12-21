package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSLibGeneralStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/VMSLibGeneralStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.VMSLibGeneralStruct&gt VMSLibGeneralStructSeq;
 * </pre>
 */
public final class VMSLibGeneralStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.VMSLibGeneralStruct[] value;

public VMSLibGeneralStructSeqHolder () {
}

public VMSLibGeneralStructSeqHolder (final itransport.VMSLibGeneralStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.VMSLibGeneralStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.VMSLibGeneralStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.VMSLibGeneralStructSeqHelper.type();
}
}
