
import javax.swing.*;
import java.awt.*;
import java.util.Scanner;
public class Main{
    static Scanner io = new Scanner(System.in);
    static final int size = 9;
    static final int squareSize = 16;
    static final int scale = 5;
    static final int finalSquareSize = squareSize*scale;
    static final int screenSize = size* finalSquareSize;
    static final int bombs = 10;
    static int open = 0;
    public static void main(String[]args){
        JFrame frame = new JFrame();
        IOHandler panel = new IOHandler();
        panel.setPreferredSize(new Dimension(screenSize, screenSize));
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.pack();
        frame.setLocationRelativeTo(null);
        panel.addMouseListener(panel);
        frame.setVisible(true);
        run(panel);
    }

    public static void run(IOHandler panel){
        char[][]field = new char[size][size];
        char[][] userField = getUserField();
        placeBombs(field);
        while(true){
            panel.printField(userField);
            int[] pos = new int[2];
            panel.flag = false;
            panel.clicked = false;
            boolean flag = panel.getInput(pos);
            if(flag){
                if(userField[pos[0]][pos[1]] == 'F'){
                    userField[pos[0]][pos[1]] = '*';
                } else {
                    userField[pos[0]][pos[1]] = 'F';
                }
                continue;
            }
            if(field[pos[0]][pos[1]] == 'X' && userField[pos[0]][pos[1]] != 'F'){
                getLostField(userField, field);
                panel.printField(userField);
                return;
            }
            showSquareNums(pos, field, userField);
            if(open == size*size - bombs){
                panel.printField(userField);
                return;
            }
        }
    }

    public static void getLostField(char[][] userField, char[][] field) {
        for (int i = 0; i < userField.length; i++) {
            for (int j = 0; j < userField[i].length; j++) {
                if(field[i][j] == 'X'){
                    userField[i][j] = 'X';
                }
            }
        }
    }

    public static void showSquareNums(int[] pos, char[][] field, char[][] userField) {
        int num = getSquareNum(pos, field);
        if(userField[pos[0]][pos[1]] != '*') return;
        userField[pos[0]][pos[1]] = (char)(num + '0');
        open++;
        int[] newPos = {pos[0], pos[1]};
        if(num == 0){
            for(int i = -1; i <= 1; i++){
                for (int j = -1; j <= 1; j++) {
                    newPos[0] = pos[0] + i;
                    newPos[1] = pos[1] + j;
                    if ((i != 0 || j != 0) && newPos[0] < size && newPos[1] < size && newPos[0] >= 0 && newPos[1] >= 0) {
                        if(userField[newPos[0]][newPos[1]] == '*') showSquareNums(newPos, field, userField);
                    }
                }
            }
        }
    }

    public static int getSquareNum(int[] pos, char[][] field){
        int count = 0;
        for(int i = -1; i <= 1; i++){
            for (int j = -1; j <= 1; j++) {
                if(pos[0] + i < size && pos[1] + j <size && pos[0] + i >= 0  && pos[1] + j >= 0 && field[pos[0] + i][pos[1] + j] == 'X') count ++;
            }
        }
        return count;
    }

    public static char[][] getUserField() {
        char[][] ret = new char[size][ size];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                ret[i][j] = '*';
            }
        }
        return ret;
    }

    public static void placeBombs(char[][] field) {
        for(int i = 0; i<bombs; i++){
            int x = (int)(Math.random()*size);
            int y = (int)(Math.random()*size);
            while(field[x][y] == 'X'){
                x++;
                if(x>=size-1){
                    y++;
                    x = 0;
                }
                if(y>= size-1){
                    y = 0;
                }
            }
            field[x][y] = 'X';
        }
    }
}