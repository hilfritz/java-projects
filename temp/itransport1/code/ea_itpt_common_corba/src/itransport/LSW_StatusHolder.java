package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LSW_Status
 * <li> <b>Repository Id</b> IDL:itransport/LSW_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LSW_Status {
  ...
};
 * </pre>
 */
public final class LSW_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.LSW_Status value;

public LSW_StatusHolder () {
}

public LSW_StatusHolder (final itransport.LSW_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LSW_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LSW_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LSW_StatusHelper.type();
}
}
