package R0;

import y0.InterfaceC4647i;

/* JADX INFO: loaded from: classes.dex */
public interface o extends InterfaceC4647i {
    void advancePeekPosition(int i7);

    long getLength();

    long getPeekPosition();

    long getPosition();

    void peekFully(byte[] bArr, int i7, int i9);

    boolean peekFully(byte[] bArr, int i7, int i9, boolean z3);

    void readFully(byte[] bArr, int i7, int i9);

    boolean readFully(byte[] bArr, int i7, int i9, boolean z3);

    void resetPeekPosition();

    void skipFully(int i7);
}
