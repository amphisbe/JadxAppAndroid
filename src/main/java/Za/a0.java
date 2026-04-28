package Za;

import com.google.android.gms.stats.CodePackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a0 f8965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a0 f8966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ a0[] f8967c;

    static {
        a0 a0Var = new a0("SUPERTYPE", 0);
        f8965a = a0Var;
        a0 a0Var2 = new a0(CodePackage.COMMON, 1);
        f8966b = a0Var2;
        a0[] a0VarArr = {a0Var, a0Var2};
        f8967c = a0VarArr;
        com.facebook.appevents.n.m(a0VarArr);
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) f8967c.clone();
    }
}
