package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Config_VMS_Lib_Seq
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Config_VMS_Lib_Seq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.Eway_Config_VMS_Lib&gt Eway_Config_VMS_Lib_Seq;
 * </pre>
 */
public final class Eway_Config_VMS_Lib_SeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.Eway_Config_VMS_Lib[] value;

public Eway_Config_VMS_Lib_SeqHolder () {
}

public Eway_Config_VMS_Lib_SeqHolder (final itransport.Eway_Config_VMS_Lib[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.Eway_Config_VMS_Lib_SeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.Eway_Config_VMS_Lib_SeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.Eway_Config_VMS_Lib_SeqHelper.type();
}
}
