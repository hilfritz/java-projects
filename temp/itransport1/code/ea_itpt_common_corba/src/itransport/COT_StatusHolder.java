package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::COT_Status
 * <li> <b>Repository Id</b> IDL:itransport/COT_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct COT_Status {
  ...
};
 * </pre>
 */
public final class COT_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.COT_Status value;

public COT_StatusHolder () {
}

public COT_StatusHolder (final itransport.COT_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.COT_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.COT_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.COT_StatusHelper.type();
}
}
