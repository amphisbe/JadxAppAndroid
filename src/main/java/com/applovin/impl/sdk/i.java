package com.applovin.impl.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class i extends BroadcastReceiver implements AppLovinBroadcastManager.Receiver {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f15673h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Float f15674i = Float.valueOf(15.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AudioManager f15675a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f15676b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final k f15677c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f15678d = new HashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f15679e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f15680f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f15681g;

    public interface a {
        void a(int i7);
    }

    public i(k kVar) {
        this.f15677c = kVar;
        Context contextO = k.o();
        this.f15676b = contextO;
        this.f15675a = (AudioManager) contextO.getSystemService("audio");
    }

    public static boolean a(int i7) {
        return i7 == 0 || i7 == 1;
    }

    private void d() {
        this.f15677c.O();
        if (o.a()) {
            this.f15677c.O().a("AudioSessionManager", "Observing ringer mode...");
        }
        this.f15681g = f15673h;
        this.f15676b.registerReceiver(this, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_PAUSED));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter(SessionTracker.ACTION_APPLICATION_RESUMED));
    }

    private void e() {
        this.f15677c.O();
        if (o.a()) {
            this.f15677c.O().a("AudioSessionManager", "Stopping observation of mute switch state...");
        }
        this.f15676b.unregisterReceiver(this);
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public int c() {
        return this.f15675a.getRingerMode();
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if ("android.media.RINGER_MODE_CHANGED".equals(intent.getAction())) {
            b(this.f15675a.getRingerMode());
        }
    }

    private Float a() {
        if (this.f15675a == null) {
            return f15674i;
        }
        try {
            return Float.valueOf(r0.getStreamMaxVolume(3));
        } catch (Throwable th) {
            this.f15677c.O();
            if (o.a()) {
                this.f15677c.O().a("AudioSessionManager", "Unable to collect the maximum device volume", th);
            }
            return f15674i;
        }
    }

    public Float b() {
        if (this.f15675a == null) {
            return null;
        }
        try {
            return Float.valueOf(r0.getStreamVolume(3) / a().floatValue());
        } catch (Throwable th) {
            this.f15677c.O();
            if (o.a()) {
                this.f15677c.O().a("AudioSessionManager", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    @Override // com.applovin.impl.sdk.AppLovinBroadcastManager.Receiver
    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (SessionTracker.ACTION_APPLICATION_PAUSED.equals(action)) {
            this.f15680f = true;
            this.f15681g = this.f15675a.getRingerMode();
        } else if (SessionTracker.ACTION_APPLICATION_RESUMED.equals(action)) {
            this.f15680f = false;
            if (this.f15681g != this.f15675a.getRingerMode()) {
                this.f15681g = f15673h;
                b(this.f15675a.getRingerMode());
            }
        }
    }

    public void b(a aVar) {
        synchronized (this.f15679e) {
            try {
                if (this.f15678d.contains(aVar)) {
                    this.f15678d.remove(aVar);
                    if (this.f15678d.isEmpty()) {
                        e();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(a aVar) {
        synchronized (this.f15679e) {
            try {
                if (this.f15678d.contains(aVar)) {
                    return;
                }
                this.f15678d.add(aVar);
                if (this.f15678d.size() == 1) {
                    d();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private void b(int i7) {
        if (this.f15680f) {
            return;
        }
        this.f15677c.O();
        if (o.a()) {
            this.f15677c.O().a("AudioSessionManager", "Ringer mode is " + i7);
        }
        synchronized (this.f15679e) {
            try {
                Iterator it = this.f15678d.iterator();
                while (it.hasNext()) {
                    AppLovinSdkUtils.runOnUiThread(new D.m(i7, 4, (a) it.next()));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
