package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RecipientStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RecipientStruct&gt RecipientStructSeq;
 * </pre>
 */
public final class RecipientStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RecipientStruct[] value;

public RecipientStructSeqHolder () {
}

public RecipientStructSeqHolder (final itransport.RecipientStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RecipientStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RecipientStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RecipientStructSeqHelper.type();
}
}
