/**
 * 
 */
package net.ccbluex.pluginloader.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.jar.JarEntry;
import java.util.jar.JarInputStream;

import net.ccbluex.pluginloader.plugin.Plugin;

/**
 * @author Izuna
 *
 */
public class LoaderUtils {

	@SuppressWarnings("unchecked")
	public static List<Class<Plugin>> extractClassesFromJAR(File jar, ClassLoader cl) throws IOException {
		List<Class<Plugin>> classes = new ArrayList<Class<Plugin>>();
		JarInputStream jaris = new JarInputStream(new FileInputStream(jar));
		JarEntry ent = null;
		while((ent = jaris.getNextJarEntry()) != null) {
			if(ent.getName().toLowerCase().endsWith(".class")) {
				try{
					Class<?> cls = cl.loadClass(ent.getName().substring(0, ent.getName().length() - 6).replace('/', '.'));
					if(isPlugin(cls))
						classes.add((Class<Plugin>) cls);
				}catch(ClassNotFoundException e) {
					e.printStackTrace();
				}
			}
		}
		jaris.close();
		return classes;
	}
	
	public static boolean isPlugin(Class<?> cls) {
		if(cls.getSuperclass().equals(Plugin.class))
			return true;
		return false;
	}
}