package com.bytedance.sdk.openadsdk.multipro.pc;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import com.adjust.sdk.Constants;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class JXf implements com.bytedance.sdk.openadsdk.multipro.ZAy {
    private Context ZAy;

    private Context ed() {
        Context context = this.ZAy;
        return context == null ? uLe.ZAy() : context;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy() {
        return "t_sp";
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Map<String, ?> mapJXf;
        if (!uri.getPath().split("/")[2].equals("get_all") || (mapJXf = ed.JXf(ed(), uri.getQueryParameter("sp_file_name"))) == null) {
            return null;
        }
        MatrixCursor matrixCursor = new MatrixCursor(new String[]{"cursor_name", "cursor_type", "cursor_value"});
        for (String str3 : mapJXf.keySet()) {
            Object[] objArr = new Object[3];
            objArr[0] = str3;
            Object obj = mapJXf.get(str3);
            objArr[2] = obj;
            if (obj instanceof Boolean) {
                objArr[1] = "boolean";
            } else if (obj instanceof String) {
                objArr[1] = "string";
            } else if (obj instanceof Integer) {
                objArr[1] = "int";
            } else if (obj instanceof Long) {
                objArr[1] = Constants.LONG;
            } else if (obj instanceof Float) {
                objArr[1] = "float";
            }
            matrixCursor.addRow(objArr);
        }
        return matrixCursor;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy(Uri uri) {
        String[] strArrSplit = uri.getPath().split("/");
        String str = strArrSplit[2];
        String str2 = strArrSplit[3];
        if (str.equals("contain")) {
            return String.valueOf(ed.ZAy(uLe.ZAy(), uri.getQueryParameter("sp_file_name"), str2));
        }
        return ed.ZAy(ed(), uri.getQueryParameter("sp_file_name"), str2, str);
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Uri ZAy(Uri uri, ContentValues contentValues) {
        if (contentValues == null) {
            return null;
        }
        String str = uri.getPath().split("/")[3];
        Object obj = contentValues.get(AppMeasurementSdk.ConditionalUserProperty.VALUE);
        if (obj != null) {
            ed.ZAy(ed(), uri.getQueryParameter("sp_file_name"), str, obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, String str, String[] strArr) {
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit[2].equals("clean")) {
            ed.ed(ed(), uri.getQueryParameter("sp_file_name"));
            return 0;
        }
        String str2 = strArrSplit[3];
        if (ed.ZAy(ed(), uri.getQueryParameter("sp_file_name"), str2)) {
            ed.ed(ed(), uri.getQueryParameter("sp_file_name"), str2);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (contentValues == null) {
            return 0;
        }
        ZAy(uri, contentValues);
        return 0;
    }
}
