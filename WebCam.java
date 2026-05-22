import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.swing.*;
import java.awt.event.*; 
import javax.imageio.ImageIO;
import javax.swing.JFrame;
import com.github.sarxos.webcam.Webcam;
import com.github.sarxos.webcam.WebcamPanel;
import com.github.sarxos.webcam.WebcamResolution;
import com.github.sarxos.webcam.util.ImageUtils;

public class WebCam {
 
       
    public static void main(String[] args) throws IOException, Exception {
       captureWithPanel();
    }

    public static void captureWithPanel() throws IOException, Exception{
        Webcam webcam = Webcam.getDefault();
        webcam.setViewSize(WebcamResolution.VGA.getSize());

        WebcamPanel panel = new WebcamPanel(webcam);
        panel.setImageSizeDisplayed(true);

        JFrame window = new JFrame("Webcam");
		JButton button=new JButton("Click Here");  
		button.setBounds(50,100,100,30);

		  button.addActionListener(new ActionListener(){  
		public void actionPerformed(ActionEvent e) { 
			try{
			BufferedImage image = webcam.getImage();
			ImageIO.write(image, ImageUtils.FORMAT_JPG, new File("D:\\My Projects\\Practice\\WebCamImage.jpg"));
			button.setText("Captured");
			}catch(IOException ex){}
			finally{
				System.out.println("PICTURE IS CLICKED");
			}
    }
	
	});  

		panel.add(button);
        window.add(panel);
        window.setResizable(true);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.pack();
        window.setVisible(true);

}
}