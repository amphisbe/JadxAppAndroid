package hc;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f32950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d f32951b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f32952c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ d[] f32953d;

    static {
        d dVar = new d("Unreported", 0);
        f32950a = dVar;
        d dVar2 = new d("Reporting", 1);
        f32951b = dVar2;
        d dVar3 = new d("Reported", 2);
        f32952c = dVar3;
        f32953d = new d[]{dVar, dVar2, dVar3};
    }

    public static d valueOf(String str) {
        return (d) Enum.valueOf(d.class, str);
    }

    public static d[] values() {
        return (d[]) f32953d.clone();
    }
}
