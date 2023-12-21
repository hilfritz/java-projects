package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BSW_Status
 * <li> <b>Repository Id</b> IDL:itransport/BSW_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BSW_Status {
  ...
};
 * </pre>
 */
public final class BSW_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.BSW_Status value;

public BSW_StatusHolder () {
}

public BSW_StatusHolder (final itransport.BSW_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.BSW_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.BSW_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.BSW_StatusHelper.type();
}
}
