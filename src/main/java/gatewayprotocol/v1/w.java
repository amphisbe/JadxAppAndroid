package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class w implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final w f32408a = new w();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return DynamicDeviceInfoOuterClass.ConnectionType.forNumber(i7) != null;
    }
}
