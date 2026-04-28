package U8;

import com.bytedance.crash.Ensure;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f7847a = false;

    public static void a() {
        if (f7847a) {
            return;
        }
        try {
            Ensure.getInstance();
            f7847a = true;
        } catch (Throwable unused) {
            f7847a = false;
        }
    }
}
