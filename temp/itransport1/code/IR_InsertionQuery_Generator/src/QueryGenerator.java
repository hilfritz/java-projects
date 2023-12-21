import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Date;


public class QueryGenerator {

	/*
	  	IR ID =100005095
		TYPE =1
		START TIME =1377591456000
		END TIME =0
		DIR =1
		ROAD NAME =FARRER ROAD
		UP PT KM =17.82
		DN PT KM =17.82
		UP NODE ID =703029282
		UP SITE ID =0
		DN NODE ID =703029176
		DN SITE ID =0
		LOC TYPE =3
		LOC CODE =5
		LOC DETAIL =eaexi_sspholland1
		VERI STATE =1
		LANE BLOCKAGE =99999999992
		CONGT STATUS = 0
		Q END PT =-99.0
		CONGT START TIME =0
		CONGT END TIME =0
		WRECKAGE REMOVAL TIME =0
		LINK IR ID =-1
		TYPE DETAIL =7
		DISPLAY LINK IR ID =-1
		NB OF VEH =0
		IMPORTANT =1
	 */
	private static int _ir_id;
	private static int _type;
	private static Date _start_time;
	private static int _dir;
	private static String _road_name;
	private static float _up_point;
	private static float _dn_point;
	private static int _up_node_id;
	private static int _up_site_id;
	private static int _dn_node_id;
	private static int _dn_site_id;
	private static int _loc_type;
	private static int _loc_code;
	private static String _loc_detail;
	private static int _veri_state;
	private static String _lane_brockage;
	private static int _cong_status;
	private static float _cong_end_pt;
	private static int _link_ir_id;
	private static int _type_detail;
	private static int _display_link_ir_id;
	private static int _nb_of_veh;
	private static int _important;
	
