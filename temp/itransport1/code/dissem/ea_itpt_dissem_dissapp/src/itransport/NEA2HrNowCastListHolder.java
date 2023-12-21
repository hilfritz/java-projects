package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEA2HrNowCastList
 * <li> <b>Repository Id</b> IDL:itransport/NEA2HrNowCastList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEA2HrNowCast&gt NEA2HrNowCastList;
 * </pre>
 */
public final class NEA2HrNowCastListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEA2HrNowCast[] value;

public NEA2HrNowCastListHolder () {
}

public NEA2HrNowCastListHolder (final itransport.structNEA2HrNowCast[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NEA2HrNowCastListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NEA2HrNowCastListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NEA2HrNowCastListHelper.type();
}
}
