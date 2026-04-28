package ya;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ya.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4725b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4725b f39813a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4725b f39814b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4725b f39815c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4725b[] f39816d;

    static {
        EnumC4725b enumC4725b = new EnumC4725b("INFLEXIBLE", 0);
        f39813a = enumC4725b;
        EnumC4725b enumC4725b2 = new EnumC4725b("FLEXIBLE_UPPER_BOUND", 1);
        f39814b = enumC4725b2;
        EnumC4725b enumC4725b3 = new EnumC4725b("FLEXIBLE_LOWER_BOUND", 2);
        f39815c = enumC4725b3;
        EnumC4725b[] enumC4725bArr = {enumC4725b, enumC4725b2, enumC4725b3};
        f39816d = enumC4725bArr;
        n.m(enumC4725bArr);
    }

    public static EnumC4725b valueOf(String str) {
        return (EnumC4725b) Enum.valueOf(EnumC4725b.class, str);
    }

    public static EnumC4725b[] values() {
        return (EnumC4725b[]) f39816d.clone();
    }
}
