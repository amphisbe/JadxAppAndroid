package ja;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: ja.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3720h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3720h f33471a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3720h[] f33472b;

    static {
        EnumC3720h enumC3720h = new EnumC3720h("FROM_DEPENDENCIES", 0);
        f33471a = enumC3720h;
        EnumC3720h[] enumC3720hArr = {enumC3720h, new EnumC3720h("FROM_CLASS_LOADER", 1), new EnumC3720h("FALLBACK", 2)};
        f33472b = enumC3720hArr;
        com.facebook.appevents.n.m(enumC3720hArr);
    }

    public static EnumC3720h valueOf(String str) {
        return (EnumC3720h) Enum.valueOf(EnumC3720h.class, str);
    }

    public static EnumC3720h[] values() {
        return (EnumC3720h[]) f33472b.clone();
    }
}
