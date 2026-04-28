package kotlinx.coroutines.android;

import android.os.Looper;
import java.util.List;
import kotlin.Metadata;
import ob.r0;
import pb.AbstractC4232c;
import pb.C4231b;
import tb.q;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lkotlinx/coroutines/android/AndroidDispatcherFactory;", "Ltb/q;", "<init>", "()V", "kotlinx-coroutines-android"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AndroidDispatcherFactory implements q {
    @Override // tb.q
    public String a() {
        return "For tests Dispatchers.setMain from kotlinx-coroutines-test module can be used";
    }

    @Override // tb.q
    public r0 b(List list) {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper != null) {
            return new C4231b(AbstractC4232c.a(mainLooper));
        }
        throw new IllegalStateException("The main looper is not available");
    }

    @Override // tb.q
    public int c() {
        return 1073741823;
    }
}
