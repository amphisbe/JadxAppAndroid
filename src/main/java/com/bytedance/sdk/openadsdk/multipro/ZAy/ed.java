package com.bytedance.sdk.openadsdk.multipro.ZAy;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.core.ys;

/* JADX INFO: loaded from: classes.dex */
public class ed implements com.bytedance.sdk.openadsdk.multipro.ZAy {
    private static final Object ed = new Object();
    private Context ZAy;

    private boolean ed(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy() {
        return "t_db";
    }

    private Context ed() {
        Context context = this.ZAy;
        return context == null ? uLe.ZAy() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        synchronized (ed) {
            try {
                if (ed(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str3 = strArrSplit[2];
                    String str4 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str3)) {
                        return null;
                    }
                    return ys.ZAy(ed()).ZAy().ZAy(str4, strArr, str, strArr2, null, null, str2);
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy(Uri uri) {
        synchronized (ed) {
            try {
                if (ed(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 5) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[4];
                    if ("ttopensdk.db".equals(str)) {
                        if ("execSQL".equals(str2)) {
                            String queryParameter = uri.getQueryParameter("sql");
                            if (!TextUtils.isEmpty(queryParameter)) {
                                ys.ZAy(ed()).ZAy().ZAy(Uri.decode(queryParameter));
                            }
                        } else if ("transactionBegin".equals(str2)) {
                            ys.ZAy(ed()).ZAy().ed();
                        } else if ("transactionSetSuccess".equals(str2)) {
                            ys.ZAy(ed()).ZAy().JXf();
                        } else if ("transactionEnd".equals(str2)) {
                            ys.ZAy(ed()).ZAy().pc();
                        }
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Uri ZAy(Uri uri, ContentValues contentValues) {
        synchronized (ed) {
            try {
                if (ed(uri)) {
                    return null;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str = strArrSplit[2];
                    String str2 = strArrSplit[3];
                    if ("ttopensdk.db".equals(str)) {
                        ys.ZAy(ed()).ZAy().ZAy(str2, (String) null, contentValues);
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, String str, String[] strArr) {
        synchronized (ed) {
            try {
                if (ed(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return ys.ZAy(ed()).ZAy().ZAy(str3, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        synchronized (ed) {
            try {
                if (ed(uri)) {
                    return 0;
                }
                String[] strArrSplit = uri.getPath().split("/");
                if (strArrSplit != null && strArrSplit.length >= 4) {
                    String str2 = strArrSplit[2];
                    String str3 = strArrSplit[3];
                    if (!"ttopensdk.db".equals(str2)) {
                        return 0;
                    }
                    return ys.ZAy(ed()).ZAy().ZAy(str3, contentValues, str, strArr);
                }
                return 0;
            } finally {
            }
        }
    }
}
