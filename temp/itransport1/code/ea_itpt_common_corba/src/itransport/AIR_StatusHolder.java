package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIR_Status
 * <li> <b>Repository Id</b> IDL:itransport/AIR_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AIR_Status {
  ...
};
 * </pre>
 */
public final class AIR_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.AIR_Status value;

public AIR_StatusHolder () {
}

public AIR_StatusHolder (final itransport.AIR_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AIR_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AIR_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AIR_StatusHelper.type();
}
}
