package J0;

import A0.A;
import android.media.MediaCodec;

/* JADX INFO: loaded from: classes.dex */
public class m extends E0.d {
    /* JADX WARN: Illegal instructions before constructor call */
    public m(IllegalStateException illegalStateException, n nVar) {
        String strValueOf = String.valueOf(nVar == null ? null : nVar.f4230a);
        super(strValueOf.length() != 0 ? "Decoder failed: ".concat(strValueOf) : new String("Decoder failed: "), illegalStateException);
        if (A.f7a < 21 || !(illegalStateException instanceof MediaCodec.CodecException)) {
            return;
        }
        ((MediaCodec.CodecException) illegalStateException).getDiagnosticInfo();
    }
}
