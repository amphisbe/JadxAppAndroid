package Gb;

import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class i extends FunctionReferenceImpl implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3427a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(int i7) {
        super(2, Z.c.f8720c, Z.a.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0);
        this.f3427a = i7;
        switch (i7) {
            case 2:
                super(2, Z.c.f8720c, Z.a.class, "getCredentialExceptionTypeToException", "getCredentialExceptionTypeToException$credentials_play_services_auth_release(Ljava/lang/String;Ljava/lang/String;)Landroidx/credentials/exceptions/GetCredentialException;", 0);
                break;
            default:
                break;
        }
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        switch (this.f3427a) {
            case 0:
                Cb.g p02 = (Cb.g) obj;
                int iIntValue = ((Number) obj2).intValue();
                Intrinsics.checkNotNullParameter(p02, "p0");
                j jVar = (j) this.receiver;
                jVar.getClass();
                boolean z3 = !p02.i(iIntValue) && p02.g(iIntValue).b();
                jVar.f3429b = z3;
                break;
            case 1:
                ((Z.a) this.receiver).getClass();
                break;
            default:
                ((Z.a) this.receiver).getClass();
                break;
        }
        return Z.a.a((String) obj, (String) obj2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i(int i7, Object obj, Class cls, String str, String str2, int i9) {
        super(i7, obj, cls, str, str2, i9);
        this.f3427a = 0;
    }
}
