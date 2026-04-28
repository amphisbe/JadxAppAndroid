package T;

import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class n extends I2.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String jsonString, Bundle bundle, int i7) {
        super("android.credentials.TYPE_PASSWORD_CREDENTIAL", bundle);
        switch (i7) {
            case 1:
                super("androidx.credentials.TYPE_PUBLIC_KEY_CREDENTIAL", bundle);
                Intrinsics.checkNotNullParameter(jsonString, "jsonString");
                if (jsonString.length() != 0) {
                    try {
                        new JSONObject(jsonString);
                        return;
                    } catch (Exception unused) {
                    }
                }
                throw new IllegalArgumentException("authenticationResponseJson must not be empty, and must be a valid JSON");
            default:
                if (jsonString.length() <= 0) {
                    throw new IllegalArgumentException("password should not be empty");
                }
                return;
        }
    }
}
