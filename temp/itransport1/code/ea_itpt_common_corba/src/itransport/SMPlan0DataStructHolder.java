package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SMPlan0DataStruct
 * <li> <b>Repository Id</b> IDL:itransport/SMPlan0DataStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SMPlan0DataStruct {
  ...
};
 * </pre>
 */
public final class SMPlan0DataStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SMPlan0DataStruct value;

public SMPlan0DataStructHolder () {
}

public SMPlan0DataStructHolder (final itransport.SMPlan0DataStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SMPlan0DataStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SMPlan0DataStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SMPlan0DataStructHelper.type();
}
}
