package com.mbridge.msdk.mbsignalcommon.mraid;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static double f26677f = -1.0d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f26678a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AudioManager f26679b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f26680c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private b f26681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private a f26682e;

    public static class a extends BroadcastReceiver {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private WeakReference<d> f26683a;

        public a(d dVar) {
            this.f26683a = new WeakReference<>(dVar);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            d dVar;
            b bVarB;
            if (!"android.media.VOLUME_CHANGED_ACTION".equals(intent.getAction()) || intent.getIntExtra("android.media.EXTRA_VOLUME_STREAM_TYPE", -1) != 3 || (dVar = this.f26683a.get()) == null || (bVarB = dVar.b()) == null) {
                return;
            }
            double dA = dVar.a();
            if (dA >= 0.0d) {
                bVarB.a(dA);
            }
        }
    }

    public interface b {
        void a(double d9);
    }

    public d(Context context) {
        this.f26678a = context;
        this.f26679b = (AudioManager) context.getApplicationContext().getSystemService("audio");
    }

    public double a() {
        AudioManager audioManager = this.f26679b;
        int streamMaxVolume = audioManager != null ? audioManager.getStreamMaxVolume(3) : -1;
        AudioManager audioManager2 = this.f26679b;
        double streamVolume = (((double) (audioManager2 != null ? audioManager2.getStreamVolume(3) : -1)) * 100.0d) / ((double) streamMaxVolume);
        f26677f = streamVolume;
        return streamVolume;
    }

    public b b() {
        return this.f26681d;
    }

    public void c() {
        if (this.f26678a != null) {
            this.f26682e = new a(this);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.media.VOLUME_CHANGED_ACTION");
            this.f26678a.registerReceiver(this.f26682e, intentFilter);
            this.f26680c = true;
        }
    }

    public void d() {
        Context context;
        if (!this.f26680c || (context = this.f26678a) == null) {
            return;
        }
        try {
            context.unregisterReceiver(this.f26682e);
            this.f26681d = null;
            this.f26680c = false;
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(b bVar) {
        this.f26681d = bVar;
    }
}
