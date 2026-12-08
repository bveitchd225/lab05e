import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

import javax.imageio.ImageIO;

import java.io.File;
import java.io.IOException;

public class MainWindow extends JPanel implements ActionListener
{
  private Image background;
  private Timer clock;
  private int width = 600, height = 400;
  private Lab05E studentCode;

  public MainWindow() 
  {
    width = (int)(8 + Math.random() * 7) * 50;
    height = (int)(6 + Math.random() * 5) * 50;
    Dimension dim = new Dimension(width, height);
    super.setPreferredSize(dim);  
    super.setMinimumSize(dim); 

    clock = new Timer(50, this);
    clock.start();
    super.setBackground(java.awt.Color.black);
    studentCode = new Lab05E(width, height);
  }

  /*public void setBackground(String fileName)
  {
    try
    {
      background = ImageIO.read(new File(fileName));
      width = background.getWidth(this);
      height = background.getHeight(this);
      Dimension dim = new Dimension(width, height);
      super.setPreferredSize(dim);  
      super.setMinimumSize(dim);
    }
    catch (IOException ioe)
    {
      throw new Error("File not found");
    }
  }*/

  public int getWidth()
  {
    return width;
  }

  public int getHeight()
  {
    return height;
  }

  @Override
  public void paintComponent(Graphics g)
  {
    super.paintComponent(g);
    studentCode.drawScene(g);
  }


  @Override
  public void actionPerformed(ActionEvent ae)
  {
    studentCode.updateScene();
    super.repaint();
  }

  public static void main(String[] args)
  {
    JFrame.setDefaultLookAndFeelDecorated(true);
    java.awt.EventQueue.invokeLater(() -> {
      JFrame fr = new JFrame("Lab 05E");
      fr.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      fr.setLocation(10, 10);
      fr.setResizable(false);
      fr.setContentPane(new MainWindow());
      fr.pack();
      fr.setVisible(true);
    });
  }
}