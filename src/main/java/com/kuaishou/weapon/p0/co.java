package com.kuaishou.weapon.p0;

import android.os.Build;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public class co {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static co f21236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static co f21237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static co f21238c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f21239d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f21240e;

    public enum a {
        DWORD(4),
        QWORD(8);


        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f21244c;

        a(int i7) {
            this.f21244c = i7;
        }
    }

    static {
        c();
    }

    public static void c() {
        co coVar;
        long j;
        co coVar2;
        f21236a = new co();
        f21237b = new co();
        f21238c = new co();
        co coVar3 = f21237b;
        a aVar = a.DWORD;
        coVar3.a(aVar);
        int i7 = Build.VERSION.SDK_INT;
        if (cp.a()) {
            co coVar4 = f21236a;
            a aVar2 = a.QWORD;
            coVar4.a(aVar2);
            f21238c.a(aVar2);
            j = 32;
            switch (i7) {
                case 26:
                case 27:
                    f21236a.a(40L);
                    coVar2 = f21238c;
                    coVar2.a(j);
                    break;
                case 28:
                case 29:
                    coVar = f21236a;
                    coVar.a(j);
                    f21238c.a(24L);
                    break;
                default:
                    throw new RuntimeException(AbstractC4549a.e(i7, "API LEVEL: ", " is not supported now : ("));
            }
        } else {
            f21236a.a(aVar);
            f21238c.a(aVar);
            switch (i7) {
                case 26:
                case 27:
                    coVar = f21236a;
                    j = 28;
                    coVar.a(j);
                    f21238c.a(24L);
                    break;
                case 28:
                case 29:
                    f21236a.a(24L);
                    coVar2 = f21238c;
                    j = 20;
                    coVar2.a(j);
                    break;
                default:
                    throw new RuntimeException(AbstractC4549a.e(i7, "API LEVEL: ", " is not supported now : ("));
            }
        }
        f21237b.a(4L);
    }

    public long a() {
        return this.f21239d;
    }

    public a b() {
        return this.f21240e;
    }

    public void a(long j) {
        this.f21239d = j;
    }

    public void a(a aVar) {
        this.f21240e = aVar;
    }
}
