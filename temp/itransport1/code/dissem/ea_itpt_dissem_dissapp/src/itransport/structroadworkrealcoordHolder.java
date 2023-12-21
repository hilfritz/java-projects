package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkrealcoord
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkrealcoord:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkrealcoord {
  ...
};
 * </pre>
 */
public final class structroadworkrealcoordHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structroadworkrealcoord value;

public structroadworkrealcoordHolder () {
}

public structroadworkrealcoordHolder (final itransport.structroadworkrealcoord _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structroadworkrealcoordHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structroadworkrealcoordHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structroadworkrealcoordHelper.type();
}
}
