package D3;

import android.view.View;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TimeUnit f1422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ab.a f1423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1424d;

    public h(long j, TimeUnit unit, Ab.a block) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(block, "block");
        this.f1421a = j;
        this.f1422b = unit;
        this.f1423c = block;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f1424d > this.f1422b.toMillis(this.f1421a)) {
            this.f1424d = jCurrentTimeMillis;
            this.f1423c.invoke(v10);
        }
    }
}
