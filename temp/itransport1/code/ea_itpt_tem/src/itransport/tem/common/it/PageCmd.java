package itransport.tem.common.it;

/**
 * Pager Command.
 * <ul>
 * <li>sysID = "IT"</li>
 * <li>eqtCtrlType = "PAGE"</li>
 * </ul>
 */
public class PageCmd extends ActionIt {
	// private static final Log LOG = LogFactory.getLog(PageCmd.class);

	public PageCmd() {
		super("PAGE");
	}
}