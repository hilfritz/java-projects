package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::COE_Status
 * <li> <b>Repository Id</b> IDL:itransport/COE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct COE_Status {
  ...
};
 * </pre>
 */
public final class COE_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.COE_Status value;

public COE_StatusHolder () {
}

public COE_StatusHolder (final itransport.COE_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.COE_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.COE_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.COE_StatusHelper.type();
}
}
