package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMASEqtInfoStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMASEqtInfoStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMASEqtInfoStruct&gt EMASEqtInfoStructSeq;
 * </pre>
 */
public final class EMASEqtInfoStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMASEqtInfoStruct[] value;

public EMASEqtInfoStructSeqHolder () {
}

public EMASEqtInfoStructSeqHolder (final itransport.EMASEqtInfoStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMASEqtInfoStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMASEqtInfoStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMASEqtInfoStructSeqHelper.type();
}
}
