package U;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a extends b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f7694a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f7695b = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String str, int i7) {
        super("android.credentials.GetCredentialException.TYPE_USER_CANCELED", str);
        switch (i7) {
            case 2:
                super("android.credentials.GetCredentialException.TYPE_INTERRUPTED", str);
                break;
            case 3:
            default:
                break;
            case 4:
                super("android.credentials.GetCredentialException.TYPE_UNKNOWN", str);
                break;
            case 5:
                super("android.credentials.GetCredentialException.TYPE_NO_CREDENTIAL", str);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(String type, String str) {
        super(type, str);
        Intrinsics.checkNotNullParameter(type, "type");
        if (type.length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public a(V.a domError, CharSequence charSequence) {
        Intrinsics.checkNotNullParameter(domError, "domError");
        String type = "androidx.credentials.TYPE_GET_PUBLIC_KEY_CREDENTIAL_DOM_EXCEPTION/".concat(domError.f7899a);
        Intrinsics.checkNotNullParameter(type, "type");
        super(type, charSequence);
        if (type.length() <= 0) {
            throw new IllegalArgumentException("type must not be empty");
        }
    }
}
