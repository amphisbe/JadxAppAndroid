package H2;

import java.io.File;

/* JADX INFO: renamed from: H2.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0490c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3740a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3741b;

    public /* synthetic */ C0490c(Object obj, int i7) {
        this.f3740a = i7;
        this.f3741b = obj;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        switch (this.f3740a) {
            case 0:
                return true;
            case 1:
                return obj.toString().startsWith("data:image");
            default:
                return true;
        }
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        switch (this.f3740a) {
            case 0:
                byte[] bArr = (byte[]) obj;
                return new p(new W2.b(bArr), new l(1, bArr, (z) this.f3741b));
            case 1:
                return new p(new W2.b(obj), new C2.b(1, obj.toString(), (z) this.f3741b));
            default:
                File file = (File) obj;
                return new p(new W2.b(file), new C2.b(2, file, (z) this.f3741b));
        }
    }
}
