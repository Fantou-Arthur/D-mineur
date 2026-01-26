package demineur;

import java.util.regex.*;

public class Game{
    private int width;
	private int height;
    private int mines;

    public int getWidth() {
		return width;
	}

	public void setWidth(int width) {
		this.width = width;
	}

	public int getHeight() {
		return height;
	}

	public void setHeight(int height) {
		this.height = height;
	}

	public int getMines() {
		return this.mines;
	}

	public void setMines(int mines) {
		this.mines = mines;
	}

    public Game(){}

	public Game(int w, int h, int m){
		this.setWidth(w);
		this.setHeight(h);
		this.setMines(m);
	}

	public Game(String s){
		Pattern parse = Pattern.compile("(\\d*)x(\\d*) \\((\\d*) mines\\)");
        Matcher matcher = parse.matcher(s);
        if (matcher.find()) {
            this.setWidth(Integer.parseInt(matcher.group(1)));
            this.setHeight(Integer.parseInt(matcher.group(2)));
            this.setMines(Integer.parseInt(matcher.group(3)));
        }
	}

	@Override
	public String toString(){
		return String.format("%dx%d (%d mines)", this.getWidth(), this.getHeight(), this.getMines());
	}

	public boolean equals(Game g1){
		return g1.toString() == this.toString();
	}

}
