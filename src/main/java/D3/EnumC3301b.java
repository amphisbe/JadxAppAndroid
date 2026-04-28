package d3;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: d3.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class EnumC3301b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3301b f30992a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC3301b f30993b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC3301b f30994c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC3301b[] f30995d;

    static {
        EnumC3301b enumC3301b = new EnumC3301b("Requested", 0);
        f30992a = enumC3301b;
        EnumC3301b enumC3301b2 = new EnumC3301b("Complete", 1);
        f30993b = enumC3301b2;
        EnumC3301b enumC3301b3 = new EnumC3301b("Failed", 2);
        f30994c = enumC3301b3;
        EnumC3301b[] enumC3301bArr = {enumC3301b, enumC3301b2, enumC3301b3};
        f30995d = enumC3301bArr;
        n.m(enumC3301bArr);
    }

    public static EnumC3301b valueOf(String str) {
        return (EnumC3301b) Enum.valueOf(EnumC3301b.class, str);
    }

    public static EnumC3301b[] values() {
        return (EnumC3301b[]) f30995d.clone();
    }
}
