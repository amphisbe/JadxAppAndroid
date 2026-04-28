package D0;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public interface o {
    static long a(o oVar) {
        byte[] bArr = (byte[]) ((p) oVar).f1208b.get("exo_len");
        if (bArr != null) {
            return ByteBuffer.wrap(bArr).getLong();
        }
        return -1L;
    }
}
