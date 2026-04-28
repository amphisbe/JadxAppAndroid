package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.GEA;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class CjQ extends bzE {
    public static int ZAy = -1;
    QgL JXf;
    HttpURLConnection ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    int f18237pc;
    String ys;

    public CjQ(HttpURLConnection httpURLConnection, QgL qgL) {
        this.f18237pc = ZAy;
        this.ed = httpURLConnection;
        this.JXf = qgL;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public com.bytedance.sdk.component.ed.ZAy.cMH CjQ() {
        if (JEb() == null || JEb().ed == null) {
            return null;
        }
        return new com.bytedance.sdk.component.ed.ZAy.cMH(JEb().ed);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public GEA HFI() {
        JEb jEb;
        com.bytedance.sdk.component.JXf.ZAy.ZAy zAy;
        com.bytedance.sdk.component.JXf.ZAy.ZAy zAy2;
        QgL qgL = this.JXf;
        if (qgL != null && (zAy2 = qgL.ed) != null) {
            zAy2.par();
        }
        try {
            try {
                jEb = new JEb(this.ed);
            } catch (Throwable th) {
                th.getMessage();
                jEb = null;
            }
        } catch (Exception unused) {
            HttpURLConnection httpURLConnection = this.ed;
            jEb = new JEb(httpURLConnection, httpURLConnection.getErrorStream());
        }
        QgL qgL2 = this.JXf;
        if (qgL2 != null && (zAy = qgL2.ed) != null) {
            zAy.TH();
        }
        return jEb;
    }

    public QgL JEb() {
        return this.JXf;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public int JXf() {
        try {
            return this.ed.getResponseCode();
        } catch (Exception unused) {
            return this.f18237pc;
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public long ZAy() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            HFI().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public long ed() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public boolean pc() {
        return JXf() >= 200 && JXf() < 300;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public com.bytedance.sdk.component.ed.ZAy.HFI qQ() {
        if (this.ed == null) {
            return new com.bytedance.sdk.component.ed.ZAy.HFI(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.ed.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || JXf() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.ed.ZAy.HFI((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public String toString() {
        return "";
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.bzE
    public String ys() throws IOException {
        return !TextUtils.isEmpty(this.ys) ? this.ys : this.ed.getResponseMessage();
    }

    public CjQ(int i7, String str, QgL qgL) {
        this.ys = str;
        this.JXf = qgL;
        this.f18237pc = i7;
    }
}
