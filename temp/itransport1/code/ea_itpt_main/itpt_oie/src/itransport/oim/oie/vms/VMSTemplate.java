package itransport.oim.oie.vms;

public class VMSTemplate {
	public int template_id;
	public String vms_type;
	public String template_desc;
	public int no_line_text;
	public int no_pic_id;
	public int main_picto_width;
	public int main_picto_height;
	public Boolean display;
	public String content;

	public VMSTemplate(int template_id, String vms_type, String template_desc, int no_line_text, int no_pic_id,
			int main_picto_width, int main_picto_height, Boolean display, String content) {
		this.template_id = template_id;
		this.vms_type = vms_type;
		this.template_desc = template_desc;
		this.no_line_text = no_line_text;
		this.no_pic_id = no_pic_id;
		this.main_picto_width = main_picto_width;
		this.main_picto_height = main_picto_height;
		this.display = display;
		this.content = content;
	}

	public int getNo_line_text() {
		return no_line_text;
	}

	public void setNo_line_text(int no_line_text) {
		this.no_line_text = no_line_text;
	}

	public int getNo_pic_id() {
		return no_pic_id;
	}

	public void setNo_pic_id(int no_pic_id) {
		this.no_pic_id = no_pic_id;
	}

	public String getTemplate_desc() {
		return template_desc;
	}

	public void setTemplate_desc(String template_desc) {
		this.template_desc = template_desc;
	}

	public int getTemplate_id() {
		return template_id;
	}

	public void setTemplate_id(int template_id) {
		this.template_id = template_id;
	}

	@Override
	public String toString() {
		return "template_id = " + template_id + ", vms_type = " + vms_type + ", template_desc = " + template_desc
				+ ", no_line_text = " + no_line_text + ", no_pic_id = " + no_pic_id;
	}

}
