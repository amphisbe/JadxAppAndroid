package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class v implements Internal.EnumLiteMap {
    @Override // com.google.protobuf.Internal.EnumLiteMap
    public final Internal.EnumLite findValueByNumber(int i7) {
        return DynamicDeviceInfoOuterClass.ConnectionType.forNumber(i7);
    }
}
