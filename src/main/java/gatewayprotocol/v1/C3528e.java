package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.ClientInfoOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3528e implements Internal.EnumLiteMap {
    @Override // com.google.protobuf.Internal.EnumLiteMap
    public final Internal.EnumLite findValueByNumber(int i7) {
        return ClientInfoOuterClass.Platform.forNumber(i7);
    }
}
