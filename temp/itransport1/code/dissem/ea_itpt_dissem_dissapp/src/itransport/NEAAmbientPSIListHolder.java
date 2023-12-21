package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::NEAAmbientPSIList
 * <li> <b>Repository Id</b> IDL:itransport/NEAAmbientPSIList:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.structNEAAmbientPSI&gt NEAAmbientPSIList;
 * </pre>
 */
public final class NEAAmbientPSIListHolder implements org.omg.CORBA.portable.Streamable {
public itransport.structNEAAmbientPSI[] value;

public NEAAmbientPSIListHolder () {
}

public NEAAmbientPSIListHolder (final itransport.structNEAAmbientPSI[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.NEAAmbientPSIListHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.NEAAmbientPSIListHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.NEAAmbientPSIListHelper.type();
}
}
