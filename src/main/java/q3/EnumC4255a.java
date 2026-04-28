package q3;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: q3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC4255a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4255a f36194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4255a f36195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC4255a[] f36196c;

    static {
        EnumC4255a enumC4255a = new EnumC4255a("REQUEST", 0);
        f36194a = enumC4255a;
        EnumC4255a enumC4255a2 = new EnumC4255a("RESPONSE", 1);
        f36195b = enumC4255a2;
        EnumC4255a[] enumC4255aArr = {enumC4255a, enumC4255a2};
        f36196c = enumC4255aArr;
        com.facebook.appevents.n.m(enumC4255aArr);
    }

    public static EnumC4255a valueOf(String str) {
        return (EnumC4255a) Enum.valueOf(EnumC4255a.class, str);
    }

    public static EnumC4255a[] values() {
        return (EnumC4255a[]) f36196c.clone();
    }
}
