import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class IOHandler extends JPanel implements MouseListener {
    public char[][] field;
    BufferedImage[] images;
    public boolean flag = true;
    public int x = -1;
    public int y = -1;
    public boolean clicked = false;

    public IOHandler() {
        images = new BufferedImage[12];
        try {
            images[0] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/opened.png")));
            images[1] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/one.png")));
            images[2] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/two.png")));
            images[3] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/three.png")));
            images[4] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/four.png")));
            images[5] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/five.png")));
            images[6] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/six.png")));
            images[7] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/seven.png")));
            images[8] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/eight.png")));
            images[9] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/emptyCell.png")));
            images[10] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/flag.png")));
            images[11] = ImageIO.read(Objects.requireNonNull(getClass().getResourceAsStream("/Images/bomb.png")));
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void printField(char[][] field){
        this.field = field;
        repaint();
    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        int row;
        int col;
        for(int i = 0; i<field.length; i++){
            col = i*Main.finalSquareSize;
            for(int j = 0; j<field[i].length; j++){
                row = j*Main.finalSquareSize;
                BufferedImage image = getImage(field[i][j]);
                g.drawImage(image, col, row, Main.finalSquareSize, Main.finalSquareSize, null);
            }
        }
    }

    public BufferedImage getImage(char i){
        return switch (i) {
            case '0' -> images[0];
            case '1' -> images[1];
            case '2' -> images[2];
            case '3' -> images[3];
            case '4' -> images[4];
            case '5' -> images[5];
            case '6' -> images[6];
            case '7' -> images[7];
            case '8' -> images[8];
            case '*' -> images[9];
            case 'F' -> images[10];
            case 'X' -> images[11];
            default -> null;
        };
    }

    public void mouseReleased(MouseEvent e) {
        x = e.getX()/Main.finalSquareSize;
        y = e.getY()/Main.finalSquareSize;
        if(SwingUtilities.isRightMouseButton(e)){
            flag = true;
        } else if (SwingUtilities.isLeftMouseButton(e)) {
            flag = false;
        }
        clicked = true;
    }

    public void mouseEntered(MouseEvent e) {}

    public void mouseExited(MouseEvent e) {}

    public void mouseClicked(MouseEvent e) {}

    public void mousePressed(MouseEvent e) {}

    public boolean getInput(int[] pos) {
        while(!clicked){
            try {
                Thread.sleep(1000/60);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        pos[0] = x;
        pos[1] = y;
        return flag;
    }
}