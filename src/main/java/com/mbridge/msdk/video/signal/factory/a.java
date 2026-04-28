package com.mbridge.msdk.video.signal.factory;

import com.mbridge.msdk.video.signal.c;
import com.mbridge.msdk.video.signal.d;
import com.mbridge.msdk.video.signal.f;
import com.mbridge.msdk.video.signal.g;
import com.mbridge.msdk.video.signal.i;
import com.mbridge.msdk.video.signal.impl.e;
import com.mbridge.msdk.video.signal.impl.h;
import com.mbridge.msdk.video.signal.j;

/* JADX INFO: loaded from: classes3.dex */
public class a implements IJSFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.mbridge.msdk.video.signal.b f30260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected d f30261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected j f30262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected g f30263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected f f30264e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected i f30265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected c f30266g;

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public com.mbridge.msdk.video.signal.b getActivityProxy() {
        if (this.f30260a == null) {
            this.f30260a = new com.mbridge.msdk.video.signal.impl.b();
        }
        return this.f30260a;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public i getIJSRewardVideoV1() {
        if (this.f30265f == null) {
            this.f30265f = new com.mbridge.msdk.video.signal.impl.g();
        }
        return this.f30265f;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public c getJSBTModule() {
        if (this.f30266g == null) {
            this.f30266g = new com.mbridge.msdk.video.signal.impl.c();
        }
        return this.f30266g;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public d getJSCommon() {
        if (this.f30261b == null) {
            this.f30261b = new com.mbridge.msdk.video.signal.impl.d();
        }
        return this.f30261b;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public f getJSContainerModule() {
        if (this.f30264e == null) {
            this.f30264e = new e();
        }
        return this.f30264e;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public g getJSNotifyProxy() {
        if (this.f30263d == null) {
            this.f30263d = new com.mbridge.msdk.video.signal.impl.f();
        }
        return this.f30263d;
    }

    @Override // com.mbridge.msdk.video.signal.factory.IJSFactory
    public j getJSVideoModule() {
        if (this.f30262c == null) {
            this.f30262c = new h();
        }
        return this.f30262c;
    }
}
