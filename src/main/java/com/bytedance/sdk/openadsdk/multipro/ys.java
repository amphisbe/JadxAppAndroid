package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ys implements ZAy {
    private static final List<ZAy> JXf;
    private static volatile ys ZAy;
    private static WeakReference<Context> ed;

    static {
        List<ZAy> listSynchronizedList = Collections.synchronizedList(new ArrayList());
        JXf = listSynchronizedList;
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.pc.JXf());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.ZAy.ed());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.multipro.JXf.ZAy());
        listSynchronizedList.add(new com.bytedance.sdk.openadsdk.pc.ZAy.ys(new com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed()));
        Iterator<ZAy> it = listSynchronizedList.iterator();
        while (it.hasNext()) {
            it.next();
        }
    }

    private ys() {
    }

    private boolean JXf(Uri uri) {
        return true;
    }

    public static ys ZAy(Context context) {
        if (context != null) {
            ed = new WeakReference<>(context.getApplicationContext());
        }
        if (ZAy == null) {
            synchronized (ys.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new ys();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    private ZAy ed(Uri uri) {
        if (uri == null || !JXf(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str = strArrSplit[1];
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (ZAy zAy : JXf) {
            if (str.equals(zAy.ZAy())) {
                return zAy;
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy() {
        return "";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        try {
            ZAy zAyEd = ed(uri);
            if (zAyEd != null) {
                return zAyEd.ZAy(uri, strArr, str, strArr2, str2);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy(Uri uri) {
        try {
            ZAy zAyEd = ed(uri);
            if (zAyEd != null) {
                return zAyEd.ZAy(uri);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Uri ZAy(Uri uri, ContentValues contentValues) {
        try {
            ZAy zAyEd = ed(uri);
            if (zAyEd != null) {
                return zAyEd.ZAy(uri, contentValues);
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, String str, String[] strArr) {
        try {
            ZAy zAyEd = ed(uri);
            if (zAyEd != null) {
                return zAyEd.ZAy(uri, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        try {
            ZAy zAyEd = ed(uri);
            if (zAyEd != null) {
                return zAyEd.ZAy(uri, contentValues, str, strArr);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }
}
