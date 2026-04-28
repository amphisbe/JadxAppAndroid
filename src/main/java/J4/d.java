package J4;

import android.hardware.SensorManager;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static SensorManager f4357c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static l f4358d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f4359e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f4362h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f4355a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f4356b = new m();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final AtomicBoolean f4360f = new AtomicBoolean(true);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicBoolean f4361g = new AtomicBoolean(false);

    public static final String a() {
        if (Y4.a.b(d.class)) {
            return null;
        }
        try {
            if (f4359e == null) {
                f4359e = UUID.randomUUID().toString();
            }
            String str = f4359e;
            if (str != null) {
                return str;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        } catch (Throwable th) {
            Y4.a.a(d.class, th);
            return null;
        }
    }
}
