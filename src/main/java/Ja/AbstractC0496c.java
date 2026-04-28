package Ja;

import java.io.ByteArrayInputStream;
import java.io.IOException;

/* JADX INFO: renamed from: Ja.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC0496c implements w {
    static {
        int i7 = C0500g.f4547b;
    }

    public final AbstractC0495b b(ByteArrayInputStream byteArrayInputStream, C0500g c0500g) throws q {
        AbstractC0495b abstractC0495b;
        try {
            int i7 = byteArrayInputStream.read();
            if (i7 == -1) {
                abstractC0495b = null;
            } else {
                if ((i7 & 128) != 0) {
                    i7 &= 127;
                    int i9 = 7;
                    while (true) {
                        if (i9 >= 32) {
                            while (i9 < 64) {
                                int i10 = byteArrayInputStream.read();
                                if (i10 == -1) {
                                    throw q.a();
                                }
                                if ((i10 & 128) != 0) {
                                    i9 += 7;
                                }
                            }
                            throw new q("CodedInputStream encountered a malformed varint.");
                        }
                        int i11 = byteArrayInputStream.read();
                        if (i11 == -1) {
                            throw q.a();
                        }
                        i7 |= (i11 & 127) << i9;
                        if ((i11 & 128) == 0) {
                            break;
                        }
                        i9 += 7;
                    }
                }
                H0.v vVar = new H0.v(new C0494a(byteArrayInputStream, i7));
                AbstractC0495b abstractC0495b2 = (AbstractC0495b) a(vVar, c0500g);
                try {
                    vVar.b(0);
                    abstractC0495b = abstractC0495b2;
                } catch (q e2) {
                    e2.f4565a = abstractC0495b2;
                    throw e2;
                }
            }
            if (abstractC0495b == null || abstractC0495b.isInitialized()) {
                return abstractC0495b;
            }
            q qVar = new q(new A0.f().getMessage());
            qVar.f4565a = abstractC0495b;
            throw qVar;
        } catch (IOException e10) {
            throw new q(e10.getMessage());
        }
    }
}
