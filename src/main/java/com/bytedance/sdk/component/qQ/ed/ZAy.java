package com.bytedance.sdk.component.qQ.ed;

import android.text.TextUtils;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.kuaishou.weapon.p0.l;
import com.mbridge.msdk.foundation.download.Command;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ZAy extends JXf {
    public File ZAy;
    private volatile boolean cMH;
    public File ed;

    public ZAy(par parVar) {
        super(parVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long HFI(Map<String, String> map) {
        String str = map.containsKey("content-length") ? map.get("content-length") : map.containsKey("Content-Length") ? map.get("Content-Length") : null;
        if (TextUtils.isEmpty(str) || str == null) {
            return 0L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean qQ(Map<String, String> map) {
        return TextUtils.equals(map.get("Content-Encoding"), l.f21411a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean ys(Map<String, String> map) {
        if (TextUtils.equals(map.get("Accept-Ranges"), "bytes") || TextUtils.equals(map.get("accept-ranges"), "bytes")) {
            return true;
        }
        String str = map.get("Content-Range");
        if (TextUtils.isEmpty(str)) {
            str = map.get("content-range");
        }
        return str != null && str.startsWith("bytes");
    }

    public void ZAy(String str, String str2) {
        File file = new File(str);
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        this.ZAy = new File(str, str2);
        this.ed = new File(str, AbstractC3879d.m(str2, ".temp"));
    }

    @Override // com.bytedance.sdk.component.qQ.ed.JXf
    public void ed() {
        this.cMH = true;
        super.ed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ys() {
        try {
            this.ZAy.delete();
        } catch (Throwable unused) {
        }
        try {
            this.ed.delete();
        } catch (Throwable unused2) {
        }
    }

    public void ZAy(final com.bytedance.sdk.component.qQ.ZAy.ZAy zAy) {
        File file = this.ZAy;
        if (file == null || this.ed == null) {
            if (zAy != null) {
                zAy.ZAy(this, new IOException("File info is null, please exec setFileInfo(String dir, String fileName)"));
                return;
            }
            return;
        }
        if (file.exists() && this.ZAy.length() != 0 && zAy != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            com.bytedance.sdk.component.qQ.ed edVar = new com.bytedance.sdk.component.qQ.ed(true, 200, "Success", null, null, jCurrentTimeMillis, jCurrentTimeMillis);
            edVar.ZAy(this.ZAy);
            zAy.ZAy(this, edVar);
            return;
        }
        long length = this.ed.length();
        final long j = length >= 0 ? length : 0L;
        QgL.ZAy zAy2 = new QgL.ZAy();
        zAy2.ZAy((Object) JXf());
        ed(Command.HTTP_HEADER_RANGE, "bytes=" + j + "-");
        if (TextUtils.isEmpty(this.CjQ)) {
            zAy.ZAy(this, new IOException("Url is Empty"));
            return;
        }
        try {
            zAy2.ed(this.CjQ);
            if (!TextUtils.isEmpty(this.ys)) {
                zAy2.ZAy(this.ys);
            }
            int i7 = this.HFI;
            if (i7 > 0) {
                zAy2.ZAy(i7);
            }
            ZAy(zAy2);
            com.bytedance.sdk.component.ed.ZAy.ed edVarZAy = this.JXf.ZAy(zAy2.ZAy().ed());
            if (edVarZAy == null) {
                zAy.ZAy(this, new IOException("new call error"));
            } else {
                edVarZAy.ZAy(new com.bytedance.sdk.component.ed.ZAy.JXf() { // from class: com.bytedance.sdk.component.qQ.ed.ZAy.1
                    @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                    public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar2, IOException iOException) {
                        com.bytedance.sdk.component.qQ.ZAy.ZAy zAy3 = zAy;
                        if (zAy3 != null) {
                            zAy3.ZAy(ZAy.this, iOException);
                        }
                        ZAy.this.ys();
                    }

                    /* JADX WARN: Removed duplicated region for block: B:143:0x0188 A[SYNTHETIC] */
                    /* JADX WARN: Removed duplicated region for block: B:56:0x014e  */
                    @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct code enable 'Show inconsistent code' option in preferences
                    */
                    public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed r19, com.bytedance.sdk.component.ed.ZAy.bzE r20) throws java.io.IOException {
                        /*
                            Method dump skipped, instruction units count: 584
                            To view this dump change 'Code comments level' option to 'DEBUG'
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.qQ.ed.ZAy.AnonymousClass1.ZAy(com.bytedance.sdk.component.ed.ZAy.ed, com.bytedance.sdk.component.ed.ZAy.bzE):void");
                    }
                });
            }
        } catch (IllegalArgumentException unused) {
            zAy.ZAy(this, new IOException("Url is not a valid HTTP or HTTPS URL"));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:180:0x01d6 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01a2 A[Catch: all -> 0x0232, TryCatch #10 {all -> 0x0232, blocks: (B:66:0x0183, B:68:0x0189, B:70:0x018d, B:71:0x0193, B:72:0x019a, B:74:0x01a2, B:76:0x01b2, B:81:0x01c5, B:84:0x01ce, B:85:0x01d5, B:80:0x01bb, B:88:0x01db, B:96:0x01f3, B:98:0x01fb, B:100:0x0205, B:102:0x020f, B:110:0x0225, B:93:0x01e9), top: B:166:0x0183 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.bytedance.sdk.component.qQ.ed ZAy() {
        /*
            Method dump skipped, instruction units count: 605
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.qQ.ed.ZAy.ZAy():com.bytedance.sdk.component.qQ.ed");
    }
}
