package ta;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ta.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4449C {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4449C f37515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4449C f37516c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final EnumC4449C f37517d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ EnumC4449C[] f37518e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f37519a;

    static {
        EnumC4449C enumC4449C = new EnumC4449C("IGNORE", 0, "ignore");
        f37515b = enumC4449C;
        EnumC4449C enumC4449C2 = new EnumC4449C("WARN", 1, "warn");
        f37516c = enumC4449C2;
        EnumC4449C enumC4449C3 = new EnumC4449C("STRICT", 2, "strict");
        f37517d = enumC4449C3;
        EnumC4449C[] enumC4449CArr = {enumC4449C, enumC4449C2, enumC4449C3};
        f37518e = enumC4449CArr;
        com.facebook.appevents.n.m(enumC4449CArr);
    }

    public EnumC4449C(String str, int i7, String str2) {
        this.f37519a = str2;
    }

    public static EnumC4449C valueOf(String str) {
        return (EnumC4449C) Enum.valueOf(EnumC4449C.class, str);
    }

    public static EnumC4449C[] values() {
        return (EnumC4449C[]) f37518e.clone();
    }
}
