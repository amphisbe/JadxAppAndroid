package com.google.gson;

/* JADX INFO: loaded from: classes3.dex */
public final class v extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c7.l f20690a = new c7.l(false);

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof v) && ((v) obj).f20690a.equals(this.f20690a));
    }

    public final int hashCode() {
        return this.f20690a.hashCode();
    }
}