	public static void main(String[] args) {
		try{
			BufferedReader br = 
	                      new BufferedReader(new InputStreamReader(System.in));
	 
			String input, temp;
			SimpleDateFormat formatter = new SimpleDateFormat("yyyy MM dd");
			NumberFormat No_Decimal_formatter = new DecimalFormat("#0");
			NumberFormat One_Decimal_formatter = new DecimalFormat("#0.0");
			NumberFormat Two_Decimal_formatter = new DecimalFormat("#0.00");
			StringBuffer SqlQuery = new StringBuffer();
			
			System.out.print("Please key in input(\"exit\" to generate output):\n");
	 
			while((input=br.readLine())!=null){
				SqlQuery.append("--"+input+"\n");
				
				temp = input.replaceAll("[A-Za-z =]", "");
				if(input.startsWith("IR ID"))
				{
					_ir_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("TYPE ="))
				{
					_type = Integer.parseInt(temp);
				}
				else if(input.startsWith("DIR"))
				{
					_dir = Integer.parseInt(temp);
				}
				else if(input.startsWith("ROAD NAME"))
				{
					_road_name = input.replace("ROAD NAME =", "");
				}
				else if(input.startsWith("UP PT KM"))
				{
					_up_point = Float.parseFloat(temp);
				}
				else if(input.startsWith("DN PT KM"))
				{
					_dn_point = Float.parseFloat(temp);
				}
				else if(input.startsWith("UP NODE ID"))
				{
					_up_node_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("UP SITE ID"))
				{
					_up_site_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("DN NODE ID"))
				{
					_dn_node_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("DN SITE ID"))
				{
					_dn_site_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("LOC TYPE"))
				{
					_loc_type = Integer.parseInt(temp);
				}
				else if(input.startsWith("LOC CODE"))
				{
					_loc_code = Integer.parseInt(temp);
				}
				else if(input.startsWith("LOC DETAIL"))
				{
					_loc_detail = input.replace("LOC DETAIL =", "");
				}
				else if(input.startsWith("VERI STATE"))
				{
					_veri_state = Integer.parseInt(temp);
				}
				else if(input.startsWith("LANE BLOCKAGE"))
				{
					_lane_brockage = temp;
				}
				else if(input.startsWith("CONGT STATUS"))
				{
					_cong_status = Integer.parseInt(temp);
				}
				else if(input.startsWith("Q END PT"))
				{
					_cong_end_pt = Float.parseFloat(temp);
				}
				else if(input.startsWith("LINK IR ID"))
				{
					_link_ir_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("TYPE DETAIL"))
				{
					_type_detail = Integer.parseInt(temp);
				}
				else if(input.startsWith("DISPLAY LINK IR ID"))
				{
					_display_link_ir_id = Integer.parseInt(temp);
				}
				else if(input.startsWith("NB OF VEH"))
				{
					_nb_of_veh = Integer.parseInt(temp);
				}
				else if(input.startsWith("IMPORTANT"))
				{
					_important = Integer.parseInt(temp);
				}
				else if(input.startsWith("exit"))
				{
					_start_time = new Date();
					break;
				}
			}
			
			System.out.print("\n");
			SqlQuery.append("\n");
			
			/*insert into tem_event_test
			(ir_id, type, start_date, dir, road_name, 
			up_point, dn_point, up_node_id, up_site_id, dn_node_id,
			dn_site_id, loc_type, loc_code, loc_detail, veri_state, 
			lane_blockage, congt_status, congt_end_point, link_ir_id, type_detail, 
			display_ir_id, nb_of_veh, important)
			values
			(1005095, 1 , '2014 03 12', 1, 'FARRER ROAD', 
			17.82, 17.82, 703029282, 0, 703029176,
			0, 3, 5, 'eaexi_sspholland1', 1, 
			99999999992, 0, -99.0, -1, 7, 
			-1, 0, 1);*/
			
			SqlQuery.append("ALTER SESSION SET NLS_DATE_FORMAT = 'YYYY MM DD';\n");
			SqlQuery.append("insert into tem_event_test (\n");
				SqlQuery.append("ir_id, ");
				SqlQuery.append("type, ");
				SqlQuery.append("start_date, ");
				SqlQuery.append("dir, ");
				SqlQuery.append("road_name, \n");
				SqlQuery.append("up_point, ");
				SqlQuery.append("dn_point, ");
				SqlQuery.append("up_node_id, ");
				SqlQuery.append("up_site_id, ");
				SqlQuery.append("dn_node_id, \n");
				SqlQuery.append("dn_site_id, ");
				SqlQuery.append("loc_type, ");
				SqlQuery.append("loc_code, ");
				SqlQuery.append("loc_detail, ");
				SqlQuery.append("veri_state, \n");
				SqlQuery.append("lane_blockage, ");
				SqlQuery.append("congt_status, ");
				SqlQuery.append("congt_end_point, ");
				SqlQuery.append("link_ir_id, ");
				SqlQuery.append("type_detail, \n");
				SqlQuery.append("display_ir_id, ");
				SqlQuery.append("nb_of_veh, ");
				SqlQuery.append("important\n");
			SqlQuery.append(") values(\n");
				SqlQuery.append( _ir_id + ", ");
				SqlQuery.append( _type + ", ");
				SqlQuery.append( "\'" + formatter.format(_start_time) + "\', ");
				SqlQuery.append( _dir + ", ");
				SqlQuery.append( "\'"+ _road_name + "', \n");
				SqlQuery.append( Two_Decimal_formatter.format(_up_point) + ", ");
				SqlQuery.append( Two_Decimal_formatter.format(_dn_point) + ", ");
				SqlQuery.append( _up_node_id + ", ");
				SqlQuery.append( _up_site_id + ", ");
				SqlQuery.append( _dn_node_id + ", \n");
				SqlQuery.append( _dn_site_id + ", ");
				SqlQuery.append( _loc_type + ", ");
				SqlQuery.append( _loc_code + ", ");
				SqlQuery.append( "\'" + _loc_detail + "', ");
				SqlQuery.append( _veri_state + ", \n");
				SqlQuery.append( _lane_brockage + ", ");
				SqlQuery.append( _cong_status + ", ");
				SqlQuery.append( One_Decimal_formatter.format(_cong_end_pt) + ", ");
				SqlQuery.append( _link_ir_id + ", ");
				SqlQuery.append( _type_detail + ", \n");
				SqlQuery.append( _display_link_ir_id + ", ");
				SqlQuery.append( _nb_of_veh + ", ");
				SqlQuery.append( _important + "\n");
			SqlQuery.append(");\n\n");
			
			/*select * from tem_event_test where ir_id=587659;
			commit comment 'Insert Test Case for 587659.';*/
			SqlQuery.append("commit comment 'Insert Test Case for "+_ir_id+".';\n");
			SqlQuery.append("select * from tem_event_test where ir_id="+_ir_id+";");
			temp = SqlQuery.toString();
			
			System.out.println("Sql Query:");
			System.out.print(SqlQuery.toString());
		}catch(IOException io){
			io.printStackTrace();
		}	
	}

}
