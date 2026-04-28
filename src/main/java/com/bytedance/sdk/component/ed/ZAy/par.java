package com.bytedance.sdk.component.ed.ZAy;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class par implements Cloneable {
    public long HFI;
    public TimeUnit JXf;
    public List<CjQ> ZAy;
    public long ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    public long f18244pc;
    public TimeUnit qQ;
    public TimeUnit ys;

    public par(ZAy zAy) {
        this.ed = zAy.ed;
        this.f18244pc = zAy.f18245pc;
        this.HFI = zAy.HFI;
        List<CjQ> list = zAy.ZAy;
        this.JXf = zAy.JXf;
        this.ys = zAy.ys;
        this.qQ = zAy.qQ;
        this.ZAy = list;
    }

    public abstract ed ZAy(QgL qgL);

    public abstract pc ZAy();

    public ZAy ed() {
        return new ZAy(this);
    }

    public static final class ZAy {
        public long HFI;
        public TimeUnit JXf;
        public final List<CjQ> ZAy;
        public long ed;

        /* JADX INFO: renamed from: pc, reason: collision with root package name */
        public long f18245pc;
        public TimeUnit qQ;
        public TimeUnit ys;

        public ZAy() {
            this.ZAy = new ArrayList();
            this.ed = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.JXf = timeUnit;
            this.f18245pc = 10000L;
            this.ys = timeUnit;
            this.HFI = 10000L;
            this.qQ = timeUnit;
        }

        public ZAy JXf(long j, TimeUnit timeUnit) {
            this.HFI = j;
            this.qQ = timeUnit;
            return this;
        }

        public ZAy ZAy(long j, TimeUnit timeUnit) {
            this.ed = j;
            this.JXf = timeUnit;
            return this;
        }

        public ZAy ed(long j, TimeUnit timeUnit) {
            this.f18245pc = j;
            this.ys = timeUnit;
            return this;
        }

        public ZAy ZAy(CjQ cjQ) {
            this.ZAy.add(cjQ);
            return this;
        }

        public par ZAy() {
            return com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy.ZAy(this);
        }

        public ZAy(String str) {
            this.ZAy = new ArrayList();
            this.ed = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.JXf = timeUnit;
            this.f18245pc = 10000L;
            this.ys = timeUnit;
            this.HFI = 10000L;
            this.qQ = timeUnit;
        }

        public ZAy(par parVar) {
            this.ZAy = new ArrayList();
            this.ed = 10000L;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.JXf = timeUnit;
            this.f18245pc = 10000L;
            this.ys = timeUnit;
            this.HFI = 10000L;
            this.qQ = timeUnit;
            this.ed = parVar.ed;
            this.JXf = parVar.JXf;
            this.f18245pc = parVar.f18244pc;
            this.ys = parVar.ys;
            this.HFI = parVar.HFI;
            this.qQ = parVar.qQ;
        }
    }
}
