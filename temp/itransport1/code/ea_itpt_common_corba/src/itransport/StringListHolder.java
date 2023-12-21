package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::StringList
 * <li> <b>Repository Id</b> IDL:itransport/StringList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltstring&gt StringList;
 * </pre>
 */
public final class StringListHolder implements org.omg.CORBA.portable.Streamable {
public java.lang.String[] value;

public StringListHolder () {
}

public StringListHolder (final java.lang.String[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.StringListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.StringListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.StringListHelper.type();
}
}
