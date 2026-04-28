package H2;

import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public final class A implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f3731b = new A(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3732a;

    public /* synthetic */ A(int i7) {
        this.f3732a = i7;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        switch (this.f3732a) {
            case 0:
                return true;
            case 1:
                return true;
            default:
                return false;
        }
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        switch (this.f3732a) {
            case 0:
                return new p(new W2.b(obj), new C0491d(obj, 1));
            case 1:
                File file = (File) obj;
                return new p(new W2.b(file), new C0491d(file, 0));
            default:
                return null;
        }
    }
}
