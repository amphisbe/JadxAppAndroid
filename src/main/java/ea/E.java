package ea;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f31482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final E f31483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ E[] f31484c;

    static {
        E e2 = new E("DECLARED", 0);
        f31482a = e2;
        E e10 = new E("INHERITED", 1);
        f31483b = e10;
        E[] eArr = {e2, e10};
        f31484c = eArr;
        com.facebook.appevents.n.m(eArr);
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f31484c.clone();
    }
}
