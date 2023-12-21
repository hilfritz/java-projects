package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TED_Status
 * <li> <b>Repository Id</b> IDL:itransport/TED_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TED_Status {
  ...
};
 * </pre>
 */
public final class TED_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TED_Status value;

public TED_StatusHolder () {
}

public TED_StatusHolder (final itransport.TED_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TED_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TED_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TED_StatusHelper.type();
}
}
