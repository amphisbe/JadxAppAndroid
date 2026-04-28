package com.bytedance.dr.impl;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.m5;
import com.bytedance.bdtracker.t4;
import com.bytedance.dr.OaidApi;

/* JADX INFO: loaded from: classes.dex */
public final class b implements OaidApi {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f18094a;

    public static class a extends OaidApi.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f18095c = 0;
    }

    @Override // com.bytedance.dr.OaidApi
    public String getName() {
        return "Huawei";
    }

    @Override // com.bytedance.dr.OaidApi
    public OaidApi.a getOaid(Context context) {
        Throwable th;
        m5.a aVar;
        String string;
        String string2;
        a aVar2 = new a();
        int i7 = 0;
        try {
            string = Settings.Global.getString(context.getContentResolver(), "pps_oaid");
            string2 = Settings.Global.getString(context.getContentResolver(), "pps_track_limit");
        } catch (Throwable th2) {
            LoggerImpl.global().error(1, "getOaid failed", th2, new Object[0]);
        }
        if (TextUtils.isEmpty(string)) {
            Pair pair = null;
            objA = null;
            Object objA = null;
            if (!TextUtils.isEmpty(this.f18094a)) {
                m5 m5Var = new m5(context, new Intent("com.uodis.opendevice.OPENIDS_SERVICE").setPackage(this.f18094a), new com.bytedance.dr.impl.a(this));
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    LoggerImpl.global().warn(1, "can't run in ui thread", new Object[0]);
                } else {
                    try {
                        aVar = new m5.a(m5Var, m5Var.f17768a, m5Var.f17770c);
                        m5Var.f17771d.bindService(m5Var.f17769b, aVar, 1);
                        m5Var.f17768a.await();
                    } catch (Throwable th3) {
                        th = th3;
                        aVar = null;
                    }
                    try {
                        objA = ((com.bytedance.dr.impl.a) m5Var.f17770c).a(aVar.f17774c);
                    } catch (Throwable th4) {
                        th = th4;
                        try {
                            LoggerImpl.global().error(1, "blockFetchResult failed", th, new Object[0]);
                        } finally {
                            m5Var.a(aVar);
                        }
                    }
                }
                pair = (Pair) objA;
            }
            if (pair != null) {
                aVar2.f18091a = (String) pair.first;
                aVar2.f18092b = ((Boolean) pair.second).booleanValue();
                try {
                    PackageInfo packageInfoA = t4.a(context, this.f18094a, 0);
                    if (packageInfoA != null) {
                        i7 = packageInfoA.versionCode;
                    }
                } catch (Throwable th5) {
                    LoggerImpl.global().error(1, "getHwIdVersionCode failed", th5, new Object[0]);
                }
                aVar2.f18095c = i7;
            }
        } else {
            aVar2.f18091a = string;
            aVar2.f18092b = Boolean.parseBoolean(string2);
            aVar2.f18095c = 202003021704L;
        }
        return aVar2;
    }

    @Override // com.bytedance.dr.OaidApi
    public boolean support(Context context) {
        if (context == null) {
            return false;
        }
        String str = "com.huawei.hwid";
        if (!t4.a(context, "com.huawei.hwid")) {
            str = "com.huawei.hwid.tv";
            if (!t4.a(context, "com.huawei.hwid.tv")) {
                this.f18094a = "com.huawei.hms";
                return t4.a(context, "com.huawei.hms");
            }
        }
        this.f18094a = str;
        return true;
    }
}
