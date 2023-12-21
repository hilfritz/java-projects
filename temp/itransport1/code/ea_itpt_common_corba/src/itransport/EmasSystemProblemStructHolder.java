package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EmasSystemProblemStruct
 * <li> <b>Repository Id</b> IDL:itransport/EmasSystemProblemStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EmasSystemProblemStruct {
  ...
};
 * </pre>
 */
public final class EmasSystemProblemStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.EmasSystemProblemStruct value;

public EmasSystemProblemStructHolder () {
}

public EmasSystemProblemStructHolder (final itransport.EmasSystemProblemStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.EmasSystemProblemStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.EmasSystemProblemStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.EmasSystemProblemStructHelper.type();
}
}
