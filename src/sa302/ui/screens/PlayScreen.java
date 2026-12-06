package sa302.ui.screens;

import sa302.application.controllers.GameController;
import sa302.application.controllers.GameListener;
import sa302.domain.model.*;
import sa302.domain.model.Character;
import sa302.domain.model.Container;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;

/** UI layer: draws the game and forwards key presses to GameController. No game rules here. */
public class PlayScreen extends JPanel implements GameListener {
    private static final int CELL = 48;
    private final GameController controller;
    private String message = " ";

    private final Image floor = sprite("walls.png", 5, 4);
    private final Image wall = sprite("walls.png", 1, 8);
    private final Image heroImg = sprite("enemies.png", 1, 2);
    private final Image enemyImg = sprite("enemies.png", 8, 2);

    public PlayScreen(GameController controller) {
        this.controller = controller;
        controller.setListener(this);
        Level lv = controller.getSession().getLevel();
        setPreferredSize(new Dimension(lv.getColumns() * CELL + 220, lv.getRows() * CELL));
        setBackground(new Color(25, 25, 35));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                switch (e.getKeyCode()) {
                    case KeyEvent.VK_UP -> controller.move(Direction.UP);
                    case KeyEvent.VK_DOWN -> controller.move(Direction.DOWN);
                    case KeyEvent.VK_LEFT -> controller.move(Direction.LEFT);
                    case KeyEvent.VK_RIGHT -> controller.move(Direction.RIGHT);
                    case KeyEvent.VK_1 -> controller.equip(1);
                    case KeyEvent.VK_2 -> controller.equip(2);
                    default -> { return; }
                }
                repaint();
            }
        });
    }

    @Override
    public void onContainerOpened(Container c) { message = "Container opened"; repaint(); }

    @Override
    public void onSearchResult(Result result) { message = "Search: " + result; repaint(); }

    private static Image sprite(String file, int col, int row) {
        try {
            BufferedImage sheet = ImageIO.read(PlayScreen.class.getResource("/sa302/ui/assets/" + file));
            return sheet.getSubimage(col * 16, row * 16, 16, 16);
        } catch (Exception e) {
            return null;
        }
    }

    private void draw(Graphics g, Image img, Color fallback, int x, int y, boolean round) {
        if (img != null) { g.drawImage(img, x, y, CELL, CELL, null); return; }
        g.setColor(fallback);
        if (round) g.fillOval(x + 8, y + 8, CELL - 16, CELL - 16); else g.fillRect(x, y, CELL - 1, CELL - 1);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        PlaySession session = controller.getSession();
        Level lv = session.getLevel();
        for (int r = 0; r < lv.getRows(); r++) {
            for (int c = 0; c < lv.getColumns(); c++) {
                Tile t = lv.getTile(r, c);
                int x = c * CELL, y = r * CELL;
                if (t.isWall()) draw(g, wall, new Color(60, 60, 75), x, y, false);
                else draw(g, floor, new Color(170, 160, 140), x, y, false);
                Character o = t.getOccupant();
                if (o instanceof Hero) draw(g, heroImg, new Color(40, 110, 230), x, y, true);
                else if (o instanceof Enemy) draw(g, enemyImg, new Color(210, 50, 50), x, y, true);
            }
        }
        Hero h = session.getHero();
        int x = lv.getColumns() * CELL + 16;
        g.setColor(Color.WHITE);
        g.setFont(new Font("SansSerif", Font.BOLD, 15));
        g.drawString("Hero", x, 30);
        g.setFont(new Font("SansSerif", Font.PLAIN, 14));
        g.drawString("HP: " + h.getHp(), x, 55);
        g.drawString("STR: " + h.getStr(), x, 75);
        g.drawString("SHIELD: " + h.getShield(), x, 95);
        g.drawString("Energy: " + h.getEnergy(), x, 115);
        g.drawString("Weapon: " + (h.getWeapon() == null ? "-" : h.getWeapon().getName()), x, 145);
        g.drawString("Armor: " + (h.getArmor() == null ? "-" : h.getArmor().getName()), x, 165);
        g.setColor(new Color(180, 180, 200));
        g.drawString("Arrow keys: move", x, 210);
        g.drawString("1: equip Rusty Knife", x, 230);
        g.drawString("2: equip Space Armor", x, 250);
        g.drawString(message, x, 280);
    }
}
