package w3;

import android.view.View;
import k0.n;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: w3.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class ViewOnClickListenerC4553c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f38454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f38455b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f38456c;

    public ViewOnClickListenerC4553c(long j, n block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.f38454a = j;
        this.f38455b = block;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View v10) {
        Intrinsics.checkNotNullParameter(v10, "v");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f38456c > this.f38454a) {
            this.f38456c = jCurrentTimeMillis;
            this.f38455b.invoke(v10);
        }
    }
}
