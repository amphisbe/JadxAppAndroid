package com.bytedance.sdk.openadsdk.multipro.JXf;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import com.bytedance.sdk.component.HFI.ZAy.HFI;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.multipro.pc;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class ZAy implements com.bytedance.sdk.openadsdk.multipro.ZAy {
    public static String JXf() {
        if (uLe.ZAy() == null) {
            return null;
        }
        try {
            HFI hfiPc = pc();
            if (hfiPc != null) {
                return hfiPc.ZAy(Uri.parse(ys() + "maxRit"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean ed() {
        if (uLe.ZAy() == null) {
            return false;
        }
        try {
            HFI hfiPc = pc();
            if (hfiPc != null) {
                return "true".equals(hfiPc.ZAy(Uri.parse(ys() + "isSilent")));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    private static HFI pc() {
        try {
            if (uLe.ZAy() != null) {
                return com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(uLe.ZAy());
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    private static String ys() {
        return e.i(new StringBuilder(), pc.ed, "/t_frequent/");
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Uri ZAy(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static boolean ZAy(String str) {
        if (uLe.ZAy() == null) {
            return false;
        }
        try {
            HFI hfiPc = pc();
            if (hfiPc != null) {
                return "true".equals(hfiPc.ZAy(Uri.parse(ys() + "checkFrequency?rit=" + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy() {
        return "t_frequent";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy(Uri uri) {
        Objects.toString(uri);
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.qQ.ZAy.ZAy().ZAy(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isSilent".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.qQ.ZAy.ZAy().ed() ? "true" : "false";
        }
        if ("maxRit".equals(str)) {
            return com.bytedance.sdk.openadsdk.core.qQ.ZAy.ZAy().JXf();
        }
        return null;
    }
}
