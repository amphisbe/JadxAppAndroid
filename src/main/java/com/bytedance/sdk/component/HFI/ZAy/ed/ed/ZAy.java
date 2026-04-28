package com.bytedance.sdk.component.HFI.ZAy.ed.ed;

import android.content.ContentResolver;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.qQ;
import com.mbridge.msdk.video.bt.component.e;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static ContentResolver JXf() {
        try {
            if (CjQ.qQ().HFI() != null) {
                return CjQ.qQ().HFI().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void ZAy() {
        if (CjQ.qQ().HFI() == null) {
            return;
        }
        try {
            ContentResolver contentResolverJXf = JXf();
            if (contentResolverJXf != null) {
                contentResolverJXf.getType(Uri.parse(pc() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void ed() {
        if (CjQ.qQ().HFI() == null) {
            return;
        }
        try {
            ContentResolver contentResolverJXf = JXf();
            if (contentResolverJXf != null) {
                contentResolverJXf.getType(Uri.parse(pc() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String pc() {
        return e.i(new StringBuilder(), qQ.ed, "/ad_log_event/");
    }

    public static void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        if (zAy == null) {
            return;
        }
        try {
            ContentResolver contentResolverJXf = JXf();
            if (contentResolverJXf != null) {
                contentResolverJXf.getType(Uri.parse(pc() + "adLogDispatch?event=" + HFI.ZAy(zAy.HFI())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void ZAy(String str, List<String> list, boolean z3) {
        if (TextUtils.isEmpty(str) || list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(HFI.ZAy(it.next()));
                sb2.append(",");
            }
            String str2 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(HFI.ZAy(sb2.toString())) + "&replace=" + String.valueOf(z3);
            ContentResolver contentResolverJXf = JXf();
            if (contentResolverJXf != null) {
                contentResolverJXf.getType(Uri.parse(pc() + "trackAdUrl" + str2));
            }
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverJXf = JXf();
            if (contentResolverJXf != null) {
                contentResolverJXf.getType(Uri.parse(pc() + "trackAdFailed?did=" + String.valueOf(str)));
            }
        } catch (Throwable unused) {
        }
    }
}
