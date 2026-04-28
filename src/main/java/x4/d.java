package x4;

import J9.A;
import W9.p;
import android.widget.TextView;
import b4.S1;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends P9.j implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f38703a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f38704b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, N9.d dVar) {
        super(2, dVar);
        this.f38704b = eVar;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new d(this.f38704b, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        ((d) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
        return O9.a.f6161a;
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f38703a;
        if (i7 != 0 && i7 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        I4.d.u(obj);
        do {
            e eVar = this.f38704b;
            long endTime = eVar.getEndTime() - (System.currentTimeMillis() / ((long) 1000));
            TextView textView = ((S1) eVar.getBinding()).f10969v;
            long jMax = Math.max(endTime, 0L);
            long j = 86400;
            long j9 = jMax / j;
            long j10 = jMax % j;
            long j11 = 60;
            String str = String.format("%dd:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(j9), Long.valueOf(j10 / j11), Long.valueOf(j10 % j11)}, 3));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            if (endTime < 0) {
                eVar.c();
            }
            this.f38703a = 1;
        } while (AbstractC4133C.k(500L, this) != aVar);
        return aVar;
    }
}
