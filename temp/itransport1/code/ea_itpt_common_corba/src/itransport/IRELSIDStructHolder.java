package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IRELSIDStruct
 * <li> <b>Repository Id</b> IDL:itransport/IRELSIDStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IRELSIDStruct {
  ...
};
 * </pre>
 */
public final class IRELSIDStructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IRELSIDStruct value;

public IRELSIDStructHolder () {
}

public IRELSIDStructHolder (final itransport.IRELSIDStruct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IRELSIDStructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IRELSIDStructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IRELSIDStructHelper.type();
}
}
