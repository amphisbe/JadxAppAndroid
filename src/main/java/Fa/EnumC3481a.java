package fa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fa.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3481a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3481a f31948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3481a f31949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3481a[] f31950c;

    static {
        EnumC3481a enumC3481a = new EnumC3481a("CALL_BY_NAME", 0);
        f31948a = enumC3481a;
        EnumC3481a enumC3481a2 = new EnumC3481a("POSITIONAL_CALL", 1);
        f31949b = enumC3481a2;
        EnumC3481a[] enumC3481aArr = {enumC3481a, enumC3481a2};
        f31950c = enumC3481aArr;
        com.facebook.appevents.n.m(enumC3481aArr);
    }

    public static EnumC3481a valueOf(String str) {
        return (EnumC3481a) Enum.valueOf(EnumC3481a.class, str);
    }

    public static EnumC3481a[] values() {
        return (EnumC3481a[]) f31950c.clone();
    }
}
