package qb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: renamed from: qb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class EnumC4291a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumC4291a f36456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumC4291a f36457b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final EnumC4291a f36458c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ EnumC4291a[] f36459d;

    static {
        EnumC4291a enumC4291a = new EnumC4291a("SUSPEND", 0);
        f36456a = enumC4291a;
        EnumC4291a enumC4291a2 = new EnumC4291a("DROP_OLDEST", 1);
        f36457b = enumC4291a2;
        EnumC4291a enumC4291a3 = new EnumC4291a("DROP_LATEST", 2);
        f36458c = enumC4291a3;
        EnumC4291a[] enumC4291aArr = {enumC4291a, enumC4291a2, enumC4291a3};
        f36459d = enumC4291aArr;
        com.facebook.appevents.n.m(enumC4291aArr);
    }

    public static EnumC4291a valueOf(String str) {
        return (EnumC4291a) Enum.valueOf(EnumC4291a.class, str);
    }

    public static EnumC4291a[] values() {
        return (EnumC4291a[]) f36459d.clone();
    }
}
