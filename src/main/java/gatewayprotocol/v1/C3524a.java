package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.AdRequestOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3524a implements Internal.EnumLiteMap {
    @Override // com.google.protobuf.Internal.EnumLiteMap
    public final Internal.EnumLite findValueByNumber(int i7) {
        return AdRequestOuterClass.AdRequestType.forNumber(i7);
    }
}
