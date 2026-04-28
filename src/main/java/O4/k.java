package O4;

import android.util.Log;
import com.kuaishou.weapon.p0.t;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* JADX INFO: loaded from: classes2.dex */
public final class k implements InvocationHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f6142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f6143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ReentrantLock f6144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Condition f6145d;

    public k(Object obj, Ref.ObjectRef objectRef, ReentrantLock reentrantLock, Condition condition) {
        this.f6142a = obj;
        this.f6143b = objectRef;
        this.f6144c = reentrantLock;
        this.f6145d = condition;
    }

    /* JADX WARN: Type inference failed for: r7v15, types: [T, java.lang.String] */
    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objects) {
        ReentrantLock reentrantLock = this.f6144c;
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(objects, "objects");
        try {
            if (Intrinsics.areEqual(method.getName(), "onChecksumsReady") && objects.length == 1) {
                Object obj2 = objects[0];
                if (obj2 instanceof List) {
                    for (Object obj3 : (List) obj2) {
                        if (obj3 != null) {
                            Method method2 = obj3.getClass().getMethod("getSplitName", null);
                            Intrinsics.checkNotNullExpressionValue(method2, "c.javaClass.getMethod(\"getSplitName\")");
                            Method method3 = obj3.getClass().getMethod("getType", null);
                            Intrinsics.checkNotNullExpressionValue(method3, "c.javaClass.getMethod(\"getType\")");
                            if (method2.invoke(obj3, null) == null && Intrinsics.areEqual(method3.invoke(obj3, null), this.f6142a)) {
                                Method method4 = obj3.getClass().getMethod("getValue", null);
                                Intrinsics.checkNotNullExpressionValue(method4, "c.javaClass.getMethod(\"getValue\")");
                                Object objInvoke = method4.invoke(obj3, null);
                                if (objInvoke == null) {
                                    throw new NullPointerException("null cannot be cast to non-null type kotlin.ByteArray");
                                }
                                this.f6143b.element = new BigInteger(1, (byte[]) objInvoke).toString(16);
                                reentrantLock.lock();
                                try {
                                    this.f6145d.signalAll();
                                    return null;
                                } finally {
                                    reentrantLock.unlock();
                                }
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            Log.d(t.f21487d, "Can't fetch checksum.", th);
        }
        return null;
    }
}
