package b0;

import J9.j;
import K9.F;
import com.google.android.gms.fido.fido2.api.common.ErrorCode;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: b0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0825a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f10443a;

    static {
        j[] pairs = {new j(ErrorCode.UNKNOWN_ERR, new V.a(26)), new j(ErrorCode.ABORT_ERR, new V.a(0)), new j(ErrorCode.ATTESTATION_NOT_PRIVATE_ERR, new V.a(16)), new j(ErrorCode.CONSTRAINT_ERR, new V.a(1)), new j(ErrorCode.DATA_ERR, new V.a(3)), new j(ErrorCode.INVALID_STATE_ERR, new V.a(10)), new j(ErrorCode.ENCODING_ERR, new V.a(4)), new j(ErrorCode.NETWORK_ERR, new V.a(12)), new j(ErrorCode.NOT_ALLOWED_ERR, new V.a(14)), new j(ErrorCode.NOT_SUPPORTED_ERR, new V.a(17)), new j(ErrorCode.SECURITY_ERR, new V.a(22)), new j(ErrorCode.TIMEOUT_ERR, new V.a(24))};
        Intrinsics.checkNotNullParameter(pairs, "pairs");
        LinkedHashMap destination = new LinkedHashMap(F.A(12));
        Intrinsics.checkNotNullParameter(pairs, "<this>");
        Intrinsics.checkNotNullParameter(destination, "destination");
        F.G(destination, pairs);
        f10443a = destination;
    }
}
