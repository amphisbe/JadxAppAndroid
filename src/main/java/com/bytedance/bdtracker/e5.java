package com.bytedance.bdtracker;

/* JADX INFO: loaded from: classes.dex */
public abstract class e5<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public volatile T f17555a;

    public abstract T a(Object... objArr);

    public final T b(Object... objArr) {
        if (this.f17555a == null) {
            synchronized (this) {
                try {
                    if (this.f17555a == null) {
                        this.f17555a = a(objArr);
                    }
                } finally {
                }
            }
        }
        return this.f17555a;
    }
}
