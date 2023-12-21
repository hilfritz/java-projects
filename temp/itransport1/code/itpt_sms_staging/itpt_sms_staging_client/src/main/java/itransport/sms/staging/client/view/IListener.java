package itransport.sms.staging.client.view;

public interface IListener<T> {
	public void update(T updates);
}
