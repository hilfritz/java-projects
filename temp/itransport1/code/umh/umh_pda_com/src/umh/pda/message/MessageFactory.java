package umh.pda.message;

import java.util.Map;

import umh.constants.MessageType;
import umh.dao.vo.InterfaceVO;
import umh.pda.message.impl.FailureListMessage;
import umh.pda.message.impl.GenericMessage;
import umh.pda.message.impl.LoginMessage;
import umh.pda.message.impl.LogoutMessage;
import umh.pda.message.impl.PDAWoChangesMessage;
import umh.pda.message.impl.SearchWOMessage;
import umh.pda.message.impl.SessionExpiredMessage;
import umh.pda.message.impl.WODetailMessage;

public class MessageFactory 
{
	public static Message createMessage(int messageType)
	{
		return createMessage(messageType, null, null);
	}

	public static Message createMessage(int messageType, InterfaceVO messageVO, Map aliases)
	{
		if (MessageType.LOGINREQUEST == messageType ||
			MessageType.LOGINSUCCESS == messageType ||
			MessageType.LOGINFAIL == messageType)
		{
			return new LoginMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.LOGOUTREQUEST == messageType ||
				 MessageType.LOGOUTSUCCESS == messageType)
		{
			return new LogoutMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.SEARCHREQUEST == messageType ||
				 MessageType.SEARCHRESULT == messageType)
		{
			return new SearchWOMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.WOREQUEST == messageType ||
				 MessageType.CMWODETAILS == messageType ||
				 MessageType.PMWODETAILS == messageType)
		{
			return new WODetailMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.FILTERREQUEST == messageType || 
				 MessageType.FILTERRESULT == messageType)
		{
			return new FailureListMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.CMWOSUBMIT == messageType || 
				 MessageType.PMWOSUBMIT == messageType)
		{
			return new PDAWoChangesMessage(messageType, messageVO, aliases);
		}
		else if (MessageType.SESSIONTIMEOUT == messageType)
		{
			return new SessionExpiredMessage(messageType);
		}
		else if (MessageType.GENERIC == messageType || 
				 MessageType.SERVERNACK == messageType ||
				 MessageType.PDANACK == messageType ||
				 MessageType.SERVERACK == messageType)
		{
			return new GenericMessage(messageType);
		}

		return null;
	}
}
