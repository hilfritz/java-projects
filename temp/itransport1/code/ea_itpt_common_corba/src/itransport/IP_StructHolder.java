package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Struct
 * <li> <b>Repository Id</b> IDL:itransport/IP_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_Struct {
  ...
};
 * </pre>
 */
public final class IP_StructHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IP_Struct value;

public IP_StructHolder () {
}

public IP_StructHolder (final itransport.IP_Struct _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IP_StructHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IP_StructHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IP_StructHelper.type();
}
}
