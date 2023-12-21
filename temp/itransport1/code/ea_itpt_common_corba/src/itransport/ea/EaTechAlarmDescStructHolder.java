package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class EaTechAlarmDescStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.ea.EaTechAlarmDescStruct value;

public EaTechAlarmDescStructHolder () {
}

public EaTechAlarmDescStructHolder (final itransport.ea.EaTechAlarmDescStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.ea.EaTechAlarmDescStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.ea.EaTechAlarmDescStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.ea.EaTechAlarmDescStructHelper.type();
}
}
