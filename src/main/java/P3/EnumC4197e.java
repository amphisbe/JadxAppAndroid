package p3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: p3.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4197e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4197e f35935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4197e f35936b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4197e[] f35937c;

    static {
        EnumC4197e enumC4197e = new EnumC4197e("TEXT", 0);
        f35935a = enumC4197e;
        EnumC4197e enumC4197e2 = new EnumC4197e("HAR", 1);
        f35936b = enumC4197e2;
        EnumC4197e[] enumC4197eArr = {enumC4197e, enumC4197e2};
        f35937c = enumC4197eArr;
        com.facebook.appevents.n.m(enumC4197eArr);
    }

    public static EnumC4197e valueOf(String str) {
        return (EnumC4197e) Enum.valueOf(EnumC4197e.class, str);
    }

    public static EnumC4197e[] values() {
        return (EnumC4197e[]) f35937c.clone();
    }
}
