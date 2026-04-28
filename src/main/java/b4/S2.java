package b4;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import h0.AbstractC3574m;

/* JADX INFO: loaded from: classes2.dex */
public final class S2 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f10971r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f10972s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final TextView f10973t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ S2(View view, TextView textView, int i7) {
        super(view, 0, null);
        this.f10971r = i7;
        this.f10973t = textView;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        long j;
        switch (this.f10971r) {
            case 0:
                synchronized (this) {
                    j = this.f10972s;
                    this.f10972s = 0L;
                    break;
                }
                if ((j & 1) != 0) {
                    com.bumptech.glide.e.I(this.f10973t, "default_content");
                    return;
                }
                return;
            default:
                synchronized (this) {
                    this.f10972s = 0L;
                    break;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f10971r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f10972s != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f10972s != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f10971r) {
        }
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f10971r) {
        }
        return true;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public S2(View view) {
        this.f10971r = 0;
        Object[] objArrF = AbstractC3574m.f(view, 2, null);
        this(view, (TextView) objArrF[1], 0);
        this.f10972s = -1L;
        ((LinearLayout) objArrF[0]).setTag(null);
        this.f10973t.setTag(null);
        v(view);
        synchronized (this) {
            this.f10972s = 1L;
        }
        i();
    }
}
