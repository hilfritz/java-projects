package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA24HrForeCastList
 * <li> <b>Repository Id</b> IDL:itransport/NEA24HrForeCastList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA24HrForeCast&gt NEA24HrForeCastList;
 * </pre>
 */
public final class NEA24HrForeCastListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEA24HrForeCast[] value;

public NEA24HrForeCastListHolder () {
}

public NEA24HrForeCastListHolder (final itransport.structNEA24HrForeCast[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NEA24HrForeCastListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NEA24HrForeCastListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NEA24HrForeCastListHelper.type();
}
}
