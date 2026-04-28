package Za;

import com.unity3d.services.ads.gmascar.utils.ScarConstants;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class f0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f0 f8984c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final f0 f8985d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f0 f8986e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ f0[] f8987f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8989b;

    static {
        f0 f0Var = new f0("INVARIANT", 0, "", true);
        f8984c = f0Var;
        f0 f0Var2 = new f0("IN_VARIANCE", 1, ScarConstants.IN_SIGNAL_KEY, false);
        f8985d = f0Var2;
        f0 f0Var3 = new f0("OUT_VARIANCE", 2, "out", true);
        f8986e = f0Var3;
        f0[] f0VarArr = {f0Var, f0Var2, f0Var3};
        f8987f = f0VarArr;
        com.facebook.appevents.n.m(f0VarArr);
    }

    public f0(String str, int i7, String str2, boolean z3) {
        this.f8988a = str2;
        this.f8989b = z3;
    }

    public static f0 valueOf(String str) {
        return (f0) Enum.valueOf(f0.class, str);
    }

    public static f0[] values() {
        return (f0[]) f8987f.clone();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f8988a;
    }
}
