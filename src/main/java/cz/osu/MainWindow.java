package cz.osu;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class MainWindow extends JPanel {

    private ImagePanel imagePanel;
    private JLabel infoLabel;

    private V_RAM vram;

    public MainWindow(){

        initialize();
        vram = new V_RAM(100, 100);
        Point2D p0 = new Point2D(10, 10);
        Point2D p1 = new Point2D(90, 10);
        Point2D p2 = new Point2D(10, 90);
        Point2D p3 = new Point2D(90, 90);
        BezierCurve bc = new BezierCurve(p0, p1, p2, p3);
        for (int i = 0; i <= 100; i++) {
            double t = (double) i / 99;
            Point2D point = bc.getPoint(t);
            vram.setPixel(Color.RED.getRGB(), (int) point.X, (int) point.Y);
        }

        imagePanel.setImage(vram.getImage());
    }

    static void main() {

        new MainWindow();
    }

    private void initialize(){

        setLayout(null);
        setFocusable(true);
        requestFocusInWindow();

        imagePanel = new ImagePanel();
        imagePanel.setBounds(10,60, 970, 600);
        this.add(imagePanel);

        //open image
        JButton button = new JButton();
        button.setBounds(150,10,120,30);
        button.setText("Load Image");

        button.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                openImage();
            }
        });
        this.add(button);

        //save image as PNG
        JButton button4 = new JButton();
        button4.setBounds(10,10,120,30);
        button4.setText("Save as PNG");
        button4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveImageAsPNG();
            }
        });
        this.add(button4);

        //negative filter
        JButton btnNegative = new JButton();
        btnNegative.setBounds(290, 10, 120, 30);
        btnNegative.setText("Negative");
        btnNegative.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vram != null) {
                    vram.applyNegative();
                    imagePanel.setImage(vram.getImage());
                }
            }
        });
        this.add(btnNegative);

        //blur filter
        JButton btnBlur = new JButton();
        btnBlur.setBounds(430, 10, 120, 30);
        btnBlur.setText("Blur");
        btnBlur.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vram != null) {
                    Filters.blur(vram);
                    imagePanel.setImage(vram.getImage());
                }
            }
        });
        this.add(btnBlur);

        //edge detect filter
        JButton btnEdge = new JButton();
        btnEdge.setBounds(570, 10, 120, 30);
        btnEdge.setText("Edge Detect");
        btnEdge.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vram != null) {
                    Filters.edgeDetect(vram);
                    imagePanel.setImage(vram.getImage());
                }
            }
        });
        this.add(btnEdge);

        //resize 10% filter
        JButton btnResize10 = new JButton();
        btnResize10.setBounds(710, 10, 120, 30);
        btnResize10.setText("Resize 10%");
        btnResize10.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vram != null) {
                    vram = Filters.resize(vram, 10);
                    imagePanel.setImage(vram.getImage());
                }
            }
        });
        this.add(btnResize10);

        //scale up (resize 200%) filter
        JButton btnScaleUp = new JButton();
        btnScaleUp.setBounds(850, 10, 120, 30);
        btnScaleUp.setText("Resize 200%");
        btnScaleUp.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (vram != null) {
                    vram = Filters.resize(vram, 200);
                    imagePanel.setImage(vram.getImage());
                }
            }
        });
        this.add(btnScaleUp);

        JFrame frame = new JFrame("Raster Graphics");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.getContentPane().add(this);
        frame.setSize(1004, 705);
        frame.setResizable(false);
        frame.setVisible(true);
    }

    private void openImage(){

        String userDir = System.getProperty("user.home");
        JFileChooser fc = new JFileChooser(userDir +"/Desktop");
        fc.setDialogTitle("Load Image");

        if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {

            File file = fc.getSelectedFile();

            try {

                BufferedImage temp = ImageIO.read(file);

                if(temp != null){

                    vram = V_RAM.createFromBufferedImage(temp);
                    // Filters.edgeDetect(vram);
                    imagePanel.setImage(vram.getImage());

                }else {

                    JOptionPane.showMessageDialog(null, "Unable to load image", "Open image: ", JOptionPane.ERROR_MESSAGE);
                }

            }catch (IOException e){

                e.printStackTrace();
            }
        }
    }

    private void saveImageAsPNG(){

        String userDir = System.getProperty("user.home");
        JFileChooser fc = new JFileChooser(userDir +"/Desktop");
        fc.setDialogTitle("Save Image as PNG");

        if (fc.showSaveDialog(null) == JFileChooser.APPROVE_OPTION) {

            File file = fc.getSelectedFile();

            String fname = file.getAbsolutePath();

            if(!fname.endsWith(".png") ) file = new File(fname + ".png");

            try {

                ImageIO.write(imagePanel.getImage(), "png", file);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
