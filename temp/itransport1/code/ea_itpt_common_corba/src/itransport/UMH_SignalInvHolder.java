package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_SignalInv
 * <li> <b>Repository Id</b> IDL:itransport/UMH_SignalInv:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_SignalInv {
  ...
};
 * </pre>
 */
public final class UMH_SignalInvHolder implements org.omg.CORBA.portable.Streamable {
public itransport.UMH_SignalInv value;

public UMH_SignalInvHolder () {
}

public UMH_SignalInvHolder (final itransport.UMH_SignalInv _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.UMH_SignalInvHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.UMH_SignalInvHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.UMH_SignalInvHelper.type();
}
}
