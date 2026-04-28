package Q4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import b5.AbstractBinderC0973b;
import b5.C0972a;
import b5.InterfaceC0974c;
import com.facebook.ads.internal.util.common.FbValidationUtils;
import com.facebook.internal.AbstractC3008o;
import com.facebook.v;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final g f6701a = new g();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f6702b;

    public final Intent a(Context context) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager != null) {
                Intent intent = new Intent("ReceiverService");
                intent.setPackage(FbValidationUtils.FB_PACKAGE);
                if (packageManager.resolveService(intent, 0) != null && AbstractC3008o.a(context, FbValidationUtils.FB_PACKAGE)) {
                    return intent;
                }
                Intent intent2 = new Intent("ReceiverService");
                intent2.setPackage(FbValidationUtils.DEBUG_FB_PACKAGE);
                if (packageManager.resolveService(intent2, 0) != null) {
                    if (AbstractC3008o.a(context, FbValidationUtils.DEBUG_FB_PACKAGE)) {
                        return intent2;
                    }
                }
            }
            return null;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final f b(d dVar, String str, List list) {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            f fVar = f.f6698b;
            Context contextA = v.a();
            Intent intentA = a(contextA);
            if (intentA == null) {
                return fVar;
            }
            e eVar = new e();
            boolean zBindService = contextA.bindService(intentA, eVar, 1);
            f fVar2 = f.f6699c;
            try {
                if (zBindService) {
                    try {
                        eVar.f6695a.await(5L, TimeUnit.SECONDS);
                        IBinder iBinder = eVar.f6696b;
                        if (iBinder != null) {
                            InterfaceC0974c interfaceC0974cB = AbstractBinderC0973b.b(iBinder);
                            Bundle bundleA = c.a(dVar, str, list);
                            if (bundleA != null) {
                                ((C0972a) interfaceC0974cB).b(bundleA);
                                Intrinsics.stringPlus("Successfully sent events to the remote service: ", bundleA);
                            }
                            fVar = f.f6697a;
                        }
                        contextA.unbindService(eVar);
                        return fVar;
                    } catch (RemoteException unused) {
                        v vVar = v.f19952a;
                        contextA.unbindService(eVar);
                        return fVar2;
                    } catch (InterruptedException unused2) {
                        v vVar2 = v.f19952a;
                        contextA.unbindService(eVar);
                        return fVar2;
                    }
                }
                return fVar2;
            } catch (Throwable th) {
                contextA.unbindService(eVar);
                v vVar3 = v.f19952a;
                throw th;
            }
        } catch (Throwable th2) {
            Y4.a.a(this, th2);
            return null;
        }
    }
}
