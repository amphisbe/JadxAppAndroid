package com.bytedance.sdk.component.JEb.ZAy;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static volatile ZAy ed;
    private volatile ed ZAy;

    private ZAy() {
    }

    public static ZAy ZAy() {
        if (ed == null) {
            synchronized (ZAy.class) {
                try {
                    if (ed == null) {
                        ed = new ZAy();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ed;
    }

    public ed ed() {
        return this.ZAy;
    }

    public void ZAy(ed edVar) {
        this.ZAy = edVar;
    }
}
