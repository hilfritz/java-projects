package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::PartialIRList
 * <li> <b>Repository Id</b> IDL:itransport/PartialIRList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structPartialIR&gt PartialIRList;
 * </pre>
 */
public final class PartialIRListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structPartialIR[] value;

public PartialIRListHolder () {
}

public PartialIRListHolder (final itransport.structPartialIR[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.PartialIRListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.PartialIRListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.PartialIRListHelper.type();
}
}
