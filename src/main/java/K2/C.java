package K2;

import android.webkit.SafeBrowsingResponse;
import dalvik.system.DelegateLastClassLoader;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class C {
    public static /* bridge */ /* synthetic */ SafeBrowsingResponse e(Object obj) {
        return (SafeBrowsingResponse) obj;
    }

    public static /* synthetic */ DelegateLastClassLoader f(ClassLoader classLoader, String str) {
        return new DelegateLastClassLoader(str, classLoader);
    }

    public static /* synthetic */ void g() {
    }
}
