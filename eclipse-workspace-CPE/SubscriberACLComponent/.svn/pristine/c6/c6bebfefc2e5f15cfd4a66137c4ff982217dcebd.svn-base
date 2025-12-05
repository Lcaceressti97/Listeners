package hn.com.tigo.josm.subscriber.acl.component.entities;

/**
 * The class SubscriberACL contains the request for the driver call.
 *
 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
 * @version 1.0.0
 * @since 08/12/2016 09:00:00 AM
 */
public class SubscriberACLRequest {
	/** The entity. */
	private SubscriberACLListEntity entity;

	/** The action. */
	private Actions action;

	/**
	 * Gets the entity object to be used on request.
	 *
	 * @return the entity
	 */
	public final SubscriberACLListEntity getEntity() {
		return entity;
	}

	/**
	 * Sets the entity object to be used on request.
	 *
	 * @param entity the entity to set
	 */
	public final void setEntity(SubscriberACLListEntity entity) {
		this.entity = entity;
	}

	/**
	 * Gets the action enum object to be used on request.
	 *
	 * @return the action
	 */
	public final Actions getAction() {
		return action;
	}

	/**
	 * Sets the action enum object to be used on request.
	 *
	 * @param action the action to set
	 */
	public final void setAction(Actions action) {
		this.action = action;
	}

	/**
	 * The enum Actions contains the <Usage of this class> for SubscriberACLComponent project.
	 *
	 * @author Joseph Cooper <mailto:kcooper@hngsystems.com/>
	 * @version 1.0.0
	 * @since Dec 14, 2016
	 */
	public enum Actions{
		/** The add. */
		ADD ("ADD"),
		/** The remove. */
		REMOVE ("REMOVE"),
		/** The remove all. */
		REMOVE_ALL ("REMOVE_ALL"),
		/** The get. */
		GET ("GET"),
		/** The get all. */
		GET_ALL ("GET_ALL");

		/**
		 * Instantiates a new actions.
		 *
		 * @param action the action
		 */
		Actions(String action){
			System.out.print(action);
		}
	}
}
