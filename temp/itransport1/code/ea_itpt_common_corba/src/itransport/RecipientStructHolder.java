package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RecipientStruct
 * <li> <b>Repository Id</b> IDL:itransport/RecipientStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RecipientStruct {
  ...
};
 * </pre>
 */
public final class RecipientStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.RecipientStruct value;

public RecipientStructHolder () {
}

public RecipientStructHolder (final itransport.RecipientStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.RecipientStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.RecipientStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.RecipientStructHelper.type();
}
}
