package com.apm.insight;

import android.text.TextUtils;
import com.ss.ttvideoengine.TTVideoEngineInterface;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ICrashCallback, IOOMCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private IOOMCallback f12821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ICrashCallback f12822b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f12823c;

    public b(String str, ICrashCallback iCrashCallback) {
        this.f12823c = str;
        this.f12822b = iCrashCallback;
    }

    public final void a(CrashType crashType, Throwable th, Thread thread, long j, JSONArray jSONArray) {
        if (this.f12821a == null || jSONArray == null) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i7), "header", TTVideoEngineInterface.PLAY_API_KEY_APPID), this.f12823c)) {
                this.f12821a.onCrash(crashType, th, thread, j);
            }
        }
    }

    @Override // com.apm.insight.ICrashCallback
    public final void onCrash(CrashType crashType, String str, Thread thread) {
    }

    @Override // com.apm.insight.IOOMCallback
    public final void onCrash(CrashType crashType, Throwable th, Thread thread, long j) {
    }

    public b(String str, IOOMCallback iOOMCallback) {
        this.f12823c = str;
        this.f12821a = iOOMCallback;
    }

    public final void a(CrashType crashType, String str, Thread thread, JSONArray jSONArray) {
        if (this.f12822b == null || jSONArray == null) {
            return;
        }
        for (int i7 = 0; i7 < jSONArray.length(); i7++) {
            if (TextUtils.equals(a.a(jSONArray.optJSONObject(i7), "header", TTVideoEngineInterface.PLAY_API_KEY_APPID), this.f12823c)) {
                this.f12822b.onCrash(crashType, str, thread);
            }
        }
    }

    public final void a(CrashType crashType, String str, String str2, String str3) {
        d dVarA;
        if (this.f12822b == null || (dVarA = d.a(this.f12823c)) == null || !dVarA.a(str3, str2)) {
            return;
        }
        this.f12822b.onCrash(crashType, str, null);
    }
}
