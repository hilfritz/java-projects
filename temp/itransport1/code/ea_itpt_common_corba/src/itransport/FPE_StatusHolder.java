package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FPE_Status
 * <li> <b>Repository Id</b> IDL:itransport/FPE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FPE_Status {
  ...
};
 * </pre>
 */
public final class FPE_StatusHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FPE_Status value;

public FPE_StatusHolder () {
}

public FPE_StatusHolder (final itransport.FPE_Status _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FPE_StatusHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FPE_StatusHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FPE_StatusHelper.type();
}
}
