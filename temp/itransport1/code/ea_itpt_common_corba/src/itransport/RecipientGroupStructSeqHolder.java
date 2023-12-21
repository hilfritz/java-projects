package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientGroupStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/RecipientGroupStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.RecipientGroupStruct&gt RecipientGroupStructSeq;
 * </pre>
 */
public final class RecipientGroupStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RecipientGroupStruct[] value;

public RecipientGroupStructSeqHolder () {
}

public RecipientGroupStructSeqHolder (final itransport.RecipientGroupStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RecipientGroupStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RecipientGroupStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RecipientGroupStructSeqHelper.type();
}
}
