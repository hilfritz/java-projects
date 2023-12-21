package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistEqpCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistEqpCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistEqpCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistEqpCmdLogStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistEqpCmdLogStruct value;

public HistEqpCmdLogStructHolder () {
}

public HistEqpCmdLogStructHolder (final itransport.HistEqpCmdLogStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistEqpCmdLogStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistEqpCmdLogStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistEqpCmdLogStructHelper.type();
}
}
