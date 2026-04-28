package com.kwai.network.a;

import android.graphics.BitmapFactory;

/* JADX INFO: loaded from: classes3.dex */
public class rb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f23184b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ib f23185c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final hb f23186d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final lb f23187e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ub f23188f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f23189g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f23190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BitmapFactory.Options f23191i;
    public final ha j;

    public rb(String str, String str2, String str3, ib ibVar, lb lbVar, ub ubVar, wa waVar, ha haVar) {
        this.f23183a = str;
        this.f23184b = str2;
        this.f23185c = ibVar;
        this.f23186d = waVar.d();
        this.f23187e = lbVar;
        this.f23188f = ubVar;
        this.f23189g = waVar.c();
        this.f23190h = waVar.e();
        BitmapFactory.Options options = new BitmapFactory.Options();
        this.f23191i = options;
        this.j = haVar;
        a(waVar.a(), options);
    }

    public final void a(BitmapFactory.Options options, BitmapFactory.Options options2) {
        options2.inDensity = options.inDensity;
        options2.inDither = options.inDither;
        options2.inInputShareable = options.inInputShareable;
        options2.inJustDecodeBounds = options.inJustDecodeBounds;
        options2.inPreferredConfig = options.inPreferredConfig;
        options2.inPurgeable = options.inPurgeable;
        options2.inSampleSize = options.inSampleSize;
        options2.inScaled = options.inScaled;
        options2.inScreenDensity = options.inScreenDensity;
        options2.inTargetDensity = options.inTargetDensity;
        options2.inTempStorage = options.inTempStorage;
        options2.inPreferQualityOverSpeed = options.inPreferQualityOverSpeed;
        options2.inBitmap = options.inBitmap;
        options2.inMutable = options.inMutable;
    }
}
