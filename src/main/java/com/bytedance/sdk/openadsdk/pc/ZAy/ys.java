package com.bytedance.sdk.openadsdk.pc.ZAy;

import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes2.dex */
public class ys implements com.bytedance.sdk.openadsdk.multipro.ZAy {
    private final com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed ZAy;

    public ys(com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar) {
        this.ZAy = edVar;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy() {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.JXf();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public String ZAy(Uri uri) {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy(uri, strArr, str, strArr2, str2);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public Uri ZAy(Uri uri, ContentValues contentValues) {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy(uri, contentValues);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, String str, String[] strArr) {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.multipro.ZAy
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        com.bytedance.sdk.component.HFI.ZAy.ed.ed.ed edVar = this.ZAy;
        if (edVar != null) {
            return edVar.ZAy(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
