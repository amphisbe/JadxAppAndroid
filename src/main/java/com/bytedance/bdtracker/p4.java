package com.bytedance.bdtracker;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.applog.log.LoggerImpl;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f17874a;

    public static class a implements Callable<String> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Context f17875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ q1 f17876b;

        public a(Context context, q1 q1Var) {
            this.f17875a = context;
            this.f17876b = q1Var;
        }

        @Override // java.util.concurrent.Callable
        public String call() {
            AdvertisingIdClient.Info advertisingIdInfo;
            if (TextUtils.isEmpty(p4.f17874a)) {
                synchronized (p4.class) {
                    if (!TextUtils.isEmpty(p4.f17874a)) {
                        return p4.f17874a;
                    }
                    try {
                        advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.f17875a);
                    } catch (Throwable th) {
                        if (!(th instanceof ClassNotFoundException) && !(th instanceof NoClassDefFoundError)) {
                            LoggerImpl.global().error("Query Gaid failed", th, new Object[0]);
                        }
                    }
                    String id = advertisingIdInfo != null ? advertisingIdInfo.getId() : null;
                    if (TextUtils.isEmpty(id)) {
                        id = this.f17876b.f17884f.getString("google_aid", null);
                    } else if (!TextUtils.equals(this.f17876b.f17884f.getString("google_aid", null), id)) {
                        q1 q1Var = this.f17876b;
                        if (!TextUtils.isEmpty(id) && q1Var != null) {
                            q1Var.f17884f.edit().putString("google_aid", id).apply();
                        }
                    }
                    p4.f17874a = id;
                }
            }
            return p4.f17874a;
        }
    }

    public static String a(Context context, q1 q1Var) {
        return (String) x.f18048a.submit(new a(context, q1Var)).get(q1Var.f17881c.getGaidTimeOutMilliSeconds(), TimeUnit.MILLISECONDS);
    }
}
