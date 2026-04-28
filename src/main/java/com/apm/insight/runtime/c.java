package com.apm.insight.runtime;

import com.apm.insight.CrashType;
import com.apm.insight.ICrashCallback;
import com.apm.insight.IOOMCallback;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ICrashCallback> f13270a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<ICrashCallback> f13271b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<ICrashCallback> f13272c = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<ICrashCallback> f13273d = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<IOOMCallback> f13274e = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: com.apm.insight.runtime.c$1, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f13275a;

        static {
            int[] iArr = new int[CrashType.values().length];
            f13275a = iArr;
            try {
                iArr[CrashType.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13275a[CrashType.ANR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13275a[CrashType.JAVA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13275a[CrashType.LAUNCH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13275a[CrashType.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public final void a(ICrashCallback iCrashCallback, CrashType crashType) {
        int i7 = AnonymousClass1.f13275a[crashType.ordinal()];
        if (i7 == 1) {
            this.f13270a.add(iCrashCallback);
            this.f13271b.add(iCrashCallback);
            this.f13272c.add(iCrashCallback);
            this.f13273d.add(iCrashCallback);
            return;
        }
        if (i7 == 2) {
            this.f13273d.add(iCrashCallback);
            return;
        }
        if (i7 == 3) {
            this.f13271b.add(iCrashCallback);
        } else if (i7 == 4) {
            this.f13270a.add(iCrashCallback);
        } else {
            if (i7 != 5) {
                return;
            }
            this.f13272c.add(iCrashCallback);
        }
    }

    public final void b(ICrashCallback iCrashCallback, CrashType crashType) {
        int i7 = AnonymousClass1.f13275a[crashType.ordinal()];
        if (i7 == 1) {
            this.f13270a.remove(iCrashCallback);
            this.f13271b.remove(iCrashCallback);
            this.f13272c.remove(iCrashCallback);
            this.f13273d.remove(iCrashCallback);
            return;
        }
        if (i7 == 2) {
            this.f13273d.remove(iCrashCallback);
            return;
        }
        if (i7 == 3) {
            this.f13271b.remove(iCrashCallback);
        } else if (i7 == 4) {
            this.f13270a.remove(iCrashCallback);
        } else {
            if (i7 != 5) {
                return;
            }
            this.f13272c.remove(iCrashCallback);
        }
    }

    public final List<ICrashCallback> c() {
        return this.f13271b;
    }

    public final List<ICrashCallback> d() {
        return this.f13272c;
    }

    public final List<ICrashCallback> e() {
        return this.f13273d;
    }

    public final void a(IOOMCallback iOOMCallback) {
        this.f13274e.add(iOOMCallback);
    }

    public final void b(IOOMCallback iOOMCallback) {
        this.f13274e.remove(iOOMCallback);
    }

    public final List<IOOMCallback> a() {
        return this.f13274e;
    }

    public final List<ICrashCallback> b() {
        return this.f13270a;
    }
}
