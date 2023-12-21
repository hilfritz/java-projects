package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_FailureClass
 * <li> <b>Repository Id</b> IDL:itransport/UMH_FailureClass:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_FailureClass {
  ...
};
 * </pre>
 */
public final class UMH_FailureClassHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_FailureClass value;

public UMH_FailureClassHolder () {
}

public UMH_FailureClassHolder (final itransport.UMH_FailureClass _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_FailureClassHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_FailureClassHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_FailureClassHelper.type();
}
}
