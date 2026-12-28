//
//  ImageLoader.java
//  CMSGui
//

package ch.ethz.globis.cmserver.gui.images;

import javax.swing.ImageIcon;

/**
*	This class loads images from the package in which it is stored and returns them as ImageIcons.
*/
public class ImageLoader {
    
    public ImageLoader() {
    }

    /**
    *	Finds the Icon with the given name. If no Icon of that name exists, null is returned.
    *	To look for the Icon, the directory, where this class is stored, is scanned.
    */
    public ImageIcon getIcon(String filename) {
	java.net.URL resource = getClass().getResource(filename);
	if (resource==null) return null;
	return new ImageIcon(resource);
    }
}
