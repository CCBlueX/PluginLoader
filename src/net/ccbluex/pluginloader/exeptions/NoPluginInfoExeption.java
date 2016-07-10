/**
 * 
 */
package net.ccbluex.pluginloader.exeptions;

/**
 * @author Izuna
 *
 */
public class NoPluginInfoExeption extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	String message;
	
	/**
	 * @param message
	 */
	public NoPluginInfoExeption(String message) {
		this.message = message;
	}

	/* (non-Javadoc)
	 * @see java.lang.Throwable#getMessage()
	 */
	@Override
	public String getMessage() {
		return message;
	}
}