package com.bytedance.sdk.component.CjQ;

import android.os.SystemClock;
import com.bytedance.sdk.component.utils.GEA;

/* JADX INFO: loaded from: classes.dex */
class ed implements Comparable, Runnable {
    private long JXf;
    private CjQ ZAy;
    private ZAy ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private Thread f18116pc = null;

    public ed(CjQ cjQ, ZAy zAy) {
        this.JXf = 0L;
        this.ZAy = cjQ;
        this.ed = zAy;
        this.JXf = SystemClock.uptimeMillis();
    }

    private void ZAy(String str, String str2, long j) {
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj instanceof ed) {
            return this.ZAy.compareTo(((ed) obj).ZAy());
        }
        return 0;
    }

    public boolean equals(Object obj) {
        CjQ cjQ;
        return (obj instanceof ed) && (cjQ = this.ZAy) != null && cjQ.equals(((ed) obj).ZAy());
    }

    public int hashCode() {
        return this.ZAy.hashCode();
    }

    @Override // java.lang.Runnable
    public void run() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.f18116pc = Thread.currentThread();
        CjQ cjQ = this.ZAy;
        if (cjQ != null) {
            cjQ.run();
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (this.ed != null) {
            pc.ZAy();
        }
        if (GEA.ZAy()) {
            ZAy zAy = this.ed;
            if (zAy != null) {
                zAy.ZAy();
            }
            CjQ cjQ2 = this.ZAy;
            if (cjQ2 != null) {
                cjQ2.getName();
            }
            String strZAy = this.ed.ZAy();
            strZAy.getClass();
            switch (strZAy) {
                case "ad":
                case "init":
                    if (jUptimeMillis2 > 2000) {
                        ZAy zAy2 = this.ed;
                        String strZAy2 = zAy2 != null ? zAy2.ZAy() : "null";
                        CjQ cjQ3 = this.ZAy;
                        ZAy(strZAy2, cjQ3 != null ? cjQ3.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "io":
                    if (jUptimeMillis2 > 5000) {
                        ZAy zAy3 = this.ed;
                        String strZAy3 = zAy3 != null ? zAy3.ZAy() : "null";
                        CjQ cjQ4 = this.ZAy;
                        ZAy(strZAy3, cjQ4 != null ? cjQ4.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "log":
                    if (jUptimeMillis2 > 3000) {
                        ZAy zAy4 = this.ed;
                        String strZAy4 = zAy4 != null ? zAy4.ZAy() : "null";
                        CjQ cjQ5 = this.ZAy;
                        ZAy(strZAy4, cjQ5 != null ? cjQ5.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
                case "computation":
                    if (jUptimeMillis2 > 1000) {
                        ZAy zAy5 = this.ed;
                        String strZAy5 = zAy5 != null ? zAy5.ZAy() : "null";
                        CjQ cjQ6 = this.ZAy;
                        ZAy(strZAy5, cjQ6 != null ? cjQ6.getName() : "null", jUptimeMillis2);
                        break;
                    }
                    break;
            }
        }
    }

    public CjQ ZAy() {
        return this.ZAy;
    }
}
