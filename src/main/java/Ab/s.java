package ab;

import Za.AbstractC0664c;
import Za.C0677p;
import Za.N;
import Za.e0;
import kotlin.jvm.internal.Intrinsics;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public abstract class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f9159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o f9160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f9161c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final p f9162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ s[] f9163e;

    static {
        q qVar = new q();
        f9159a = qVar;
        o oVar = new o();
        f9160b = oVar;
        r rVar = new r();
        f9161c = rVar;
        p pVar = new p();
        f9162d = pVar;
        s[] sVarArr = {qVar, oVar, rVar, pVar};
        f9163e = sVarArr;
        com.facebook.appevents.n.m(sVarArr);
    }

    public static s b(e0 type) {
        Intrinsics.checkNotNullParameter(type, "<this>");
        if (type.m0()) {
            return f9160b;
        }
        if (type instanceof C0677p) {
        }
        Intrinsics.checkNotNullParameter(type, "type");
        return AbstractC0664c.h(com.bumptech.glide.c.g(false, true, C0723m.f9156a, null, null, 24), AbstractC0664c.m(type), N.f8942b) ? f9162d : f9161c;
    }

    public static s valueOf(String str) {
        return (s) Enum.valueOf(s.class, str);
    }

    public static s[] values() {
        return (s[]) f9163e.clone();
    }

    public abstract s a(e0 e0Var);
}
