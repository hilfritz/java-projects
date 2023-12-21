package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMAS_NoRT_StructSeq
 * <li> <b>Repository Id</b> IDL:itransport/EMAS_NoRT_StructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.EMAS_NoRT_Struct&gt EMAS_NoRT_StructSeq;
 * </pre>
 */
public final class EMAS_NoRT_StructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EMAS_NoRT_Struct[] value;

public EMAS_NoRT_StructSeqHolder () {
}

public EMAS_NoRT_StructSeqHolder (final itransport.EMAS_NoRT_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EMAS_NoRT_StructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EMAS_NoRT_StructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EMAS_NoRT_StructSeqHelper.type();
}
}
