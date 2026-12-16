package br.com.reflexoseguro;

import org.json.JSONObject;

public class GameRecord {
    public final String player, date;
    public final int score, duration;
    public final boolean newRecord;
    public GameRecord(String player, String date, int score, int duration, boolean newRecord) {
        this.player=player; this.date=date; this.score=score; this.duration=duration; this.newRecord=newRecord;
    }
    public static GameRecord fromJson(JSONObject o) {
        return new GameRecord(o.optString("player", "Jogador"), o.optString("date", ""), o.optInt("score"), o.optInt("duration"), o.optBoolean("newRecord"));
    }
}
