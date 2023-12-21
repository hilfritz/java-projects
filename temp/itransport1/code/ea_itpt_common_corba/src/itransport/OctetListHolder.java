package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::OctetList
 * <li> <b>Repository Id</b> IDL:itransport/OctetList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltoctet&gt OctetList;
 * </pre>
 */
public final class OctetListHolder implements org.omg.CORBA.portable.Streamable {
public byte[] value;

public OctetListHolder () {
}

public OctetListHolder (final byte[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.OctetListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.OctetListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.OctetListHelper.type();
}
}
