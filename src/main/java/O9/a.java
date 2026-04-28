package O9;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f6161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6162b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f6163c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f6164d;

    static {
        a aVar = new a("COROUTINE_SUSPENDED", 0);
        f6161a = aVar;
        a aVar2 = new a("UNDECIDED", 1);
        f6162b = aVar2;
        a aVar3 = new a("RESUMED", 2);
        f6163c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f6164d = aVarArr;
        n.m(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f6164d.clone();
    }
}
