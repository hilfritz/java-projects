package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class GlideTechAlarmDescStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.GlideTechAlarmDescStruct value;

public GlideTechAlarmDescStructHolder () {
}

public GlideTechAlarmDescStructHolder (final itransport.GlideTechAlarmDescStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.GlideTechAlarmDescStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.GlideTechAlarmDescStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.GlideTechAlarmDescStructHelper.type();
}
}
