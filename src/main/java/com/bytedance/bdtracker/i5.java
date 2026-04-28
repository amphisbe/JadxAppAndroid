package com.bytedance.bdtracker;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.applog.IOaidObserver;
import com.bytedance.applog.log.LoggerImpl;
import com.bytedance.bdtracker.e0;
import com.bytedance.dr.OaidApi;
import com.bytedance.dr.OaidFactory;
import com.bytedance.dr.impl.b;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class i5 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f17614h = "i5#";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f17615i = "i5#";
    public static final List<IOaidObserver> j = new ArrayList();
    public static g k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static String f17616l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static Map<String, String> f17617m;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OaidApi f17619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f17620c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final k5 f17621d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Context f17622e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Long f17624g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f17618a = new ReentrantLock();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicBoolean f17623f = new AtomicBoolean(false);

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            i5.this.b();
        }
    }

    public i5(Context context) {
        this.f17622e = context.getApplicationContext();
        OaidApi oaidApiCreateOaidImpl = OaidFactory.createOaidImpl(context);
        this.f17619b = oaidApiCreateOaidImpl;
        if (oaidApiCreateOaidImpl != null) {
            this.f17620c = oaidApiCreateOaidImpl.support(context);
        } else {
            this.f17620c = false;
        }
        this.f17621d = new k5(context);
    }

    public static void a(IOaidObserver.Oaid oaid, Object[] objArr) {
        if (oaid == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((IOaidObserver) obj).onOaidLoaded(oaid);
        }
    }

    public static Object[] c() {
        Object[] array;
        List<IOaidObserver> list = j;
        synchronized (list) {
            try {
                array = list.size() > 0 ? list.toArray() : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        return array;
    }

    public final void b() {
        String str;
        Boolean boolValueOf;
        int iIntValue;
        OaidApi.a oaid;
        LoggerImpl.global().debug(1, "Oaid#initOaid", new Object[0]);
        try {
            this.f17618a.lock();
            LoggerImpl.global().debug(1, "Oaid#initOaid exec", new Object[0]);
            j5 j5VarA = this.f17621d.a();
            LoggerImpl.global().debug(1, "Oaid#initOaid fetch={}", j5VarA);
            if (j5VarA != null) {
                f17616l = j5VarA.f17683a;
                f17617m = j5VarA.a();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Context context = this.f17622e;
            OaidApi oaidApi = this.f17619b;
            j5 j5Var = null;
            String string = null;
            if (oaidApi == null || (oaid = oaidApi.getOaid(context)) == null) {
                str = null;
                boolValueOf = null;
            } else {
                str = oaid.f18091a;
                boolValueOf = Boolean.valueOf(oaid.f18092b);
                if (oaid instanceof b.a) {
                    this.f17624g = Long.valueOf(((b.a) oaid).f18095c);
                }
            }
            Pair pair = new Pair(str, boolValueOf);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (pair.first != null) {
                if (j5VarA != null) {
                    string = j5VarA.f17684b;
                    iIntValue = j5VarA.f17688f.intValue() + 1;
                } else {
                    iIntValue = -1;
                }
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                }
                String str2 = string;
                if (iIntValue <= 0) {
                    iIntValue = 1;
                }
                j5 j5Var2 = new j5((String) pair.first, str2, (Boolean) pair.second, Long.valueOf(jElapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(iIntValue), this.f17624g);
                this.f17621d.a(j5Var2);
                j5Var = j5Var2;
            }
            if (j5Var != null) {
                f17616l = j5Var.f17683a;
                f17617m = j5Var.a();
            }
            LoggerImpl.global().debug(1, "Oaid#initOaid oaidModel={}", j5Var);
            this.f17618a.unlock();
            a(new IOaidObserver.Oaid(f17616l), c());
            g gVar = k;
            if (gVar != null) {
                ((e0.b) gVar).a(f17617m);
            }
        } catch (Throwable th) {
            this.f17618a.unlock();
            a(new IOaidObserver.Oaid(f17616l), c());
            g gVar2 = k;
            if (gVar2 != null) {
                ((e0.b) gVar2).a(f17617m);
            }
            throw th;
        }
    }

    public static void a(IOaidObserver iOaidObserver) {
        g gVar;
        List<IOaidObserver> list = j;
        synchronized (list) {
            list.add(iOaidObserver);
        }
        String str = f17616l;
        if (str != null) {
            a(new IOaidObserver.Oaid(str), new Object[]{iOaidObserver});
        }
        Map<String, String> map = f17617m;
        if (map == null || (gVar = k) == null) {
            return;
        }
        ((e0.b) gVar).a(map);
    }

    public static <K, V> void a(Map<K, V> map, K k9, V v10) {
        if (k9 == null || v10 == null) {
            return;
        }
        map.put(k9, v10);
    }

    public static void b(IOaidObserver iOaidObserver) {
        List<IOaidObserver> list = j;
        synchronized (list) {
            list.remove(iOaidObserver);
        }
    }

    public static void a(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (Throwable th) {
            LoggerImpl.global().error(1, "JSON put failed", th, new Object[0]);
        }
    }

    public void a() {
        if (this.f17623f.compareAndSet(false, true)) {
            a aVar = new a();
            String strI = com.mbridge.msdk.video.bt.component.e.i(new StringBuilder(), f17615i, "-query");
            if (TextUtils.isEmpty(strI)) {
                strI = "TrackerDr";
            }
            new Thread(new h5(aVar, strI), strI).start();
        }
    }
}
