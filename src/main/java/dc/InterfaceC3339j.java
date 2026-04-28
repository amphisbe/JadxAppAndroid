package dc;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: renamed from: dc.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public interface InterfaceC3339j extends J, ReadableByteChannel {
    byte[] D();

    String J(Charset charset);

    int L(y yVar);

    C3340k M();

    boolean N(long j, C3340k c3340k);

    InputStream V();

    boolean r(long j);

    byte readByte();

    int readInt();

    short readShort();

    void skip(long j);

    long t(InterfaceC3338i interfaceC3338i);

    void v(long j);

    C3340k x(long j);

    C3337h z();
}
