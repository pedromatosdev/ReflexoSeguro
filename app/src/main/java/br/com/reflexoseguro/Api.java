package br.com.reflexoseguro;

import org.json.JSONArray;
import org.json.JSONObject;
import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public final class Api {
    // Configure the backend URL in app/build.gradle before installing on a physical device.
    public static final String BASE_URL = "http://10.0.2.2:3000";
    private Api() {}
    private static String request(String path, String method, JSONObject body) throws Exception {
        HttpURLConnection c=(HttpURLConnection)new URL(BASE_URL+path).openConnection();
        c.setRequestMethod(method); c.setConnectTimeout(5000); c.setReadTimeout(5000); c.setRequestProperty("Accept","application/json");
        if(body!=null){ c.setDoOutput(true); c.setRequestProperty("Content-Type","application/json; charset=utf-8"); try(OutputStream out=c.getOutputStream()){out.write(body.toString().getBytes(StandardCharsets.UTF_8));} }
        int status=c.getResponseCode(); InputStream in=status<400?c.getInputStream():c.getErrorStream();
        ByteArrayOutputStream b=new ByteArrayOutputStream(); byte[] buf=new byte[2048]; int n; while((n=in.read(buf))!=-1)b.write(buf,0,n); c.disconnect();
        if(status>=400) throw new IOException("HTTP "+status+": "+b.toString("UTF-8")); return b.toString("UTF-8");
    }
    public static void post(GameRecord g) throws Exception {
        JSONObject o=new JSONObject(); o.put("player",g.player); o.put("date",g.date); o.put("score",g.score); o.put("duration",g.duration); o.put("newRecord",g.newRecord); request("/games","POST",o);
    }
    public static List<GameRecord> get(String path) throws Exception {
        JSONArray a=new JSONArray(request(path,"GET",null)); List<GameRecord> out=new ArrayList<>(); for(int i=0;i<a.length();i++) out.add(GameRecord.fromJson(a.getJSONObject(i))); return out;
    }
}
