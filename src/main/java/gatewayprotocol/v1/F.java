package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.OperativeEventRequestOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class F implements Internal.EnumLiteMap {
    @Override // com.google.protobuf.Internal.EnumLiteMap
    public final Internal.EnumLite findValueByNumber(int i7) {
        return OperativeEventRequestOuterClass.OperativeEventErrorType.forNumber(i7);
    }
}
