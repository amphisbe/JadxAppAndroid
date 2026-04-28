package P6;

import android.util.Log;
import com.google.firebase.components.ComponentRegistrar;
import java.lang.reflect.InvocationTargetException;
import p6.l;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class b implements O6.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6355a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f6356b;

    public /* synthetic */ b(Object obj, int i7) {
        this.f6355a = i7;
        this.f6356b = obj;
    }

    @Override // O6.b
    public final Object get() {
        switch (this.f6355a) {
            case 0:
                return new Q6.b((k6.g) this.f6356b);
            case 1:
                String str = (String) this.f6356b;
                try {
                    Class<?> cls = Class.forName(str);
                    if (ComponentRegistrar.class.isAssignableFrom(cls)) {
                        return (ComponentRegistrar) cls.getDeclaredConstructor(null).newInstance(null);
                    }
                    throw new l("Class " + str + " is not an instance of com.google.firebase.components.ComponentRegistrar");
                } catch (ClassNotFoundException unused) {
                    Log.w("ComponentDiscovery", "Class " + str + " is not an found.");
                    return null;
                } catch (IllegalAccessException e2) {
                    throw new l(AbstractC4549a.g("Could not instantiate ", str, "."), e2);
                } catch (InstantiationException e10) {
                    throw new l(AbstractC4549a.g("Could not instantiate ", str, "."), e10);
                } catch (NoSuchMethodException e11) {
                    throw new l(Z1.a.l("Could not instantiate ", str), e11);
                } catch (InvocationTargetException e12) {
                    throw new l(Z1.a.l("Could not instantiate ", str), e12);
                }
            default:
                return (ComponentRegistrar) this.f6356b;
        }
    }
}
