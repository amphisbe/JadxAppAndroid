package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.InitializationResponseOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class y implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f32409a = new y();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return InitializationResponseOuterClass.AdFormat.forNumber(i7) != null;
    }
}
