package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::IntList
 * <li> <b>Repository Id</b> IDL:itransport/IntList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltlong&gt IntList;
 * </pre>
 */
public final class IntListHolder implements org.omg.CORBA.portable.Streamable {
public int[] value;

public IntListHolder () {
}

public IntListHolder (final int[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IntListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IntListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IntListHelper.type();
}
}
