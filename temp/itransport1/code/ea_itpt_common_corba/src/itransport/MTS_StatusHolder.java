package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::MTS_Status
 * <li> <b>Repository Id</b> IDL:itransport/MTS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct MTS_Status {
  ...
};
 * </pre>
 */
public final class MTS_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.MTS_Status value;

public MTS_StatusHolder () {
}

public MTS_StatusHolder (final itransport.MTS_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.MTS_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.MTS_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.MTS_StatusHelper.type();
}
}
