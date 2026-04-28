package fa;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: fa.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3482b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3482b f31951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3482b f31952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ EnumC3482b[] f31953c;

    static {
        EnumC3482b enumC3482b = new EnumC3482b("JAVA", 0);
        f31951a = enumC3482b;
        EnumC3482b enumC3482b2 = new EnumC3482b("KOTLIN", 1);
        f31952b = enumC3482b2;
        EnumC3482b[] enumC3482bArr = {enumC3482b, enumC3482b2};
        f31953c = enumC3482bArr;
        com.facebook.appevents.n.m(enumC3482bArr);
    }

    public static EnumC3482b valueOf(String str) {
        return (EnumC3482b) Enum.valueOf(EnumC3482b.class, str);
    }

    public static EnumC3482b[] values() {
        return (EnumC3482b[]) f31953c.clone();
    }
}
