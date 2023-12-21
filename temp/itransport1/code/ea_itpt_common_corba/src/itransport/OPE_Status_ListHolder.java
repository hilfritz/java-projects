package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OPE_Status_List
 * <li> <b>Repository Id</b> IDL:itransport/OPE_Status_List:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.OPE_Status&gt OPE_Status_List;
 * </pre>
 */
public final class OPE_Status_ListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.OPE_Status[] value;

public OPE_Status_ListHolder () {
}

public OPE_Status_ListHolder (final itransport.OPE_Status[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.OPE_Status_ListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.OPE_Status_ListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.OPE_Status_ListHelper.type();
}
}
