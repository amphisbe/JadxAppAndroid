package Ya;

import D2.F;
import R0.G;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;
import mb.u;

/* JADX INFO: loaded from: classes4.dex */
public class l implements o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f8685d = u.o0(l.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b f8686e = new b("NO_LOCKS", a.f8667a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n f8687a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a f8688b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8689c;

    public l(String str) {
        this(str, new G(new ReentrantLock()));
    }

    public static void e(AssertionError assertionError) {
        StackTraceElement[] stackTrace = assertionError.getStackTrace();
        int length = stackTrace.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i7 = -1;
                break;
            } else if (!stackTrace[i7].getClassName().startsWith(f8685d)) {
                break;
            } else {
                i7++;
            }
        }
        List listSubList = Arrays.asList(stackTrace).subList(i7, length);
        assertionError.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
    }

    public final i a(W9.a aVar) {
        return new i(this, aVar);
    }

    public final e b(W9.l lVar) {
        return new e(this, new ConcurrentHashMap(3, 1.0f, 2), lVar, 1);
    }

    public final j c(W9.l lVar) {
        return new j(this, new ConcurrentHashMap(3, 1.0f, 2), lVar);
    }

    public F d(Object obj, String str) {
        StringBuilder sb2 = new StringBuilder("Recursion detected ");
        sb2.append(str);
        sb2.append(obj == null ? "" : com.mbridge.msdk.video.bt.component.e.g(obj, "on input: "));
        sb2.append(" under ");
        sb2.append(this);
        AssertionError assertionError = new AssertionError(sb2.toString());
        e(assertionError);
        throw assertionError;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(getClass().getSimpleName());
        sb2.append("@");
        sb2.append(Integer.toHexString(hashCode()));
        sb2.append(" (");
        return com.mbridge.msdk.video.bt.component.e.i(sb2, this.f8689c, ")");
    }

    public l(String str, n nVar) {
        a aVar = a.f8668b;
        this.f8687a = nVar;
        this.f8688b = aVar;
        this.f8689c = str;
    }
}
