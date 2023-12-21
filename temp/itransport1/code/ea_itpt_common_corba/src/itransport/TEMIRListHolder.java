package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::TEMIRList
 * <li> <b>Repository Id</b> IDL:itransport/TEMIRList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structTEMIR&gt TEMIRList;
 * </pre>
 */
public final class TEMIRListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structTEMIR[] value;

public TEMIRListHolder () {
}

public TEMIRListHolder (final itransport.structTEMIR[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.TEMIRListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.TEMIRListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.TEMIRListHelper.type();
}
}
