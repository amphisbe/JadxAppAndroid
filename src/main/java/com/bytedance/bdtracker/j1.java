package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.kuaishou.security.kste.logic.report.KVSecurityPerfReport;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class j1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17654e;

    public j1(Context context) {
        super(true, false);
        this.f17654e = context;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "AppKey";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) {
        try {
            Bundle bundle = this.f17654e.getPackageManager().getApplicationInfo(this.f17654e.getPackageName(), 128).metaData;
            if (bundle == null || TextUtils.isEmpty("")) {
                return true;
            }
            jSONObject.put(KVSecurityPerfReport.KWAI_LOGGER_KSGUARD_APPKEY, bundle.getString(""));
            return true;
        } catch (Throwable th) {
            LoggerImpl.global().error("Load app key failed.", th, new Object[0]);
            return true;
        }
    }
}
