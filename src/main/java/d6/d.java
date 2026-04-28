package D6;

import Gb.k;
import android.util.Log;
import com.mbridge.msdk.foundation.download.Command;
import com.vungle.ads.internal.VungleInternal;
import com.vungle.ads.internal.session.UnclosedAdDetector;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.NavigableSet;
import java.util.concurrent.Callable;
import v6.l;
import v6.p;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class d implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1487b;

    public /* synthetic */ d(Object obj, int i7) {
        this.f1486a = i7;
        this.f1487b = obj;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [J9.g, java.lang.Object] */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f1486a) {
            case 0:
                e eVar = (e) ((qc.c) this.f1487b).f36530c;
                g gVar = (g) eVar.f1489b;
                b bVar = (b) eVar.f1493f;
                String str = bVar.f1479b;
                w6.d.a(new k(6), w6.c.f38551g);
                try {
                    HashMap mapC = b.c(gVar);
                    com.facebook.applinks.a aVar = new com.facebook.applinks.a(str, mapC);
                    HashMap map = (HashMap) aVar.f19559d;
                    map.put(Command.HTTP_HEADER_USER_AGENT, "Crashlytics Android SDK/19.3.0");
                    map.put("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
                    b.a(aVar, gVar);
                    String str2 = "Requesting settings from " + str;
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", str2, null);
                    }
                    String str3 = "Settings query params were: " + mapC;
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", str3, null);
                    }
                    return bVar.d(aVar.D());
                } catch (IOException e2) {
                    Log.e("FirebaseCrashlytics", "Settings request failed.", e2);
                    return null;
                }
            case 1:
                return VungleInternal.m190getAvailableBidTokens$lambda3(this.f1487b);
            case 2:
                return UnclosedAdDetector.m232readUnclosedAdFromFile$lambda4((UnclosedAdDetector) this.f1487b);
            default:
                l lVar = ((p) this.f1487b).f38268g;
                lVar.getClass();
                w6.e.a();
                androidx.viewpager.widget.b bVar2 = lVar.f38241c;
                String str4 = (String) bVar2.f10326b;
                B6.e eVar2 = (B6.e) bVar2.f10327c;
                eVar2.getClass();
                boolean z3 = true;
                if (new File((File) eVar2.f548c, str4).exists()) {
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", "Found previous crash marker.", null);
                    }
                    String str5 = (String) bVar2.f10326b;
                    eVar2.getClass();
                    new File((File) eVar2.f548c, str5).delete();
                } else {
                    NavigableSet navigableSetC = ((B6.c) lVar.f38249m.f593b).c();
                    String str6 = navigableSetC.isEmpty() ? null : (String) navigableSetC.first();
                    if (str6 == null || !lVar.j.c(str6)) {
                        z3 = false;
                    }
                }
                return Boolean.valueOf(z3);
        }
    }
}
