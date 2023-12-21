package itransport.oim.oie.iw;

import org.apache.log4j.Logger;

import itransport.oim.oie.corba.client.CorbaClientIWs;
import itransport.oim.oie.db.ope.DB_Messenger;
import itransport.utils.run.Runn;

public class MessageQueue implements Runnable {
	private static Logger log = Logger.getLogger(MessageQueue.class);

	private String[] _userList;
	private String _fromUser;
	private String _message;

	public MessageQueue(String[] userList, String fromUser, String message) {
		_userList = new String[userList.length];
		for (int i = 0; i < userList.length; ++i) {
			_userList[i] = userList[i];
		}
		_fromUser = fromUser;
		_message = message;

		Runn.run(this);
	}

	@Override
	public void run() {
		try {
			for (int i = 0; i < _userList.length; ++i) {
				UserProfile dest_profile = UserLogHandling.retrieveUserProfile(_userList[i]);
				if (dest_profile != null) {
					String iwId = dest_profile.getIwID();
					CorbaClientIWs.OC_Messenger_SendMessage(iwId, _fromUser, _message);
				} else {
					log.error("MessengerHandling.sendMessage(), failed to retrieve iwid for user " + _userList[i]);
				}
			}

			DB_Messenger.storeToDB(_userList, _fromUser, _message);
		} catch (Exception e) {
			log.error(e.getMessage(), e);
		}
	}

}
