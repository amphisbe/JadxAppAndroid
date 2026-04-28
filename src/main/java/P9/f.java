package P9;

import android.os.Build;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Method f6384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Method f6385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Method f6386c;

    public /* synthetic */ f(Method method, Method method2, Method method3) {
        this.f6384a = method;
        this.f6385b = method2;
        this.f6386c = method3;
    }

    public static void a() {
        if (Build.VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }
}
