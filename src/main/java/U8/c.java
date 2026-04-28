package u8;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes3.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f37863a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f37864b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ c[] f37865c;

    static {
        c cVar = new c("Left", 0);
        f37863a = cVar;
        c cVar2 = new c("Right", 1);
        f37864b = cVar2;
        f37865c = new c[]{cVar, cVar2, new c("Top", 2), new c("Bottom", 3)};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f37865c.clone();
    }
}
