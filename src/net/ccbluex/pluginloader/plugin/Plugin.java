/**
 * 
 */
package net.ccbluex.pluginloader.plugin;

/**
 * @author Izuna
 *
 */
public abstract class Plugin {
	
	public abstract void onLoad();
	public abstract void onEnable();
	public abstract void onDisable();
	
	public PluginInfo getPluginInfo() {
		return getClass().getAnnotation(PluginInfo.class);
	}
}