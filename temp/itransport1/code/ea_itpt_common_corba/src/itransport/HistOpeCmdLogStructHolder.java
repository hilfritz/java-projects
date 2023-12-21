package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistOpeCmdLogStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistOpeCmdLogStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistOpeCmdLogStruct {
  ...
};
 * </pre>
 */
public final class HistOpeCmdLogStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.HistOpeCmdLogStruct value;

public HistOpeCmdLogStructHolder () {
}

public HistOpeCmdLogStructHolder (final itransport.HistOpeCmdLogStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.HistOpeCmdLogStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.HistOpeCmdLogStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.HistOpeCmdLogStructHelper.type();
}
}
