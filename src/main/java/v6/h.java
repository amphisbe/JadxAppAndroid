package v6;

import android.util.Log;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final B6.b f38224d = new B6.b(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final B6.a f38225e = new B6.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B6.e f38226a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f38227b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f38228c = null;

    public h(B6.e eVar) {
        this.f38226a = eVar;
    }

    public static void a(B6.e eVar, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            eVar.b(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e2) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e2);
        }
    }
}
