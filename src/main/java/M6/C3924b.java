package m6;

import B8.c;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import n6.AbstractC4033a;
import n6.C4035c;
import n6.C4036d;
import n6.C4037e;
import n6.C4038f;

/* JADX INFO: renamed from: m6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3924b implements InterfaceC3923a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile C3924b f34514c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AppMeasurementSdk f34515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f34516b;

    public C3924b(AppMeasurementSdk appMeasurementSdk) {
        Preconditions.checkNotNull(appMeasurementSdk);
        this.f34515a = appMeasurementSdk;
        this.f34516b = new ConcurrentHashMap();
    }

    public final c a(String str, androidx.viewpager.widget.b bVar) {
        Object obj;
        Preconditions.checkNotNull(bVar);
        if (AbstractC4033a.f35009c.contains(str)) {
            return null;
        }
        boolean zIsEmpty = str.isEmpty();
        ConcurrentHashMap concurrentHashMap = this.f34516b;
        if (!zIsEmpty && concurrentHashMap.containsKey(str) && concurrentHashMap.get(str) != null) {
            return null;
        }
        boolean zEquals = AppMeasurement.FIAM_ORIGIN.equals(str);
        AppMeasurementSdk appMeasurementSdk = this.f34515a;
        if (zEquals) {
            C4036d c4036d = new C4036d();
            c4036d.f35014b = bVar;
            appMeasurementSdk.registerOnMeasurementEventListener(new C4035c(c4036d));
            c4036d.f35013a = new HashSet();
            obj = c4036d;
        } else if ("clx".equals(str)) {
            C4038f c4038f = new C4038f();
            c4038f.f35016a = bVar;
            appMeasurementSdk.registerOnMeasurementEventListener(new C4037e(c4038f));
            obj = c4038f;
        } else {
            obj = null;
        }
        if (obj == null) {
            return null;
        }
        concurrentHashMap.put(str, obj);
        return new c(29);
    }
}
