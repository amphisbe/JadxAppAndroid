package com.mbridge.msdk.tracker.network;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28868a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28869b;

    public g(String str, String str2) {
        this.f28868a = str;
        this.f28869b = str2;
    }

    public final String a() {
        return this.f28868a;
    }

    public final String b() {
        return this.f28869b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f28868a, gVar.f28868a) && TextUtils.equals(this.f28869b, gVar.f28869b);
    }

    public int hashCode() {
        return this.f28869b.hashCode() + (this.f28868a.hashCode() * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Header[name=");
        sb2.append(this.f28868a);
        sb2.append(",value=");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f28869b, "]");
    }
}
