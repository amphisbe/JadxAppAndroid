package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.ClientInfoOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3527d implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3527d f32398a = new C3527d();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return ClientInfoOuterClass.MediationProvider.forNumber(i7) != null;
    }
}
