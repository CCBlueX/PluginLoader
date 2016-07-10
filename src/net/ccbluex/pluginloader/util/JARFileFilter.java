/**
 * 
 */
package net.ccbluex.pluginloader.util;

import java.io.File;
import java.io.FileFilter;

/**
 * @author Izuna
 *
 */
public class JARFileFilter implements FileFilter {

	/* (non-Javadoc)
	 * @see java.io.FileFilter#accept(java.io.File)
	 */
	@Override
	public boolean accept(File pathname) {
		return pathname.getName().toLowerCase().endsWith(".jar");
	}
}