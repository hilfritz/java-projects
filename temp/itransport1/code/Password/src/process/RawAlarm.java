package process;
import java.util.Date;

import javax.persistence.Entity;

//import HistGlideAlarm.HistGlideAlarmBuilder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RawAlarm {

	private long no;
	private long record;
	private String date;
	private String time;
	private String source;
	private long site;
	private String sign;
	private String event;
	private String mode;
	private String user;
	private String detail;
}
