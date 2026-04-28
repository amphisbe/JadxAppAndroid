package com.bytedance.applog.log;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbsSingleton<T> {
    private volatile T mInstance;

    public abstract T create(Object... objArr);

    public final T get(Object... objArr) {
        if (this.mInstance == null) {
            synchronized (this) {
                try {
                    if (this.mInstance == null) {
                        this.mInstance = create(objArr);
                    }
                } finally {
                }
            }
        }
        return this.mInstance;
    }
}
