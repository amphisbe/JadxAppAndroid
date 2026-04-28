package com.bytedance.sdk.component.HFI.ZAy.ed.ed;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.HFI.ZAy.CjQ;
import com.bytedance.sdk.component.HFI.ZAy.HFI;
import com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.qQ;
import com.bytedance.sdk.component.HFI.ZAy.pc;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import com.mbridge.msdk.video.bt.component.e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static HFI ZAy;

    public static void ed() {
        if (CjQ.qQ().HFI() == null) {
            return;
        }
        try {
            HFI hfiZAy = ZAy(CjQ.qQ().HFI());
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(pc() + "adLogStop"));
            }
        } catch (Throwable unused) {
        }
    }

    private static String pc() {
        return e.i(new StringBuilder(), qQ.ed, "/ad_log_event/");
    }

    public String JXf() {
        return "ad_log_event";
    }

    public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    public int ZAy(Uri uri, String str, String[] strArr) {
        return 0;
    }

    public Cursor ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    public Uri ZAy(Uri uri, ContentValues contentValues) {
        return null;
    }

    public static HFI ZAy(Context context) {
        try {
            if (ZAy == null) {
                ZAy = CjQ.qQ().NJ().par();
            }
        } catch (Exception unused) {
        }
        return ZAy;
    }

    public static void ZAy() {
        if (CjQ.qQ().HFI() == null) {
            return;
        }
        try {
            HFI hfiZAy = ZAy(CjQ.qQ().HFI());
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(pc() + "adLogStart"));
            }
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAy) {
        if (zAy == null) {
            return;
        }
        try {
            HFI hfiZAy = ZAy(CjQ.qQ().HFI());
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(pc() + "adLogDispatch?event=" + com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ZAy(zAy.HFI())));
            }
        } catch (Throwable th) {
            th.toString();
        }
    }

    public static void ZAy(String str, List<String> list, boolean z3, int i7, String str2) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                sb2.append(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ZAy(it.next()));
                sb2.append(",");
            }
            String str3 = "?did=" + String.valueOf(str) + "&track=" + String.valueOf(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ZAy(sb2.toString())) + "&replace=" + String.valueOf(z3) + "&urlType=" + String.valueOf(i7) + "&adId=" + str2;
            HFI hfiZAy = ZAy(CjQ.qQ().HFI());
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(pc() + "trackAdUrl" + str3));
            }
        } catch (Throwable unused) {
        }
    }

    public static void ZAy(String str, boolean z3) {
        if (CjQ.qQ().NJ().HFI() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        try {
            HFI hfiZAy = ZAy(CjQ.qQ().HFI());
            if (hfiZAy != null) {
                hfiZAy.ZAy(Uri.parse(pc() + "trackAdFailed?did=" + String.valueOf(str) + "&triggerOnInit=" + z3));
            }
        } catch (Throwable unused) {
        }
    }

    public String ZAy(Uri uri) {
        int i7;
        com.bytedance.sdk.component.HFI.ZAy.pc.ZAy zAyJXf;
        String str = uri.getPath().split("/")[2];
        str.getClass();
        i7 = 0;
        switch (str) {
            case "trackAdFailed":
                com.bytedance.sdk.component.HFI.ZAy.HFI.ZAy.ZAy().ZAy(uri.getQueryParameter(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID), uri.getBooleanQueryParameter("triggerOnInit", false));
                break;
            case "adLogStart":
                CjQ.qQ().JEb();
                break;
            case "adLogStop":
                CjQ.qQ().par();
                break;
            case "adLogDispatch":
                String queryParameter = uri.getQueryParameter(NotificationCompat.CATEGORY_EVENT);
                if (!TextUtils.isEmpty(queryParameter) && (zAyJXf = com.bytedance.sdk.component.HFI.ZAy.pc.ZAy.ZAy.JXf(com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ed(queryParameter))) != null) {
                    pc.ZAy.ZAy(zAyJXf);
                    break;
                }
                break;
            case "trackAdUrl":
                try {
                    String queryParameter2 = uri.getQueryParameter(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_DID);
                    boolean zBooleanValue = Boolean.valueOf(uri.getQueryParameter("replace")).booleanValue();
                    String queryParameter3 = uri.getQueryParameter("track");
                    String queryParameter4 = uri.getQueryParameter("urlType");
                    String queryParameter5 = uri.getQueryParameter("adId");
                    String[] strArrSplit = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ed(queryParameter3).split(",");
                    if (strArrSplit.length > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : strArrSplit) {
                            String strEd = com.bytedance.sdk.component.HFI.ZAy.ZAy.ZAy.HFI.ed(str2);
                            if (!TextUtils.isEmpty(strEd)) {
                                arrayList.add(strEd);
                            }
                        }
                        try {
                            if (!TextUtils.isEmpty(queryParameter4)) {
                                i7 = Integer.parseInt(queryParameter4);
                            }
                            break;
                        } catch (Exception unused) {
                        }
                        com.bytedance.sdk.component.HFI.ZAy.HFI.ZAy.ZAy().ZAy(queryParameter2, arrayList, zBooleanValue, null, i7, queryParameter5);
                    }
                    break;
                } catch (Throwable unused2) {
                    return null;
                }
                break;
        }
        return null;
    }
}
