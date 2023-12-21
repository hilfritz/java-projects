package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FgVmsBitmapSeq
 * <li> <b>Repository Id</b> IDL:itransport/FgVmsBitmapSeq:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * typedef sequence&ltitransport.FgVmsBitmap&gt FgVmsBitmapSeq;
 * </pre>
 */
public final class FgVmsBitmapSeqHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FgVmsBitmap[] value;

public FgVmsBitmapSeqHolder () {
}

public FgVmsBitmapSeqHolder (final itransport.FgVmsBitmap[] _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FgVmsBitmapSeqHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FgVmsBitmapSeqHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FgVmsBitmapSeqHelper.type();
}
}
