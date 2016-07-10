/**
 * 
 */
package net.ccbluex.pluginloader;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLClassLoader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import net.ccbluex.pluginloader.exeptions.NoPluginInfoExeption;
import net.ccbluex.pluginloader.plugin.Plugin;
import net.ccbluex.pluginloader.util.JARFileFilter;
import net.ccbluex.pluginloader.util.LoaderUtils;

/**
 * @author Izuna
 *
 */
public class PluginLoader {
	
	private String prefix;
	private ArrayList<Plugin> plugins = new ArrayList<>();
	
	/**
	 * @param prefix
	 */
	public PluginLoader(String prefix) {
		setPrefix(prefix);
	}
	
	/**
	 * @param prefix the prefix to set
	 */
	public void setPrefix(String prefix) {
		this.prefix = prefix;
	}
	
	/**
	 * @return the prefix
	 */
	public String getPrefix() {
		return prefix;
	}
	
	/**
	 * @param name
	 * @return
	 */
	public Plugin getPlugin(String name) {
		for(Plugin plugin : plugins)
			if(plugin.getPluginInfo().name().equalsIgnoreCase(name))
				return plugin;
		return null;
	}
	
	/**
	 * @return the plugins
	 */
	public ArrayList<Plugin> getPlugins() {
		return plugins;
	}
	
	/**
	 * @param plugins the plugins to set
	 */
	public void setPlugins(ArrayList<Plugin> plugins) {
		this.plugins = plugins;
	}
	
	/**
	 * @param plugin
	 */
	public void registerPlugin(Plugin plugin) {
		plugins.add(plugin);
	}
	
	/**
	 * @param plugin
	 */
	public void unregisterPlugin(Plugin plugin) {
		plugins.remove(plugin);
	}
	
	/**
	 * @param path
	 * @throws InstantiationException
	 * @throws IllegalAccessException
	 * @throws IOException
	 * @throws NoPluginInfoExeption
	 */
	public void loadPlugins(String path) throws InstantiationException, IllegalAccessException, IOException, NoPluginInfoExeption {
		System.out.println("[" + getPrefix() + "] All plugins are loading.");
		File dir = new File(path);
		
		List<File> files = Arrays.asList(dir.listFiles(new JARFileFilter()));
		if(files.isEmpty())
			return;
		
		for(File file : files)
			loadPlugin(file.getPath());
		System.out.println("[" + getPrefix() + "] All plugins were loaded.");
	}
	
	@SuppressWarnings("resource")
	/**
	 * @param path
	 * @throws IOException
	 * @throws InstantiationException
	 * @throws IllegalAccessException
	 * @throws NoPluginInfoExeption
	 */
	public void loadPlugin(String path) throws IOException, InstantiationException, IllegalAccessException, NoPluginInfoExeption {
		File file = new File(path);
		ClassLoader loader = new URLClassLoader(new URL[]{file.toURI().toURL()});
		for(Class<Plugin> plug : LoaderUtils.extractClassesFromJAR(file, loader)) {
			Plugin plugin = plug.newInstance();
			if(plugin.getPluginInfo() == null)
				throw new NoPluginInfoExeption("The plugin class " + plug.getSimpleName() + " have no PluginInfo Annotation!");
			registerPlugin(plugin);
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " is loading.");
			plugin.onLoad();
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " was loaded.");
		}
	}
	
	/**
	 * 
	 */
	public void enablePlugins() {
		for(Plugin plugin : plugins) {
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " is activated.");
			plugin.onEnable();
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " was activated.");
		}
	}
	
	/**
	 * 
	 */
	public void disablePlugins() {
		for(Plugin plugin : plugins) {
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " is deactivated.");
			plugin.onDisable();
			System.out.println("[" + getPrefix() + "] " + plugin.getPluginInfo().name() + " v" + plugin.getPluginInfo().version() + " was deactivated.");
		}
	}
}