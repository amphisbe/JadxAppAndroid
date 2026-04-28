package com.mbridge.msdk.videocommon.download;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.p0;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static d f30387h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CopyOnWriteArrayList<String> f30388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ConcurrentMap<String, Object> f30389b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private i f30390c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f30391d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f30392e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String f30393f = CampaignEx.JSON_KEY_LOCAL_REQUEST_ID;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final String f30394g = "down_type";

    private d() {
        this.f30392e = false;
        try {
            this.f30390c = i.a();
            this.f30391d = f.a();
            this.f30388a = new CopyOnWriteArrayList<>();
            this.f30389b = new ConcurrentHashMap();
            com.mbridge.msdk.setting.g gVarD = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
            if (gVarD != null) {
                this.f30392e = gVarD.b(1);
            }
        } catch (Throwable th) {
            p0.b("H5DownLoadManager", th.getMessage(), th);
        }
    }

    public static synchronized d a() {
        try {
            if (f30387h == null) {
                f30387h = new d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f30387h;
    }

    private String b(String str) {
        f fVar = this.f30391d;
        return fVar != null ? fVar.b(str) : str;
    }

    public String c(String str) {
        i iVar = this.f30390c;
        if (iVar != null) {
            return iVar.a(str);
        }
        return null;
    }

    public String a(String str) {
        try {
            if (Patterns.WEB_URL.matcher(str).matches() || URLUtil.isValidUrl(str)) {
                Uri uri = Uri.parse(str);
                String path = uri.getPath();
                if (TextUtils.isEmpty(path) || !TextUtils.isEmpty(uri.getQueryParameter("urlDebug"))) {
                    return str;
                }
                if (path.toLowerCase().endsWith(".zip")) {
                    return c(str);
                }
                return b(str);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return str;
    }
}
