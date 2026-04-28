package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class p implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f32405a = new p();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return DiagnosticEventRequestOuterClass.DiagnosticEventType.forNumber(i7) != null;
    }
}
