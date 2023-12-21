package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Recipient_Struct
 * <li> <b>Repository Id</b> IDL:itransport/Recipient_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Recipient_Struct {
  ...
};
 * </pre>
 */
public final class Recipient_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Recipient_Struct value;

public Recipient_StructHolder () {
}

public Recipient_StructHolder (final itransport.Recipient_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Recipient_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Recipient_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Recipient_StructHelper.type();
}
}
