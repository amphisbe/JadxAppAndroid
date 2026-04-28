package ba;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ba.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC0988E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC0988E f11829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC0988E f11830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC0988E f11831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC0988E[] f11832d;

    static {
        EnumC0988E enumC0988E = new EnumC0988E("INVARIANT", 0);
        f11829a = enumC0988E;
        EnumC0988E enumC0988E2 = new EnumC0988E("IN", 1);
        f11830b = enumC0988E2;
        EnumC0988E enumC0988E3 = new EnumC0988E("OUT", 2);
        f11831c = enumC0988E3;
        EnumC0988E[] enumC0988EArr = {enumC0988E, enumC0988E2, enumC0988E3};
        f11832d = enumC0988EArr;
        com.facebook.appevents.n.m(enumC0988EArr);
    }

    public static EnumC0988E valueOf(String str) {
        return (EnumC0988E) Enum.valueOf(EnumC0988E.class, str);
    }

    public static EnumC0988E[] values() {
        return (EnumC0988E[]) f11832d.clone();
    }
}
