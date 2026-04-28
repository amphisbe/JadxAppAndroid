package dc;

import java.io.FileNotFoundException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public abstract class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final v f31240a;

    static {
        v vVar;
        try {
            Class.forName("java.nio.file.Files");
            vVar = new w();
        } catch (ClassNotFoundException unused) {
            vVar = new v();
        }
        f31240a = vVar;
        String str = A.f31173b;
        String property = System.getProperty("java.io.tmpdir");
        Intrinsics.checkNotNullExpressionValue(property, "getProperty(...)");
        B8.c.l(property, false);
        ClassLoader classLoader = ec.h.class.getClassLoader();
        Intrinsics.checkNotNullExpressionValue(classLoader, "getClassLoader(...)");
        new ec.h(classLoader);
    }

    public abstract void a(A a3);

    public final void b(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        a(path);
    }

    public final boolean c(A path) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        return f(path) != null;
    }

    public abstract List d(A a3);

    public final C3342m e(A path) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(this, "<this>");
        Intrinsics.checkNotNullParameter(path, "path");
        C3342m c3342mF = f(path);
        if (c3342mF != null) {
            return c3342mF;
        }
        throw new FileNotFoundException("no such file: " + path);
    }

    public abstract C3342m f(A a3);

    public abstract u g(A a3);

    public abstract H h(A a3);

    public abstract J i(A a3);
}
