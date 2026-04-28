package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DeveloperConsentOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3533j implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3533j f32401a = new C3533j();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return DeveloperConsentOuterClass.DeveloperConsentType.forNumber(i7) != null;
    }
}
