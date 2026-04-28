package gatewayprotocol.v1;

import com.google.protobuf.Internal;
import gatewayprotocol.v1.AdRequestOuterClass;

/* JADX INFO: renamed from: gatewayprotocol.v1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3525b implements Internal.EnumVerifier {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C3525b f32397a = new C3525b();

    @Override // com.google.protobuf.Internal.EnumVerifier
    public final boolean isInRange(int i7) {
        return AdRequestOuterClass.AdRequestType.forNumber(i7) != null;
    }
}
