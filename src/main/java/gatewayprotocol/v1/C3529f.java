package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.ClientInfoOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3529f implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3529f f32399a = new C3529f();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return ClientInfoOuterClass.Platform.forNumber(i7) != null;
    }
}
