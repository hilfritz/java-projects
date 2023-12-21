package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DET_Status
 * <li> <b>Repository Id</b> IDL:itransport/DET_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DET_Status {
  ...
};
 * </pre>
 */
public final class DET_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.DET_Status value;

public DET_StatusHolder () {
}

public DET_StatusHolder (final itransport.DET_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.DET_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.DET_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.DET_StatusHelper.type();
}
}
