package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20897a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f20898b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f20899c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f20900d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f20901e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f20897a = context;
        this.f20898b = (AudioManager) context.getSystemService("audio");
        this.f20899c = aVar;
        this.f20900d = cVar;
    }

    private float a() {
        return this.f20899c.a(this.f20898b.getStreamVolume(3), this.f20898b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f20900d.a(this.f20901e);
    }

    public void c() {
        this.f20901e = a();
        b();
        this.f20897a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f20897a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3) {
        super.onChange(z3);
        float fA = a();
        if (a(fA)) {
            this.f20901e = fA;
            b();
        }
    }

    private boolean a(float f5) {
        return f5 != this.f20901e;
    }
}
