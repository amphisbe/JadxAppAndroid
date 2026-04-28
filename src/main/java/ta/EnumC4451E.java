package ta;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ta.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4451E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4451E f37525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4451E f37526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4451E f37527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4451E[] f37528d;

    static {
        EnumC4451E enumC4451E = new EnumC4451E("ONE_COLLECTION_PARAMETER", 0);
        f37525a = enumC4451E;
        EnumC4451E enumC4451E2 = new EnumC4451E("OBJECT_PARAMETER_NON_GENERIC", 1);
        f37526b = enumC4451E2;
        EnumC4451E enumC4451E3 = new EnumC4451E("OBJECT_PARAMETER_GENERIC", 2);
        f37527c = enumC4451E3;
        EnumC4451E[] enumC4451EArr = {enumC4451E, enumC4451E2, enumC4451E3};
        f37528d = enumC4451EArr;
        com.facebook.appevents.n.m(enumC4451EArr);
    }

    public static EnumC4451E valueOf(String str) {
        return (EnumC4451E) Enum.valueOf(EnumC4451E.class, str);
    }

    public static EnumC4451E[] values() {
        return (EnumC4451E[]) f37528d.clone();
    }
}
