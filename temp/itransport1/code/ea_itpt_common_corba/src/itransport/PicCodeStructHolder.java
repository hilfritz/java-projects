package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PicCodeStruct
 * <li> <b>Repository Id</b> IDL:itransport/PicCodeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PicCodeStruct {
  ...
};
 * </pre>
 */
public final class PicCodeStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.PicCodeStruct value;

public PicCodeStructHolder () {
}

public PicCodeStructHolder (final itransport.PicCodeStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PicCodeStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PicCodeStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PicCodeStructHelper.type();
}
}
