package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DeveloperConsentOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3531h implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3531h f32400a = new C3531h();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return DeveloperConsentOuterClass.DeveloperConsentChoice.forNumber(i7) != null;
    }
}
