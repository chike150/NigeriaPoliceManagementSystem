
package ui;

import java.awt.Image;
import java.awt.Toolkit;

/**
 *
 * @author Martinz Luther
 */
public class Functions {
    
      public void setIcon() {
            setIconImage(Toolkit.getDefaultToolkit().getImage(getClass().getResource("img/Nig police.png")));
        }

    private void setIconImage(Image image) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
