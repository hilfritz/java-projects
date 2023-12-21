package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UNB_Status
 * <li> <b>Repository Id</b> IDL:itransport/UNB_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UNB_Status {
  ...
};
 * </pre>
 */
public final class UNB_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UNB_Status value;

public UNB_StatusHolder () {
}

public UNB_StatusHolder (final itransport.UNB_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UNB_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UNB_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UNB_StatusHelper.type();
}
}
