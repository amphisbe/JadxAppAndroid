package com.pgl.ssdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import com.kuaishou.security.kste.logic.util.PerfUtils;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile l0 f30672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f30673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Integer> f30674c = new ArrayList();

    private l0(Context context) {
        this.f30673b = null;
        this.f30673b = context;
    }

    public static l0 a(Context context) {
        if (f30672a == null) {
            synchronized (l0.class) {
                try {
                    if (f30672a == null) {
                        f30672a = new l0(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f30672a;
    }

    public int b() {
        Intent intentRegisterReceiver = this.f30673b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return 0;
        }
        return intentRegisterReceiver.getIntExtra("plugged", 0);
    }

    public int c() {
        if (this.f30673b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) == null) {
            return 0;
        }
        return Math.round(((r0.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, 0) / r0.getIntExtra(TextureRenderKeys.KEY_IS_SCALE, 0)) * 100.0f) * 10.0f) / 10;
    }

    public synchronized String d() {
        if (this.f30674c.size() <= 0) {
            return PerfUtils.NATIVE_SECURITY_SESSION_ID;
        }
        return String.valueOf(this.f30674c.get(r0.size() - 1).intValue() % 10000);
    }

    public synchronized String e() {
        return new JSONArray((Collection) this.f30674c).toString();
    }

    @SuppressLint({"DefaultLocale"})
    public int f() {
        int iC;
        int iB = 0;
        try {
            synchronized (this) {
                iB = b();
                iC = c();
            }
            return (iB * 10000) + iC;
        } catch (Exception unused) {
            return iB * 10000;
        }
    }

    public void a() {
        int iF = f();
        if (iF == -1) {
            return;
        }
        this.f30674c.add(Integer.valueOf(iF));
        try {
            int size = this.f30674c.size();
            if (size > 20) {
                ArrayList arrayList = new ArrayList(this.f30674c.subList(size - 10, size));
                this.f30674c.clear();
                this.f30674c = arrayList;
            }
        } catch (Throwable unused) {
        }
    }
}
