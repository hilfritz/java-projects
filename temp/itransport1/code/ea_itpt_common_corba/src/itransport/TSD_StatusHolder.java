package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TSD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSD_Status {
  ...
};
 * </pre>
 */
public final class TSD_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.TSD_Status value;

public TSD_StatusHolder () {
}

public TSD_StatusHolder (final itransport.TSD_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TSD_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TSD_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TSD_StatusHelper.type();
}
}
