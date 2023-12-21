package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Message_StructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Message_StructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RBBI_Message_Struct&gt RBBI_Message_StructSeq;
 * </pre>
 */
public final class RBBI_Message_StructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RBBI_Message_Struct[] value;

public RBBI_Message_StructSeqHolder () {
}

public RBBI_Message_StructSeqHolder (final itransport.RBBI_Message_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RBBI_Message_StructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RBBI_Message_StructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RBBI_Message_StructSeqHelper.type();
}
}
