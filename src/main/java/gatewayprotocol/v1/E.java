package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.NativeConfigurationOuterClass;

/* JADX INFO: loaded from: classes4.dex */
public final class E implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final E f32392a = new E();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return NativeConfigurationOuterClass.ShowCompletionState.forNumber(i7) != null;
    }
}
