package process;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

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
@Table(name = "GLIDE_TECH_ALARM_DESC")
public class GlideTechDec {
	@Id
	@Column(name = "ALARM_CODE")
	private String alarmCode;
	@Column(name = "ALARM_DESC")
	private String alarmDesc;
	@Column(name = "ALARM_MNEMONIC")
	private String alarmMnemonic;
}
