package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class G implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final G f32393a = new G();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return OperativeEventRequestOuterClass.OperativeEventErrorType.forNumber(i7) != null;
    }
}
