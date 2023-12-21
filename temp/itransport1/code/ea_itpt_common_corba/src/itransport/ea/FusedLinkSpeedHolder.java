package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::FusedLinkSpeed
 * <li> <b>Repository Id</b> IDL:itransport/ea/FusedLinkSpeed:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FusedLinkSpeed {
  ...
};
 * </pre>
 */
public final class FusedLinkSpeedHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.FusedLinkSpeed value;

public FusedLinkSpeedHolder () {
}

public FusedLinkSpeedHolder (final itransport.ea.FusedLinkSpeed _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.FusedLinkSpeedHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.FusedLinkSpeedHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.FusedLinkSpeedHelper.type();
}
}
