package R1;

import java.lang.reflect.InvocationTargetException;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f6954a;

    static {
        x mVar;
        try {
            mVar = new A4.i((WebViewProviderFactoryBoundaryInterface) fc.a.d(WebViewProviderFactoryBoundaryInterface.class, AbstractC4550a.j()), 24);
        } catch (ClassNotFoundException unused) {
            mVar = new m();
        } catch (IllegalAccessException e2) {
            throw new RuntimeException(e2);
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        } catch (InvocationTargetException e11) {
            throw new RuntimeException(e11);
        }
        f6954a = mVar;
    }
}
