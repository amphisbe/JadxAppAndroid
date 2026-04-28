package L0;

import java.io.IOException;

/* JADX INFO: renamed from: L0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0533e extends IOException {
    /* JADX WARN: Illegal instructions before constructor call */
    public C0533e(int i7) {
        String str = i7 != 0 ? i7 != 1 ? i7 != 2 ? "unknown" : "start exceeds end" : "not seekable to start" : "invalid period count";
        super(str.length() != 0 ? "Illegal clipping: ".concat(str) : new String("Illegal clipping: "));
    }
}
