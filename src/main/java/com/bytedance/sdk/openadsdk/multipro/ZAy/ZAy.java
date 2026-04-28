package com.bytedance.sdk.openadsdk.multipro.ZAy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.component.HFI.ZAy.HFI;
import com.bytedance.sdk.openadsdk.core.ys;
import com.bytedance.sdk.openadsdk.multipro.pc;
import com.mbridge.msdk.video.bt.component.e;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    public static HFI ZAy;
    private static final ConcurrentHashMap<String, Object> ed = new ConcurrentHashMap<>();

    /* JADX WARN: Removed duplicated region for block: B:6:0x0009 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0002, B:4:0x0005, B:6:0x0009, B:8:0x000f, B:9:0x001f), top: B:14:0x0002 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.bytedance.sdk.component.HFI.ZAy.HFI ZAy(android.content.Context r1) {
        /*
            if (r1 != 0) goto L5
            com.bytedance.sdk.openadsdk.core.uLe.ZAy()     // Catch: java.lang.Throwable -> L26
        L5:
            com.bytedance.sdk.component.HFI.ZAy.HFI r1 = com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy     // Catch: java.lang.Throwable -> L26
            if (r1 != 0) goto L2b
            boolean r1 = com.bytedance.sdk.openadsdk.multipro.ed.JXf()     // Catch: java.lang.Throwable -> L26
            if (r1 == 0) goto L1f
            com.bytedance.sdk.openadsdk.multipro.aidl.ZAy r1 = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.ZAy()     // Catch: java.lang.Throwable -> L26
            r0 = 5
            android.os.IBinder r1 = r1.ZAy(r0)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.component.HFI.ZAy.HFI r1 = com.bytedance.sdk.component.HFI.ZAy.HFI.ZAy.ZAy(r1)     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L1f:
            com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.HFI r1 = com.bytedance.sdk.openadsdk.multipro.aidl.ZAy.HFI.ed()     // Catch: java.lang.Throwable -> L26
            com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy = r1     // Catch: java.lang.Throwable -> L26
            goto L2b
        L26:
            java.lang.String r1 = "binder error"
            com.bytedance.sdk.openadsdk.utils.pOH.CjQ(r1)
        L2b:
            com.bytedance.sdk.component.HFI.ZAy.HFI r1 = com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(android.content.Context):com.bytedance.sdk.component.HFI.ZAy.HFI");
    }

    private static String ZAy() {
        return e.i(new StringBuilder(), pc.ed, "/t_db/ttopensdk.db/");
    }

    public static void ZAy(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (ZAy(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                ys.ZAy(context).ZAy().ZAy(str, (String) null, contentValues);
                return;
            }
            HFI hfiZAy = ZAy(context);
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(ZAy() + str), contentValues);
            }
        }
    }

    public static int ZAy(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        synchronized (ZAy(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                return ys.ZAy(context).ZAy().ZAy(str, str2, strArr);
            }
            HFI hfiZAy = ZAy(context);
            if (hfiZAy != null) {
                return hfiZAy.ZAy(Uri.parse(ZAy() + str), str2, strArr);
            }
            return 0;
        }
    }

    public static int ZAy(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            synchronized (ZAy(str)) {
                if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                    return ys.ZAy(context).ZAy().ZAy(str, contentValues, str2, strArr);
                }
                HFI hfiZAy = ZAy(context);
                if (hfiZAy != null) {
                    return hfiZAy.ZAy(Uri.parse(ZAy() + str), contentValues, str2, strArr);
                }
            }
        }
        return 0;
    }

    public static Map<String, List<String>> ZAy(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (ZAy(str)) {
            if (!com.bytedance.sdk.openadsdk.multipro.ed.JXf()) {
                return ZAy(ys.ZAy(context).ZAy().ZAy(str, strArr, str2, strArr2, str3, str4, str5));
            }
            HFI hfiZAy = ZAy(context);
            if (hfiZAy != null) {
                return hfiZAy.ZAy(Uri.parse(ZAy() + str), strArr, str2, strArr2, str5);
            }
            return null;
        }
    }

    public static Map<String, List<String>> ZAy(Cursor cursor) {
        HashMap map = new HashMap();
        if (cursor != null) {
            try {
                String[] columnNames = cursor.getColumnNames();
                while (cursor.getCount() > 0 && cursor.moveToNext()) {
                    for (String str : columnNames) {
                        if (!map.containsKey(str)) {
                            map.put(str, new LinkedList());
                        }
                        ((List) map.get(str)).add(cursor.getString(cursor.getColumnIndex(str)));
                    }
                }
            } catch (Throwable unused) {
            }
            cursor.close();
        }
        return map;
    }

    private static Object ZAy(String str) {
        Object obj;
        ConcurrentHashMap<String, Object> concurrentHashMap = ed;
        Object obj2 = concurrentHashMap.get(str);
        if (obj2 != null) {
            return obj2;
        }
        synchronized (ZAy.class) {
            try {
                obj = concurrentHashMap.get(str);
                if (obj == null) {
                    obj = new Object();
                    concurrentHashMap.put(str, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return obj;
    }
}
