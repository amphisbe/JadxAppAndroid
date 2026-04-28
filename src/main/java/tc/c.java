package tc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f37702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f37703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f37704c;

    static {
        c cVar = new c("GET", 0);
        f37702a = cVar;
        c cVar2 = new c("HEAD", 1);
        c cVar3 = new c("POST", 2);
        f37703b = cVar3;
        f37704c = new c[]{cVar, cVar2, cVar3, new c("PUT", 3), new c("PATCH", 4), new c("DELETE", 5)};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f37704c.clone();
    }
}
