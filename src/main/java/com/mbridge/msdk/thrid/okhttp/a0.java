package com.mbridge.msdk.thrid.okhttp;

import com.ss.ttvideoengine.TTVideoEngineInterface;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* JADX INFO: loaded from: classes3.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final a f28047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final Proxy f28048b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final InetSocketAddress f28049c;

    public a0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f28047a = aVar;
        this.f28048b = proxy;
        this.f28049c = inetSocketAddress;
    }

    public a a() {
        return this.f28047a;
    }

    public Proxy b() {
        return this.f28048b;
    }

    public boolean c() {
        return this.f28047a.f28046i != null && this.f28048b.type() == Proxy.Type.HTTP;
    }

    public InetSocketAddress d() {
        return this.f28049c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a0) {
            a0 a0Var = (a0) obj;
            if (a0Var.f28047a.equals(this.f28047a) && a0Var.f28048b.equals(this.f28048b) && a0Var.f28049c.equals(this.f28049c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f28049c.hashCode() + ((this.f28048b.hashCode() + ((this.f28047a.hashCode() + TTVideoEngineInterface.PLAYER_OPTION_ABR_STALL_PENALTY_PARAMETER) * 31)) * 31);
    }

    public String toString() {
        return "Route{" + this.f28049c + "}";
    }
}
