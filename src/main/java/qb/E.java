package qb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f36453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ E[] f36454b;

    static {
        E e2 = new E("FIXED_PERIOD", 0);
        E e10 = new E("FIXED_DELAY", 1);
        f36453a = e10;
        E[] eArr = {e2, e10};
        f36454b = eArr;
        com.facebook.appevents.n.m(eArr);
    }

    public static E valueOf(String str) {
        return (E) Enum.valueOf(E.class, str);
    }

    public static E[] values() {
        return (E[]) f36454b.clone();
    }
}
