package com.bytedance.adsdk.ed.pc;

import android.content.Context;
import android.util.Pair;
import com.bytedance.adsdk.ed.QgL;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private final qQ ZAy;
    private final HFI ed;

    public CjQ(qQ qQVar, HFI hfi) {
        this.ZAy = qQVar;
        this.ed = hfi;
    }

    private QgL<com.bytedance.adsdk.ed.qQ> JXf(Context context, String str, String str2) {
        Closeable closeable = null;
        try {
            try {
                pc pcVarZAy = this.ed.ZAy(str);
                if (!pcVarZAy.ZAy()) {
                    QgL<com.bytedance.adsdk.ed.qQ> qgL = new QgL<>(new IllegalArgumentException(pcVarZAy.pc()));
                    try {
                        pcVarZAy.close();
                    } catch (IOException unused) {
                    }
                    return qgL;
                }
                QgL<com.bytedance.adsdk.ed.qQ> qgLZAy = ZAy(context, str, pcVarZAy.ed(), pcVarZAy.JXf(), str2);
                qgLZAy.ZAy();
                try {
                    pcVarZAy.close();
                } catch (IOException unused2) {
                }
                return qgLZAy;
            } catch (Exception e2) {
                QgL<com.bytedance.adsdk.ed.qQ> qgL2 = new QgL<>(e2);
                if (0 != 0) {
                    try {
                        closeable.close();
                    } catch (IOException unused3) {
                    }
                }
                return qgL2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    closeable.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    private com.bytedance.adsdk.ed.qQ ed(Context context, String str, String str2) {
        qQ qQVar;
        Pair<JXf, InputStream> pairZAy;
        if (str2 == null || (qQVar = this.ZAy) == null || (pairZAy = qQVar.ZAy(str)) == null) {
            return null;
        }
        JXf jXf = (JXf) pairZAy.first;
        InputStream inputStream = (InputStream) pairZAy.second;
        QgL<com.bytedance.adsdk.ed.qQ> qgLZAy = jXf == JXf.ZIP ? com.bytedance.adsdk.ed.CjQ.ZAy(context, new ZipInputStream(inputStream), str2) : com.bytedance.adsdk.ed.CjQ.ed(inputStream, str2);
        if (qgLZAy.ZAy() != null) {
            return qgLZAy.ZAy();
        }
        return null;
    }

    public QgL<com.bytedance.adsdk.ed.qQ> ZAy(Context context, String str, String str2) {
        com.bytedance.adsdk.ed.qQ qQVarEd = ed(context, str, str2);
        return qQVarEd != null ? new QgL<>(qQVarEd) : JXf(context, str, str2);
    }

    private QgL<com.bytedance.adsdk.ed.qQ> ZAy(Context context, String str, InputStream inputStream, String str2, String str3) throws IOException {
        QgL<com.bytedance.adsdk.ed.qQ> qgLZAy;
        JXf jXf;
        qQ qQVar;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (!str2.contains("application/zip") && !str2.contains("application/x-zip") && !str2.contains("application/x-zip-compressed") && !str.split("\\?")[0].endsWith(".lottie")) {
            jXf = JXf.JSON;
            qgLZAy = ZAy(str, inputStream, str3);
        } else {
            JXf jXf2 = JXf.ZIP;
            qgLZAy = ZAy(context, str, inputStream, str3);
            jXf = jXf2;
        }
        if (str3 != null && qgLZAy.ZAy() != null && (qQVar = this.ZAy) != null) {
            qQVar.ZAy(str, jXf);
        }
        return qgLZAy;
    }

    private QgL<com.bytedance.adsdk.ed.qQ> ZAy(Context context, String str, InputStream inputStream, String str2) throws IOException {
        qQ qQVar;
        if (str2 != null && (qQVar = this.ZAy) != null) {
            return com.bytedance.adsdk.ed.CjQ.ZAy(context, new ZipInputStream(new FileInputStream(qQVar.ZAy(str, inputStream, JXf.ZIP))), str);
        }
        return com.bytedance.adsdk.ed.CjQ.ZAy(context, new ZipInputStream(inputStream), (String) null);
    }

    private QgL<com.bytedance.adsdk.ed.qQ> ZAy(String str, InputStream inputStream, String str2) throws IOException {
        qQ qQVar;
        if (str2 != null && (qQVar = this.ZAy) != null) {
            return com.bytedance.adsdk.ed.CjQ.ed(new FileInputStream(qQVar.ZAy(str, inputStream, JXf.JSON).getAbsolutePath()), str);
        }
        return com.bytedance.adsdk.ed.CjQ.ed(inputStream, (String) null);
    }
}
