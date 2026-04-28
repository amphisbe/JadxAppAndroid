package Y3;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f8624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f8625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f8626c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ a[] f8627d;

    static {
        a aVar = new a("EXPANDED", 0);
        f8624a = aVar;
        a aVar2 = new a("COLLAPSED", 1);
        f8625b = aVar2;
        a aVar3 = new a("IDLE", 2);
        f8626c = aVar3;
        a[] aVarArr = {aVar, aVar2, aVar3};
        f8627d = aVarArr;
        n.m(aVarArr);
    }

    public static a valueOf(String str) {
        return (a) Enum.valueOf(a.class, str);
    }

    public static a[] values() {
        return (a[]) f8627d.clone();
    }
}
