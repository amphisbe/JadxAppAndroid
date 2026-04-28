package com.bytedance.sdk.component.qQ.JXf;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private ZAy ZAy;
    private ed ed;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qQ.JXf.JXf$JXf, reason: collision with other inner class name */
    public static class C0087JXf {
        private static final JXf ZAy = new JXf();
    }

    public enum ZAy {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface ed {
    }

    public static void ZAy(ZAy zAy) {
        synchronized (JXf.class) {
            C0087JXf.ZAy.ZAy = zAy;
        }
    }

    private JXf() {
        this.ZAy = ZAy.OFF;
        this.ed = new com.bytedance.sdk.component.qQ.JXf.ed();
    }
}
