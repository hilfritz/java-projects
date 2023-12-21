package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class EmasTechAlarmDescStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EmasTechAlarmDescStruct value;

public EmasTechAlarmDescStructHolder () {
}

public EmasTechAlarmDescStructHolder (final itransport.EmasTechAlarmDescStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EmasTechAlarmDescStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EmasTechAlarmDescStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EmasTechAlarmDescStructHelper.type();
}
}
