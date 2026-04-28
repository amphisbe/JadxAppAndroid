package com.kwai.network.a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public class xb implements vb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f23689a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ib f23690b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final lb f23691c;

    public xb(String str, ib ibVar, lb lbVar) {
        if (ibVar == null) {
            throw new IllegalArgumentException("imageSize must not be null");
        }
        if (lbVar == null) {
            throw new IllegalArgumentException("scaleType must not be null");
        }
        this.f23689a = str;
        this.f23690b = ibVar;
        this.f23691c = lbVar;
    }

    @Override // com.kwai.network.a.vb
    public boolean a() {
        return false;
    }

    @Override // com.kwai.network.a.vb
    public int b() {
        return TextUtils.isEmpty(this.f23689a) ? super.hashCode() : this.f23689a.hashCode();
    }

    @Override // com.kwai.network.a.vb
    public lb c() {
        return this.f23691c;
    }

    @Override // com.kwai.network.a.vb
    public View d() {
        return null;
    }

    @Override // com.kwai.network.a.vb
    public int e() {
        return this.f23690b.f22343a;
    }

    @Override // com.kwai.network.a.vb
    public int f() {
        return this.f23690b.f22344b;
    }

    @Override // com.kwai.network.a.vb
    public boolean a(Bitmap bitmap) {
        return true;
    }

    @Override // com.kwai.network.a.vb
    public boolean a(Drawable drawable) {
        return true;
    }
}
