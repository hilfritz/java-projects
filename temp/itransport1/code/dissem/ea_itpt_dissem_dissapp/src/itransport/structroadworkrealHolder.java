package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/ea_itpt_main_eRMS/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structroadworkreal
 * <li> <b>Repository Id</b> IDL:itransport/structroadworkreal:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structroadworkreal {
  ...
};
 * </pre>
 */
public final class structroadworkrealHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structroadworkreal value;

public structroadworkrealHolder () {
}

public structroadworkrealHolder (final itransport.structroadworkreal _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.structroadworkrealHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.structroadworkrealHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.structroadworkrealHelper.type();
}
}
