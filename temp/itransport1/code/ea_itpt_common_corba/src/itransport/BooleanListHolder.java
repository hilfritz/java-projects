package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::BooleanList
 * <li> <b>Repository Id</b> IDL:itransport/BooleanList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltboolean&gt BooleanList;
 * </pre>
 */
public final class BooleanListHolder implements org.omg.CORBA.portable.Streamable {
public boolean[] value;

public BooleanListHolder () {
}

public BooleanListHolder (final boolean[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.BooleanListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.BooleanListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.BooleanListHelper.type();
}
}
