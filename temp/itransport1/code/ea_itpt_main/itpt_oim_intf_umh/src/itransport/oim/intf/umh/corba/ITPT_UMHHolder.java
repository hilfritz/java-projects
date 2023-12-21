package itransport.oim.intf.umh.corba;


/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::ITPT_UMH
 * <li> <b>Repository Id</b> IDL:UMH/ITPT_UMH:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * interface ITPT_UMH {
  ...
};
 * </pre>
 */
public final class ITPT_UMHHolder implements org.omg.CORBA.portable.Streamable {
public itransport.oim.intf.umh.corba.ITPT_UMH value;

public ITPT_UMHHolder () {
}

public ITPT_UMHHolder (final itransport.oim.intf.umh.corba.ITPT_UMH _vis_value) {
  this.value = _vis_value;
}

@Override
public void _read (final org.omg.CORBA.portable.InputStream input) {
  value = itransport.oim.intf.umh.corba.ITPT_UMHHelper.read(input);
}

@Override
public void _write (final org.omg.CORBA.portable.OutputStream output) {
  itransport.oim.intf.umh.corba.ITPT_UMHHelper.write(output, value);
}

@Override
public org.omg.CORBA.TypeCode _type () {
  return itransport.oim.intf.umh.corba.ITPT_UMHHelper.type();
}
}
