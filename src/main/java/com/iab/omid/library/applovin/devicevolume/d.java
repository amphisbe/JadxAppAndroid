package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends ContentObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f20768a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioManager f20769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final a f20770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final c f20771d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f20772e;

    public d(Handler handler, Context context, a aVar, c cVar) {
        super(handler);
        this.f20768a = context;
        this.f20769b = (AudioManager) context.getSystemService("audio");
        this.f20770c = aVar;
        this.f20771d = cVar;
    }

    private float a() {
        return this.f20770c.a(this.f20769b.getStreamVolume(3), this.f20769b.getStreamMaxVolume(3));
    }

    private void b() {
        this.f20771d.a(this.f20772e);
    }

    public void c() {
        this.f20772e = a();
        b();
        this.f20768a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    public void d() {
        this.f20768a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z3) {
        super.onChange(z3);
        float fA = a();
        if (a(fA)) {
            this.f20772e = fA;
            b();
        }
    }

    private boolean a(float f5) {
        return f5 != this.f20772e;
    }
}
