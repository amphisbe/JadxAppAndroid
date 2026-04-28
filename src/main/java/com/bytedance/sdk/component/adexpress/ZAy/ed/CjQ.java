package com.bytedance.sdk.component.adexpress.ZAy.ed;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ZAy;

    public static void JXf() {
        JXf.ZAy(ys.CjQ(), ed(), "temp_pkg_info.json");
    }

    public static void ZAy() {
        FileInputStream fileInputStream = null;
        try {
            File file = new File(ys.CjQ(), "temp_pkg_info.json");
            long length = file.length();
            Long lValueOf = Long.valueOf(length);
            if (length > 0 && file.exists() && file.isFile()) {
                byte[] bArr = new byte[lValueOf.intValue()];
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileInputStream2.read(bArr);
                    com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ZAy2 = com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy.ZAy(new JSONObject(new String(bArr, "utf-8")));
                    if (ZAy2 != null) {
                        ZAy = ZAy2;
                        ZAy2.JXf();
                    }
                    fileInputStream = fileInputStream2;
                } catch (Throwable unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                            return;
                        } catch (IOException unused2) {
                            return;
                        }
                    }
                    return;
                }
            }
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
            }
        } catch (Throwable unused4) {
        }
    }

    public static synchronized com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy ed() {
        return ZAy;
    }

    public static void pc() {
        JXf.ed(ys.CjQ(), ed(), "temp_pkg_info.json");
        ZAy = null;
    }

    public static boolean ed(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy) {
        return JXf.JXf(ed(), zAy);
    }

    public static synchronized void ZAy(com.bytedance.sdk.component.adexpress.ZAy.JXf.ZAy zAy) {
        if (zAy != null) {
            if (zAy.CjQ()) {
                ZAy = zAy;
            }
        }
    }

    public static boolean ZAy(String str) {
        return JXf.ZAy(ed(), str);
    }
}
