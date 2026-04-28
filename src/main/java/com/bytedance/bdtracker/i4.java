package com.bytedance.bdtracker;

/* JADX INFO: loaded from: classes.dex */
public abstract class i4<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T f17613a;

    public abstract T a(Object... objArr);

    public final T b(Object... objArr) {
        if (this.f17613a == null) {
            synchronized (this) {
                try {
                    if (this.f17613a == null) {
                        this.f17613a = a(objArr);
                    }
                } finally {
                }
            }
        }
        return this.f17613a;
    }
}
