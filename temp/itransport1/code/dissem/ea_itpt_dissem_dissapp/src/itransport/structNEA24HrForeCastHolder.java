package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA24HrForeCast
 * <li> <b>Repository Id</b> IDL:itransport/structNEA24HrForeCast:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA24HrForeCast {
  ...
};
 * </pre>
 */
public final class structNEA24HrForeCastHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEA24HrForeCast value;

public structNEA24HrForeCastHolder () {
}

public structNEA24HrForeCastHolder (final itransport.structNEA24HrForeCast _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structNEA24HrForeCastHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structNEA24HrForeCastHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structNEA24HrForeCastHelper.type();
}
}
