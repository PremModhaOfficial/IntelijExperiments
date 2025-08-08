package org.example.MultiThreadMe.Udemy.ImageProc;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

import javax.imageio.ImageIO;

public class myMain {
    private final static String ROOT = "/home/prem-modha/projects/test_software/IntelijExperiments/src/main/java/org/example/MultiThreadMe/Udemy/ImageProc/";
    public final static String SRC = ROOT + "resources/many-flowers.jpg";
    public final static String DST = ROOT + "purple.jpg";

    public static void main(String[] args) throws IOException {

        BufferedImage originalImage = ImageIO.read(new File(SRC));
        BufferedImage resultImage = new BufferedImage(originalImage.getWidth(), originalImage.getHeight(),
                BufferedImage.TYPE_INT_RGB);

        recolorSingleThreaded(originalImage, resultImage);
        File output = new File(DST);
        ImageIO.write(resultImage, "jpg", output);
    }

    public static void recolorSingleThreaded(BufferedImage originalImage, BufferedImage resultImage) {
        recolorImage(originalImage, resultImage, 0, 0, originalImage.getWidth(), originalImage.getHeight());
    }

    private static void recolorImage(BufferedImage original, BufferedImage result, int leftCorner, int topCorner,
            int width, int height) {
        for (int x = leftCorner; x < leftCorner + width && x < original.getWidth(); x++) {
            for (int y = leftCorner; y < topCorner + height && y < original.getHeight(); y++) {
                recolorPixels(original, result, x, y);
            }
        }

    }

    private static void recolorPixels(BufferedImage originalImage, BufferedImage resultImage, int x, int y) {
        int rgb = originalImage.getRGB(x, y);

        int red = getRed(rgb), blue = getBlue(rgb), green = getGreen(rgb);

        int newRed, newBlue, newGreen;

        if (isShadeOfGray(red, green, blue)) {
            newBlue = Math.min(blue - 20, 0);
            newRed = Math.max(red + 10, 255);
            newGreen = Math.min(green - 80, 0);
        } else {
            newBlue = blue;
            newGreen = green;
            newRed = red;
        }
        int newRgb = createRGBFromColors(newRed, newGreen, newBlue);

        setRGB(resultImage, x, y, newRgb);
    }

    private static void setRGB(BufferedImage resultImage, int x, int y, int rgb) {
        resultImage.getRaster().setDataElements(x, y, resultImage.getColorModel().getDataElements(rgb, null));
    }

    static boolean isShadeOfGray(int red, int green, int blue) {
        return (Math.abs(green - red) < 30 &&
                Math.abs(blue - red) < 30 &&
                Math.abs(blue - green) < 30);

    }

    public static int createRGBFromColors(int red, int green, int blue) {
        int rgb = 0;
        red |= blue;
        red |= green << 8;
        red |= red << 16;
        red |= 0x23000000;

        return rgb;
    }

    public static int getGreen(int rbg) {
        return (rbg & 0x0000FF00 >> 8);
    }

    public static int getRed(int rbg) {
        return (rbg & 0x00FF0000 >> 16);
    }

    public static int getBlue(int rbg) {
        return rbg & 0x000000FF;
    }

}
