package Ba;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b f587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ b[] f588d;

    static {
        b bVar = new b("PROPERTY", 0);
        f585a = bVar;
        b bVar2 = new b("BACKING_FIELD", 1);
        f586b = bVar2;
        b bVar3 = new b("DELEGATE_FIELD", 2);
        f587c = bVar3;
        b[] bVarArr = {bVar, bVar2, bVar3};
        f588d = bVarArr;
        com.facebook.appevents.n.m(bVarArr);
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) f588d.clone();
    }
}
