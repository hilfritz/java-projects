package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AP_Struct_List
 * <li> <b>Repository Id</b> IDL:itransport/AP_Struct_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.AP_Struct&gt AP_Struct_List;
 * </pre>
 */
public final class AP_Struct_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.AP_Struct[] value;

public AP_Struct_ListHolder () {
}

public AP_Struct_ListHolder (final itransport.AP_Struct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.AP_Struct_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.AP_Struct_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.AP_Struct_ListHelper.type();
}
}
