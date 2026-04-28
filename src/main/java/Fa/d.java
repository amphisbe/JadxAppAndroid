package Fa;

/* JADX INFO: loaded from: classes4.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3035a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3036b;

    public /* synthetic */ d(int i7, int i9) {
        this.f3035a = i7;
        this.f3036b = i9;
    }

    public static b a(d dVar) {
        return new b(dVar.f3035a + dVar.f3036b, 1);
    }

    public static b b() {
        return new b(0, 1);
    }
}
