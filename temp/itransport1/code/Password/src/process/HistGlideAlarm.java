package process;
import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.SecondaryTable;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class HistGlideAlarm {
	private String alarmId;
	private int zoneId;
	private long sourceId;
	private Date startTime;
	private Date ackTime;
	private Date endTime;
	private int alarmType;
	private int count;
	private String userId;
	private String userProf;
	private String iwId;
	private int workOrderPriority;
	private String reportedFailureClass;
	private String remarks;
	private String reportedBy;
}
