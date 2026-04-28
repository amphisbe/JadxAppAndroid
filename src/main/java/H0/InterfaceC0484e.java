package H0;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: renamed from: H0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC0484e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ByteBuffer f3604a = ByteBuffer.allocateDirect(0).order(ByteOrder.nativeOrder());

    C0482c a(C0482c c0482c);

    void flush();

    ByteBuffer getOutput();

    boolean isActive();

    boolean isEnded();

    void queueEndOfStream();

    void queueInput(ByteBuffer byteBuffer);

    void reset();
}
