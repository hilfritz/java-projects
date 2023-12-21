// Decompiled by DJ v3.10.10.93 Copyright 2007 Atanas Neshkov  Date: 8/16/2010 10:30:25 AM
// Home Page: http://members.fortunecity.com/neshkov/dj.html  http://www.neshkov.com/dj.html - Check often for new version!
// Decompiler options: packimports(3) fieldsfirst 
// Source File Name:   structIFMIRHelper.java

package itransport;

import com.inprise.vbroker.CORBA.Any;
import org.omg.CORBA.ORB;
import org.omg.CORBA.StructMember;
import org.omg.CORBA.TCKind;
import org.omg.CORBA.TypeCode;
import org.omg.CORBA.portable.InputStream;
import org.omg.CORBA.portable.OutputStream;

// Referenced classes of package itransport:
//            structIFMIR, structIFMIRHolder

public final class structIFMIRHelper
{

    private static boolean _inited = false;
    private static boolean _initing = false;
    private static TypeCode _type;
    private static boolean _initializing;

    public structIFMIRHelper()
    {
    }

    private static ORB _orb()
    {
        return ORB.init();
    }

    public static structIFMIR read(InputStream _input)
    {
        structIFMIR _result = new structIFMIR();
        _result.id = _input.read_long();
        _result.type = _input.read_octet();
        _result.sdt_date = _input.read_longlong();
        _result.edt_date = _input.read_longlong();
        _result.dir = _input.read_octet();
        _result.road_name = _input.read_string();
        _result.up_point = _input.read_float();
        _result.dn_point = _input.read_float();
        _result.up_node_id = _input.read_long();
        _result.dn_node_id = _input.read_long();
        _result.up_site_id = _input.read_long();
        _result.dn_site_id = _input.read_long();
        _result.loc_type = _input.read_octet();
        _result.loc_code = _input.read_octet();
        _result.loc_detail = _input.read_string();
        _result.veri_state = _input.read_octet();
        _result.lane_blockage = _input.read_string();
        _result.cause = _input.read_long();
        _result.congt_status = _input.read_boolean();
        _result.congt_sdt_date = _input.read_longlong();
        _result.congt_edt_date = _input.read_longlong();
        _result.q_end_point = _input.read_float();
        _result.time_of_removal = _input.read_longlong();
        _result.type_detail = _input.read_octet();
        return _result;
    }

    public static void write(OutputStream _output, structIFMIR _vis_value)
    {
        _output.write_long(_vis_value.id);
        _output.write_octet(_vis_value.type);
        _output.write_longlong(_vis_value.sdt_date);
        _output.write_longlong(_vis_value.edt_date);
        _output.write_octet(_vis_value.dir);
        _output.write_string(_vis_value.road_name);
        _output.write_float(_vis_value.up_point);
        _output.write_float(_vis_value.dn_point);
        _output.write_long(_vis_value.up_node_id);
        _output.write_long(_vis_value.dn_node_id);
        _output.write_long(_vis_value.up_site_id);
        _output.write_long(_vis_value.dn_site_id);
        _output.write_octet(_vis_value.loc_type);
        _output.write_octet(_vis_value.loc_code);
        _output.write_string(_vis_value.loc_detail);
        _output.write_octet(_vis_value.veri_state);
        _output.write_string(_vis_value.lane_blockage);
        _output.write_long(_vis_value.cause);
        _output.write_boolean(_vis_value.congt_status);
        _output.write_longlong(_vis_value.congt_sdt_date);
        _output.write_longlong(_vis_value.congt_edt_date);
        _output.write_float(_vis_value.q_end_point);
        _output.write_longlong(_vis_value.time_of_removal);
        _output.write_octet(_vis_value.type_detail);
    }

    public static void insert(org.omg.CORBA.Any any, structIFMIR _vis_value)
    {
        any.insert_Streamable(new structIFMIRHolder(_vis_value));
    }

    public static structIFMIR extract(org.omg.CORBA.Any any)
    {
        structIFMIR _vis_value;
        if(any instanceof Any)
        {
            structIFMIRHolder _vis_holder = new structIFMIRHolder();
            ((Any)any).extract_Streamable(_vis_holder);
            _vis_value = _vis_holder.value;
        } else
        {
            _vis_value = read(any.create_input_stream());
        }
        return _vis_value;
    }

    public static TypeCode type()
    {
        if(_type == null)
            synchronized(org.omg.CORBA.TypeCode.class)
            {
                if(_type == null)
                {
                    if(_initializing)
                    {
                        TypeCode typecode = _orb().create_recursive_tc(id());
                        return typecode;
                    }
                    _initializing = true;
                    StructMember members[] = new StructMember[24];
                    members[0] = new StructMember("id", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[1] = new StructMember("type", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    members[2] = new StructMember("sdt_date", _orb().get_primitive_tc(TCKind.tk_longlong), null);
                    members[3] = new StructMember("edt_date", _orb().get_primitive_tc(TCKind.tk_longlong), null);
                    members[4] = new StructMember("dir", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    members[5] = new StructMember("road_name", _orb().get_primitive_tc(TCKind.tk_string), null);
                    members[6] = new StructMember("up_point", _orb().get_primitive_tc(TCKind.tk_float), null);
                    members[7] = new StructMember("dn_point", _orb().get_primitive_tc(TCKind.tk_float), null);
                    members[8] = new StructMember("up_node_id", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[9] = new StructMember("dn_node_id", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[10] = new StructMember("up_site_id", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[11] = new StructMember("dn_site_id", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[12] = new StructMember("loc_type", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    members[13] = new StructMember("loc_code", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    members[14] = new StructMember("loc_detail", _orb().get_primitive_tc(TCKind.tk_string), null);
                    members[15] = new StructMember("veri_state", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    members[16] = new StructMember("lane_blockage", _orb().get_primitive_tc(TCKind.tk_string), null);
                    members[17] = new StructMember("cause", _orb().get_primitive_tc(TCKind.tk_long), null);
                    members[18] = new StructMember("congt_status", _orb().get_primitive_tc(TCKind.tk_boolean), null);
                    members[19] = new StructMember("congt_sdt_date", _orb().get_primitive_tc(TCKind.tk_longlong), null);
                    members[20] = new StructMember("congt_edt_date", _orb().get_primitive_tc(TCKind.tk_longlong), null);
                    members[21] = new StructMember("q_end_point", _orb().get_primitive_tc(TCKind.tk_float), null);
                    members[22] = new StructMember("time_of_removal", _orb().get_primitive_tc(TCKind.tk_longlong), null);
                    members[23] = new StructMember("type_detail", _orb().get_primitive_tc(TCKind.tk_octet), null);
                    _type = _orb().create_struct_tc(id(), "structIFMIR", members);
                    _initializing = false;
                }
            }
        return _type;
    }

    public static String id()
    {
        return "IDL:itransport/structIFMIR:1.0";
    }

}