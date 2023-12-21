package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientGroupStruct
 * <li> <b>Repository Id</b> IDL:itransport/RecipientGroupStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RecipientGroupStruct {
  ...
};
 * </pre>
 */
public final class RecipientGroupStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RecipientGroupStruct value;

public RecipientGroupStructHolder () {
}

public RecipientGroupStructHolder (final itransport.RecipientGroupStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RecipientGroupStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RecipientGroupStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RecipientGroupStructHelper.type();
}
}
