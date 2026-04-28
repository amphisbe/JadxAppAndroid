package l5;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes2.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f34142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f34143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final c f34144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f34145d;

    static {
        c cVar = new c("DEFAULT", 0);
        f34142a = cVar;
        c cVar2 = new c("VERY_LOW", 1);
        f34143b = cVar2;
        c cVar3 = new c("HIGHEST", 2);
        f34144c = cVar3;
        f34145d = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f34145d.clone();
    }
}
