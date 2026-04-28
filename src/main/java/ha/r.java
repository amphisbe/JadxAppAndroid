package ha;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class r {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final r f32931b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f32932c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f32933d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f32934e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ r[] f32935f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Ia.f f32936a;

    static {
        r rVar = new r("UBYTEARRAY", 0, com.facebook.appevents.g.o("kotlin/UByteArray", false));
        f32931b = rVar;
        r rVar2 = new r("USHORTARRAY", 1, com.facebook.appevents.g.o("kotlin/UShortArray", false));
        f32932c = rVar2;
        r rVar3 = new r("UINTARRAY", 2, com.facebook.appevents.g.o("kotlin/UIntArray", false));
        f32933d = rVar3;
        r rVar4 = new r("ULONGARRAY", 3, com.facebook.appevents.g.o("kotlin/ULongArray", false));
        f32934e = rVar4;
        r[] rVarArr = {rVar, rVar2, rVar3, rVar4};
        f32935f = rVarArr;
        com.facebook.appevents.n.m(rVarArr);
    }

    public r(String str, int i7, Ia.b bVar) {
        this.f32936a = bVar.f();
    }

    public static r valueOf(String str) {
        return (r) Enum.valueOf(r.class, str);
    }

    public static r[] values() {
        return (r[]) f32935f.clone();
    }
}
