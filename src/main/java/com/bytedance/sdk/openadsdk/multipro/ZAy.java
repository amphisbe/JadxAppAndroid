package com.bytedance.sdk.openadsdk.multipro;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public interface ZAy {
    int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr);

    int ZAy(Uri uri, String str, String[] strArr);

    Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2);

    Uri ZAy(Uri uri, ContentValues contentValues);

    String ZAy();

    String ZAy(Uri uri);
}
