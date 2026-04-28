package com.bytedance.adsdk.ed.pc;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class ed implements HFI {
    @Override // com.bytedance.adsdk.ed.pc.HFI
    public pc ZAy(String str) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
        httpURLConnection.setRequestMethod("GET");
        httpURLConnection.connect();
        return new ZAy(httpURLConnection);
    }
}
