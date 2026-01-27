package demineur;

public class ScoreEntry {
    private String pseudo;
    private long time;

    public ScoreEntry() {}

    public ScoreEntry(String pseudo, long time) {
        this.pseudo = pseudo;
        this.time = time;
    }
    public String getPseudo() { return pseudo; }
    public void setPseudo(String pseudo) { this.pseudo = pseudo; }

    public long getTime() { return time; }
    public void setTime(long time) { this.time = time; }
}