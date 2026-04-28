package dc;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: renamed from: dc.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3338i extends H, WritableByteChannel {
    InterfaceC3338i A(String str);

    long B(J j);

    InterfaceC3338i C(long j);

    InterfaceC3338i F(C3340k c3340k);

    InterfaceC3338i T(int i7, int i9, byte[] bArr);

    @Override // dc.H, java.io.Flushable
    void flush();

    InterfaceC3338i write(byte[] bArr);

    InterfaceC3338i writeByte(int i7);

    InterfaceC3338i writeInt(int i7);

    InterfaceC3338i writeShort(int i7);

    C3337h z();
}
