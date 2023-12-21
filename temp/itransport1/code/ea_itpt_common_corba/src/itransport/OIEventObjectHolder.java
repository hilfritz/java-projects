package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::OIEventObject
 * <li> <b>Repository Id</b> IDL:itransport/OIEventObject:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct OIEventObject {
  ...
};
 * </pre>
 */
public final class OIEventObjectHolder implements org.omg.CORBA.portable.Streamable {
public itransport.OIEventObject value;

public OIEventObjectHolder () {
}

public OIEventObjectHolder (final itransport.OIEventObject _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.OIEventObjectHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.OIEventObjectHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.OIEventObjectHelper.type();
}
}
