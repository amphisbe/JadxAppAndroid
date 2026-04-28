package com.bytedance.bdtracker;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.applovin.impl.N;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.e0;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class g5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e5<i5> f17580a = new a();

    public static class a extends e5<i5> {
        @Override // com.bytedance.bdtracker.e5
        public i5 a(Object[] objArr) {
            return new i5((Context) objArr[0]);
        }
    }

    public static String a(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    public static void b(IOaidObserver iOaidObserver) {
        i5.b(iOaidObserver);
    }

    public static void a(IOaidObserver iOaidObserver) {
        i5.a(iOaidObserver);
    }

    public static void a(g gVar) {
        g gVar2;
        i5.k = gVar;
        Map<String, String> map = i5.f17617m;
        if (map == null || (gVar2 = i5.k) == null) {
            return;
        }
        ((e0.b) gVar2).a(map);
    }

    public static String a(SharedPreferences sharedPreferences) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String strB = f5.f17564a.b(sharedPreferences);
        LoggerImpl.global().debug(1, N.k(SystemClock.elapsedRealtime() - jElapsedRealtime, "getCdid takes ", " ms"), new Object[0]);
        return strB;
    }

    public static Map a(Context context) {
        Map<String, String> map;
        boolean zTryLock;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        i5 i5VarB = f17580a.b(context);
        if (i5VarB.f17620c) {
            i5VarB.a();
            LoggerImpl.global().debug(1, "Oaid#getOaid timeoutMills=100", new Object[0]);
            if (i5.f17617m == null) {
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                try {
                    zTryLock = i5VarB.f17618a.tryLock(100L, TimeUnit.MILLISECONDS);
                } catch (Throwable th) {
                    th = th;
                    zTryLock = false;
                }
                try {
                    long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime2;
                    LoggerImpl.global().debug(1, "Oaid#getOaid locked=" + zTryLock + ", took " + jElapsedRealtime3 + " ms", new Object[0]);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        LoggerImpl.global().error(1, "Get oaid failed", th, new Object[0]);
                        LoggerImpl.global().debug(1, "Oaid#getOaid return apiMap={}", i5.f17617m);
                        map = i5.f17617m;
                        LoggerImpl.global().debug(1, N.k(SystemClock.elapsedRealtime() - jElapsedRealtime, "getOaid takes ", " ms"), new Object[0]);
                        return map;
                    } finally {
                        if (zTryLock) {
                            i5VarB.f17618a.unlock();
                        }
                    }
                }
                if (zTryLock) {
                }
            }
            LoggerImpl.global().debug(1, "Oaid#getOaid return apiMap={}", i5.f17617m);
            map = i5.f17617m;
        } else {
            map = null;
        }
        LoggerImpl.global().debug(1, N.k(SystemClock.elapsedRealtime() - jElapsedRealtime, "getOaid takes ", " ms"), new Object[0]);
        return map;
    }
}
