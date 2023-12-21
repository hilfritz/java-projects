package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EPO_Status
 * <li> <b>Repository Id</b> IDL:itransport/EPO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EPO_Status {
  ...
};
 * </pre>
 */
public final class EPO_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EPO_Status value;

public EPO_StatusHolder () {
}

public EPO_StatusHolder (final itransport.EPO_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EPO_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EPO_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EPO_StatusHelper.type();
}
}
