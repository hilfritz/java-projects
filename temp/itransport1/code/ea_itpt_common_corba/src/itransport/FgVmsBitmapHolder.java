package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147.new/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::FgVmsBitmap
 * <li> <b>Repository Id</b> IDL:itransport/FgVmsBitmap:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FgVmsBitmap {
  ...
};
 * </pre>
 */
public final class FgVmsBitmapHolder implements org.omg.CORBA.portable.Streamable {
public itransport.FgVmsBitmap value;

public FgVmsBitmapHolder () {
}

public FgVmsBitmapHolder (final itransport.FgVmsBitmap _vis_value) {
  this.value = _vis_value;
}

public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.FgVmsBitmapHelper.read(input);
}

public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.FgVmsBitmapHelper.write(output, value);
}

public org.omg.CORBA.TypeCode _type () {
  return itransport.FgVmsBitmapHelper.type();
}
}
