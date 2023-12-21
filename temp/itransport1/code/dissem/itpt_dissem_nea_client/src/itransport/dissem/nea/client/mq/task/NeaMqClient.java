package itransport.dissem.nea.client.mq.task;

import itransport.dissem.nea.client.util.Configs;
import itransport.dissem.nea.client.util.NEAIntfConstant;
import itransport.utils.run.Sched.SchedJob;

import java.io.FileInputStream;
import java.security.KeyStore;

import javax.jms.Connection;
import javax.jms.ExceptionListener;
import javax.jms.JMSException;
import javax.jms.Message;
import javax.jms.MessageListener;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.jms.TopicSubscriber;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManagerFactory;
import org.apache.log4j.Logger;

import com.ibm.mq.jms.MQTopicConnectionFactory;
import com.ibm.msg.client.wmq.WMQConstants;

public abstract class NeaMqClient extends SchedJob
		implements
			MessageListener,
			ExceptionListener {
	protected Logger log = Logger.getLogger(this.getClass());
	private String keystoreLocation;
	private String hostName;
	private int port;
	private String channel;
	private String queueManager;
	private String topicName;
	private String subscriptionName;

	private MQTopicConnectionFactory factory = null;
	private KeyStore ks = null;
	private KeyStore trustStore = null;
	private TrustManagerFactory trustManagerFactory = null;
	private KeyManagerFactory keyManagerFactory = null;
	private SSLContext sslContext = null;
	private SSLSocketFactory sslSocketFactory = null;
	private Connection connection = null;
	private Session session = null;
	private TopicSubscriber consumer = null;
	private boolean connectException = false;

	protected abstract String getTopic() throws IllegalArgumentException;
	protected abstract String getSubscriptionName()
			throws IllegalArgumentException;
	protected abstract void processData(String msg) throws Exception;

	@Override
	public void onMessage(Message message) {
		log.info("Received Messages from NEA. onMessage(Message message) Started");
		try {
			if (message instanceof TextMessage) {
				log.info("NEA_MQ: MQ message received");
				String text = ((TextMessage) message).getText();
				processData(text);
			} else {
				log.warn("NEA_MQ: MQ message was not a TextMessage");
			}
		} catch (Exception ex) {
			log.error("Error when processing NEA MQ Messages", ex);
		}
		log.info("Received Messages from NEA. onMessage(Message message) Ended");
	}

	@Override
	public void onException(JMSException arg0) {
		log.error("Connection Exception Detected..", arg0);
		connectException = true;
	}

	@Override
	public void exec() {
		log.info("Periodic exec() Started.");
		ensureConnection();
		log.info("Periodic exec() Ended.");
	}

	private void readConfig() throws Exception {
		log.info("readConfig() Started.");
		String keystoreLocation = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_KEYSTORE_DIR);
		if (keystoreLocation == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_KEYSTORE_DIR
							+ " is not congifured.");
		}

		String hostName = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_HOST_NAME);
		if (hostName == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_HOST_NAME
							+ " is not congifured.");
		}

		String strPort = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_PORT);
		if (strPort == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_PORT
							+ " is not congifured.");
		}
		int port = Integer.valueOf(strPort);

		String channel = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_CHANNEL);
		if (channel == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_CHANNEL
							+ " is not congifured.");
		}

		String queueManager = Configs
				.getStringProperty(NEAIntfConstant.CONST_KEY_NEA_MQ_QUEUEMANAGER);
		if (queueManager == null) {
			throw new IllegalArgumentException(
					NEAIntfConstant.CONST_KEY_NEA_MQ_QUEUEMANAGER
							+ " is not congifured.");
		}

		String topicName = getTopic();
		String subscriptionName = getSubscriptionName();

		this.setKeystoreLocation(keystoreLocation);
		this.setHostName(hostName);
		this.setPort(port);
		this.setChannel(channel);
		this.setQueueManager(queueManager);
		this.setTopicName(topicName);
		this.setSubscriptionName(subscriptionName);
		log.info("readConfig() Ended.");
	}

	private boolean ensureConnection() {
		boolean notInitialized = factory == null || ks == null
				|| trustStore == null || trustManagerFactory == null
				|| keyManagerFactory == null || sslContext == null
				|| sslSocketFactory == null || connection == null
				|| session == null || consumer == null;

		if (notInitialized || connectException) {
			try {
				if (notInitialized) {
					log.info("Channel connection is not initialized!");
					if (factory == null) {
						log.info("factory is null!");
					} 
					if (ks == null){
						log.info("ks is null!");
					} 
					if (trustStore == null){
						log.info("trustStore is null!");
					} 
					if (trustManagerFactory == null){
						log.info("trustManagerFactory is null!");
					} 
					if (keyManagerFactory == null){
						log.info("keyManagerFactory is null!");
					} 
					if (sslContext == null){
						log.info("sslContext is null!");
					} 
					if (sslSocketFactory == null){
						log.info("sslSocketFactory is null!");
					} 
					if (connection == null){
						log.info("connection is null!");
					} 
					if (session == null){
						log.info("session is null!");
					} 
					if (consumer == null){
						log.info("consumer is null!");
					}
				} else {
					log.info("Connection exception is on!");
				}
				
				readConfig();
				disconnect();

				log.info("NEA_MQ: Starting Connection...");
				factory = new MQTopicConnectionFactory();

				ks = KeyStore.getInstance("JKS");
				ks.load(new FileInputStream(this.keystoreLocation),
						"changeit".toCharArray());

				trustStore = KeyStore.getInstance("JKS");
				trustStore.load(new FileInputStream(this.keystoreLocation),
						null);

				trustManagerFactory = TrustManagerFactory
						.getInstance(TrustManagerFactory.getDefaultAlgorithm());
				keyManagerFactory = KeyManagerFactory
						.getInstance(KeyManagerFactory.getDefaultAlgorithm());

				trustManagerFactory.init(trustStore);
				keyManagerFactory.init(ks, "changeit".toCharArray());

				sslContext = SSLContext.getInstance("TLS");
				sslContext.init(keyManagerFactory.getKeyManagers(),
						trustManagerFactory.getTrustManagers(), null);

				sslSocketFactory = sslContext.getSocketFactory();

				factory.setClientReconnectOptions(WMQConstants.WMQ_CLIENT_RECONNECT_Q_MGR);
				factory.setSSLSocketFactory(sslSocketFactory);
				factory.setTransportType(WMQConstants.WMQ_CM_CLIENT);
				factory.setQueueManager(this.queueManager);
				factory.setHostName(this.hostName);
				factory.setChannel(this.channel);
				factory.setPort(this.port);
				//factory.setSSLCipherSuite("SSL_RSA_WITH_NULL_MD5");
				factory.setSSLCipherSuite("SSL_RSA_WITH_AES_128_CBC_SHA256");
				factory.setClientID(this.channel);

				connection = factory.createConnection();
				connection.start();

				session = connection.createSession(false,
						Session.AUTO_ACKNOWLEDGE);
				consumer = session.createDurableSubscriber(
						session.createTopic(this.topicName),
						this.subscriptionName, null, true);
				consumer.setMessageListener(this);
				connection.setExceptionListener(this);

				log.info("NEA_MQ: JMS SSL client connection is connected for "
						+ this.subscriptionName);
				
				// Set connectException to be false after reconnection
				log.info("Connection Exception Removed..");
				setConnectException(false);
			} catch (Exception ex) {
				log.error("Error encountered when connecting NEA_MQ: ", ex);
				return false;
			}
		}
		return true;
	}

	private void disconnect() {
		log.info("Disconnecting NEA MQ Client Started.");
		if (consumer != null) {
			try {
				log.info("Closing consumer...");
				consumer.close();
			} catch (Exception e) {
				log.error("Error when closing Consumer..", e);
			} finally {
				consumer = null;
				log.info("consumer is set to null");
			}
		}
		if (session != null) {
			try {
				log.info("Closing session...");
				session.close();
			} catch (Exception e) {
				log.error("Error when closing connection..", e);
			} finally {
				session = null;
				log.info("session is set to null");
			}
		}
		if (connection != null) {
			try {
				log.info("Closing connection...");
				connection.close();
			} catch (Exception e) {
				log.error("Error when closing Connection..", e);
			} finally {
				connection = null;
				log.info("connection is set to null");
			}
		}
		if (sslSocketFactory != null) {
			log.info("Closing sslSocketFactory...");
			sslSocketFactory = null;
			log.info("sslSocketFactory is set to null");
		}
		if (sslContext != null) {
			log.info("Closing sslContext...");
			sslContext = null;
			log.info("sslContext is set to null");
		}
		if (keyManagerFactory != null) {
			log.info("Closing keyManagerFactory...");
			keyManagerFactory = null;
			log.info("keyManagerFactory is set to null");
		}
		if (trustManagerFactory != null) {
			log.info("Closing trustManagerFactory...");
			trustManagerFactory = null;
			log.info("trustManagerFactory is set to null");
		}
		if (trustStore != null) {
			log.info("Closing trustStore...");
			trustStore = null;
			log.info("trustStore is set to null");
		}
		if (ks != null) {
			log.info("Closing ks...");
			ks = null;
			log.info("ks is set to null");
		}
		if (factory != null) {
			log.info("Closing factory...");
			factory = null;
			log.info("factory is set to null");
		}
		log.info("Disconnecting NEA MQ Client Ended.");
	}

	protected void setKeystoreLocation(String keystoreLocation) {
		this.keystoreLocation = keystoreLocation;
	}

	protected void setHostName(String hostName) {
		this.hostName = hostName;
	}

	protected void setPort(int port) {
		this.port = port;
	}

	protected void setChannel(String channel) {
		this.channel = channel;
	}

	protected void setQueueManager(String queueManager) {
		this.queueManager = queueManager;
	}

	protected void setTopicName(String topicName) {
		this.topicName = topicName;
	}

	protected void setSubscriptionName(String subscriptionName) {
		this.subscriptionName = subscriptionName;
	}

	protected void setFactory(MQTopicConnectionFactory factory) {
		this.factory = factory;
	}

	protected void setKs(KeyStore ks) {
		this.ks = ks;
	}

	protected void setTrustStore(KeyStore trustStore) {
		this.trustStore = trustStore;
	}

	protected void setTrustManagerFactory(
			TrustManagerFactory trustManagerFactory) {
		this.trustManagerFactory = trustManagerFactory;
	}

	protected void setKeyManagerFactory(KeyManagerFactory keyManagerFactory) {
		this.keyManagerFactory = keyManagerFactory;
	}

	protected void setSslContext(SSLContext sslContext) {
		this.sslContext = sslContext;
	}

	protected void setSslSocketFactory(SSLSocketFactory sslSocketFactory) {
		this.sslSocketFactory = sslSocketFactory;
	}

	protected void setConnection(Connection connection) {
		this.connection = connection;
	}

	protected void setSession(Session session) {
		this.session = session;
	}

	protected void setConsumer(TopicSubscriber consumer) {
		this.consumer = consumer;
	}

	protected void setConnectException(boolean connectException) {
		this.connectException = connectException;
	}
}
