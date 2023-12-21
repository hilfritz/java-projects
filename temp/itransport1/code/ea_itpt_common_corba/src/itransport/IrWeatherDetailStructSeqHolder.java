package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherDetailStructSeq
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherDetailStructSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.IrWeatherDetailStruct&gt IrWeatherDetailStructSeq;
 * </pre>
 */
public final class IrWeatherDetailStructSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.IrWeatherDetailStruct[] value;

public IrWeatherDetailStructSeqHolder () {
}

public IrWeatherDetailStructSeqHolder (final itransport.IrWeatherDetailStruct[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.IrWeatherDetailStructSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.IrWeatherDetailStructSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.IrWeatherDetailStructSeqHelper.type();
}
}
