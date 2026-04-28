package com.bytedance.sdk.openadsdk.multipro.aidl.ZAy;

import android.content.ContentValues;
import android.net.Uri;
import com.bytedance.sdk.component.HFI.ZAy.HFI;
import com.bytedance.sdk.openadsdk.core.settings.JEb;
import com.bytedance.sdk.openadsdk.core.uLe;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class HFI extends HFI.ZAy {
    private static volatile HFI ZAy;

    public static HFI ed() {
        if (ZAy == null) {
            synchronized (HFI.class) {
                try {
                    if (ZAy == null) {
                        ZAy = new HFI();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ZAy;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
    public Map ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (!JEb.ZAy()) {
            return null;
        }
        try {
            return com.bytedance.sdk.openadsdk.multipro.ZAy.ZAy.ZAy(com.bytedance.sdk.openadsdk.multipro.ys.ZAy(uLe.ZAy()).ZAy(uri, strArr, str, strArr2, str2));
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
    public String ZAy(Uri uri) {
        if (JEb.ZAy()) {
            return com.bytedance.sdk.openadsdk.multipro.ys.ZAy(uLe.ZAy()).ZAy(uri);
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
    public String ZAy(Uri uri, ContentValues contentValues) {
        Uri uriZAy;
        if (JEb.ZAy() && (uriZAy = com.bytedance.sdk.openadsdk.multipro.ys.ZAy(uLe.ZAy()).ZAy(uri, contentValues)) != null) {
            return uriZAy.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
    public int ZAy(Uri uri, String str, String[] strArr) {
        if (JEb.ZAy()) {
            return com.bytedance.sdk.openadsdk.multipro.ys.ZAy(uLe.ZAy()).ZAy(uri, str, strArr);
        }
        return 0;
    }

    @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        if (JEb.ZAy()) {
            return com.bytedance.sdk.openadsdk.multipro.ys.ZAy(uLe.ZAy()).ZAy(uri, contentValues, str, strArr);
        }
        return 0;
    }
}
