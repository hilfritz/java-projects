package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Struct_List
 * <li> <b>Repository Id</b> IDL:itransport/IP_Struct_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IP_Struct&gt IP_Struct_List;
 * </pre>
 */
public final class IP_Struct_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IP_Struct[] value;

public IP_Struct_ListHolder () {
}

public IP_Struct_ListHolder (final itransport.IP_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IP_Struct_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IP_Struct_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IP_Struct_ListHelper.type();
}
}
