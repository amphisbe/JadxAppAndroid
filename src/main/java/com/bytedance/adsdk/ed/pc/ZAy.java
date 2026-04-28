package com.bytedance.adsdk.ed.pc;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements pc {
    private final HttpURLConnection ZAy;

    public ZAy(HttpURLConnection httpURLConnection) {
        this.ZAy = httpURLConnection;
    }

    @Override // com.bytedance.adsdk.ed.pc.pc
    public String JXf() {
        return this.ZAy.getContentType();
    }

    @Override // com.bytedance.adsdk.ed.pc.pc
    public boolean ZAy() {
        try {
            return this.ZAy.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.ZAy.disconnect();
    }

    @Override // com.bytedance.adsdk.ed.pc.pc
    public InputStream ed() throws IOException {
        return this.ZAy.getInputStream();
    }

    @Override // com.bytedance.adsdk.ed.pc.pc
    public String pc() {
        try {
            if (ZAy()) {
                return null;
            }
            return "Unable to fetch " + this.ZAy.getURL() + ". Failed with " + this.ZAy.getResponseCode() + "\n" + ZAy(this.ZAy);
        } catch (IOException e2) {
            return e2.getMessage();
        }
    }

    private String ZAy(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                    sb2.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb2.toString();
    }
}
