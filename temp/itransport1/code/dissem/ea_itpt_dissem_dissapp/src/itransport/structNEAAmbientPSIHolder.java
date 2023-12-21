package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAAmbientPSI
 * <li> <b>Repository Id</b> IDL:itransport/structNEAAmbientPSI:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAAmbientPSI {
  ...
};
 * </pre>
 */
public final class structNEAAmbientPSIHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEAAmbientPSI value;

public structNEAAmbientPSIHolder () {
}

public structNEAAmbientPSIHolder (final itransport.structNEAAmbientPSI _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structNEAAmbientPSIHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structNEAAmbientPSIHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structNEAAmbientPSIHelper.type();
}
}
