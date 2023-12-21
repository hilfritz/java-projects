package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::LongList
 * <li> <b>Repository Id</b> IDL:itransport/LongList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltlong long&gt LongList;
 * </pre>
 */
public final class LongListHolder implements org.omg.CORBA.portable.Streamable {
public long[] value;

public LongListHolder () {
}

public LongListHolder (final long[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.LongListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.LongListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.LongListHelper.type();
}
}
