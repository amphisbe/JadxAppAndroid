package R0;

import java.io.EOFException;
import y0.C4655q;
import y0.InterfaceC4647i;

/* JADX INFO: loaded from: classes.dex */
public final class m implements E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f6875a = new byte[4096];

    @Override // R0.E
    public final void a(C4655q c4655q) {
    }

    @Override // R0.E
    public final int b(InterfaceC4647i interfaceC4647i, int i7, boolean z3) throws EOFException {
        byte[] bArr = this.f6875a;
        int i9 = interfaceC4647i.read(bArr, 0, Math.min(bArr.length, i7));
        if (i9 != -1) {
            return i9;
        }
        if (z3) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // R0.E
    public final void c(int i7, A0.u uVar) {
        uVar.z(i7);
    }

    @Override // R0.E
    public final void d(long j, int i7, int i9, int i10, D d9) {
    }
}
