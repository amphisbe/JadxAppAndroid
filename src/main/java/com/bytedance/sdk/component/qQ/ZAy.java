package com.bytedance.sdk.component.qQ;

import android.os.Bundle;
import com.bytedance.sdk.component.ed.ZAy.CjQ;
import com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ys;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.bytedance.sdk.component.qQ.JXf.JXf;
import com.bytedance.sdk.component.qQ.ed.pc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes.dex */
public class ZAy {
    private static ys ZAy;
    private par ed;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.qQ.ZAy$ZAy, reason: collision with other inner class name */
    public static final class C0088ZAy {
        private Bundle HFI;
        private Set<String> ys;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        final List<CjQ> f18252pc = new ArrayList();
        int ZAy = 10000;
        int ed = 10000;
        int JXf = 10000;

        public C0088ZAy JXf(long j, TimeUnit timeUnit) {
            this.JXf = ZAy("timeout", j, timeUnit);
            return this;
        }

        public C0088ZAy ZAy(boolean z3) {
            return this;
        }

        public C0088ZAy ed(long j, TimeUnit timeUnit) {
            this.ed = ZAy("timeout", j, timeUnit);
            return this;
        }

        public C0088ZAy ZAy(long j, TimeUnit timeUnit) {
            this.ZAy = ZAy("timeout", j, timeUnit);
            return this;
        }

        public C0088ZAy ZAy(CjQ cjQ) {
            this.f18252pc.add(cjQ);
            return this;
        }

        private static int ZAy(String str, long j, TimeUnit timeUnit) {
            if (j < 0) {
                throw new IllegalArgumentException(AbstractC3879d.m(str, " < 0"));
            }
            if (timeUnit != null) {
                long millis = timeUnit.toMillis(j);
                if (millis > 2147483647L) {
                    throw new IllegalArgumentException(AbstractC3879d.m(str, " too large."));
                }
                if (millis != 0 || j <= 0) {
                    return (int) millis;
                }
                throw new IllegalArgumentException(AbstractC3879d.m(str, " too small."));
            }
            throw new NullPointerException("unit == null");
        }

        public ZAy ZAy() {
            return new ZAy(this);
        }
    }

    public static void ZAy() {
        JXf.ZAy(JXf.ZAy.DEBUG);
    }

    public static boolean ys() {
        ys ysVar = ZAy;
        if (ysVar == null) {
            return false;
        }
        return ysVar.ZAy();
    }

    public par HFI() {
        return this.ed;
    }

    public com.bytedance.sdk.component.qQ.ed.ed JXf() {
        return new com.bytedance.sdk.component.qQ.ed.ed(this.ed);
    }

    public pc ed() {
        return new pc(this.ed);
    }

    public com.bytedance.sdk.component.qQ.ed.ZAy pc() {
        return new com.bytedance.sdk.component.qQ.ed.ZAy(this.ed);
    }

    private ZAy(C0088ZAy c0088ZAy) {
        par.ZAy zAy = new par.ZAy();
        long j = c0088ZAy.ZAy;
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        par.ZAy zAyEd = zAy.ZAy(j, timeUnit).JXf(c0088ZAy.JXf, timeUnit).ed(c0088ZAy.ed, timeUnit);
        List<CjQ> list = c0088ZAy.f18252pc;
        if (list != null && list.size() > 0) {
            Iterator<CjQ> it = c0088ZAy.f18252pc.iterator();
            while (it.hasNext()) {
                zAyEd.ZAy(it.next());
            }
        }
        if (c0088ZAy.HFI != null) {
            Bundle unused = c0088ZAy.HFI;
        }
        Set unused2 = c0088ZAy.ys;
        this.ed = zAyEd.ZAy();
    }

    public static void ZAy(ys ysVar) {
        ZAy = ysVar;
    }
}
