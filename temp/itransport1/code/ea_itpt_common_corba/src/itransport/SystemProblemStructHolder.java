package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SystemProblemStruct
 * <li> <b>Repository Id</b> IDL:itransport/SystemProblemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SystemProblemStruct {
  ...
};
 * </pre>
 */
public final class SystemProblemStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.SystemProblemStruct value;

public SystemProblemStructHolder () {
}

public SystemProblemStructHolder (final itransport.SystemProblemStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.SystemProblemStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.SystemProblemStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.SystemProblemStructHelper.type();
}
}
