package p0;

import java.nio.ByteBuffer;
import q0.C4234a;

/* JADX INFO: renamed from: p0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4182k {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ThreadLocal f35783d = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Y1.h f35785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile int f35786c = 0;

    public C4182k(Y1.h hVar, int i7) {
        this.f35785b = hVar;
        this.f35784a = i7;
    }

    public final int a(int i7) {
        C4234a c4234aC = c();
        int iA = c4234aC.a(16);
        if (iA == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) c4234aC.f5383d;
        int i9 = iA + c4234aC.f5380a;
        return byteBuffer.getInt((i7 * 4) + byteBuffer.getInt(i9) + i9 + 4);
    }

    public final int b() {
        C4234a c4234aC = c();
        int iA = c4234aC.a(16);
        if (iA == 0) {
            return 0;
        }
        int i7 = iA + c4234aC.f5380a;
        return ((ByteBuffer) c4234aC.f5383d).getInt(((ByteBuffer) c4234aC.f5383d).getInt(i7) + i7);
    }

    public final C4234a c() {
        ThreadLocal threadLocal = f35783d;
        C4234a c4234a = (C4234a) threadLocal.get();
        if (c4234a == null) {
            c4234a = new C4234a();
            threadLocal.set(c4234a);
        }
        q0.b bVar = (q0.b) this.f35785b.f8618b;
        int iA = bVar.a(6);
        if (iA != 0) {
            int i7 = iA + bVar.f5380a;
            int i9 = (this.f35784a * 4) + ((ByteBuffer) bVar.f5383d).getInt(i7) + i7 + 4;
            int i10 = ((ByteBuffer) bVar.f5383d).getInt(i9) + i9;
            ByteBuffer byteBuffer = (ByteBuffer) bVar.f5383d;
            c4234a.f5383d = byteBuffer;
            if (byteBuffer != null) {
                c4234a.f5380a = i10;
                int i11 = i10 - byteBuffer.getInt(i10);
                c4234a.f5381b = i11;
                c4234a.f5382c = ((ByteBuffer) c4234a.f5383d).getShort(i11);
            } else {
                c4234a.f5380a = 0;
                c4234a.f5381b = 0;
                c4234a.f5382c = 0;
            }
        }
        return c4234a;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        sb2.append(", id:");
        C4234a c4234aC = c();
        int iA = c4234aC.a(4);
        sb2.append(Integer.toHexString(iA != 0 ? ((ByteBuffer) c4234aC.f5383d).getInt(iA + c4234aC.f5380a) : 0));
        sb2.append(", codepoints:");
        int iB = b();
        for (int i7 = 0; i7 < iB; i7++) {
            sb2.append(Integer.toHexString(a(i7)));
            sb2.append(" ");
        }
        return sb2.toString();
    }
}
