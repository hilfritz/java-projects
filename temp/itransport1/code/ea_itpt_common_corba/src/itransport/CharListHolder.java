package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::CharList
 * <li> <b>Repository Id</b> IDL:itransport/CharList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltwchar&gt CharList;
 * </pre>
 */
public final class CharListHolder implements org.omg.CORBA.portable.Streamable {
public char[] value;

public CharListHolder () {
}

public CharListHolder (final char[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.CharListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.CharListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.CharListHelper.type();
}
}
