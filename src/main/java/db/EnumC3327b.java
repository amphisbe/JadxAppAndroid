package db;

import com.facebook.appevents.n;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: db.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC3327b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC3327b f31166a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ EnumC3327b[] f31167b;

    static {
        EnumC3327b enumC3327b = new EnumC3327b("FOR_SUBTYPING", 0);
        f31166a = enumC3327b;
        EnumC3327b[] enumC3327bArr = {enumC3327b, new EnumC3327b("FOR_INCORPORATION", 1), new EnumC3327b("FROM_EXPRESSION", 2)};
        f31167b = enumC3327bArr;
        n.m(enumC3327bArr);
    }

    public static EnumC3327b valueOf(String str) {
        return (EnumC3327b) Enum.valueOf(EnumC3327b.class, str);
    }

    public static EnumC3327b[] values() {
        return (EnumC3327b[]) f31167b.clone();
    }
}
