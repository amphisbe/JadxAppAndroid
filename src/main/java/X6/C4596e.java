package x6;

import java.io.IOException;
import n7.C4041c;

/* JADX INFO: renamed from: x6.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C4596e implements InterfaceC4601j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C4041c f38754c = new C4041c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f38755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f38756b;

    public C4596e(B6.e eVar) {
        this.f38755a = eVar;
        this.f38756b = f38754c;
    }

    @Override // x6.InterfaceC4601j
    public void b(C4600i c4600i, int i7) throws IOException {
        int[] iArr = (int[]) this.f38756b;
        try {
            c4600i.read((byte[]) this.f38755a, iArr[0], i7);
            iArr[0] = iArr[0] + i7;
        } finally {
            c4600i.close();
        }
    }

    public C4596e(byte[] bArr, int[] iArr) {
        this.f38755a = bArr;
        this.f38756b = iArr;
    }
}
