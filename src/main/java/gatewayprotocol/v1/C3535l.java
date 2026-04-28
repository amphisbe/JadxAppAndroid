package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DiagnosticEventRequestOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3535l implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3535l f32402a = new C3535l();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return DiagnosticEventRequestOuterClass.DiagnosticAdType.forNumber(i7) != null;
    }
}
