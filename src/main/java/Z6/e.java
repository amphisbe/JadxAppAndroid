package Z6;

import X6.C0639b;
import java.util.regex.Pattern;
import k0.InterfaceC3743i;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P6.e f8874a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.facebook.applinks.a f8875b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J9.n f8876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final xb.c f8877d;

    public e(N9.i backgroundDispatcher, P6.e firebaseInstallationsApi, C0639b appInfo, com.facebook.applinks.a configsFetcher, InterfaceC3743i dataStore) {
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.checkNotNullParameter(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.checkNotNullParameter(appInfo, "appInfo");
        Intrinsics.checkNotNullParameter(configsFetcher, "configsFetcher");
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        this.f8874a = firebaseInstallationsApi;
        this.f8875b = configsFetcher;
        this.f8876c = C8.a.l(new Ab.f(dataStore, 8));
        this.f8877d = xb.d.a();
    }

    public static String c(String input) {
        Pattern patternM = com.mbridge.msdk.video.bt.component.e.m("/", "pattern", "/", "compile(...)", "nativePattern");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter("", "replacement");
        String strReplaceAll = patternM.matcher(input).replaceAll("");
        Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public final Boolean a() {
        g gVar = b().f8914b;
        if (gVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sessionConfigs");
            gVar = null;
        }
        return gVar.f8883a;
    }

    public final o b() {
        return (o) this.f8876c.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b7 A[Catch: all -> 0x0052, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:43:0x00ab, B:45:0x00b7, B:46:0x00bd, B:35:0x0085, B:37:0x008f, B:40:0x009a), top: B:57:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00bd A[Catch: all -> 0x0052, TRY_LEAVE, TryCatch #0 {all -> 0x0052, blocks: (B:21:0x004e, B:43:0x00ab, B:45:0x00b7, B:46:0x00bd, B:35:0x0085, B:37:0x008f, B:40:0x009a), top: B:57:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r2v11, types: [xb.a] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object d(N9.d r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 349
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: Z6.e.d(N9.d):java.lang.Object");
    }
}
