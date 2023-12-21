package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HIV_Status
 * <li> <b>Repository Id</b> IDL:itransport/HIV_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HIV_Status {
  ...
};
 * </pre>
 */
public final class HIV_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HIV_Status value;

public HIV_StatusHolder () {
}

public HIV_StatusHolder (final itransport.HIV_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HIV_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HIV_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HIV_StatusHelper.type();
}
}
