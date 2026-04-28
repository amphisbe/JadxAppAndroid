package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.TransactionEventRequestOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class M implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final M f32396a = new M();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return TransactionEventRequestOuterClass.TransactionState.forNumber(i7) != null;
    }
}
