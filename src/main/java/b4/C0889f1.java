package b4;

import android.view.View;
import android.widget.FrameLayout;
import h0.AbstractC3574m;

/* JADX INFO: renamed from: b4.f1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0889f1 extends AbstractC3574m {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final /* synthetic */ int f11224r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final FrameLayout f11225s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f11226t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0889f1(View view, FrameLayout frameLayout, int i7) {
        super(view, 0, null);
        this.f11224r = i7;
        this.f11225s = frameLayout;
    }

    @Override // h0.AbstractC3574m
    public final void b() {
        switch (this.f11224r) {
            case 0:
                synchronized (this) {
                    this.f11226t = 0L;
                    break;
                }
                return;
            case 1:
                synchronized (this) {
                    this.f11226t = 0L;
                    break;
                }
                return;
            default:
                synchronized (this) {
                    this.f11226t = 0L;
                    break;
                }
                return;
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean d() {
        switch (this.f11224r) {
            case 0:
                synchronized (this) {
                    try {
                        return this.f11226t != 0;
                    } finally {
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.f11226t != 0;
                    } finally {
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.f11226t != 0;
                    } finally {
                    }
                }
        }
    }

    @Override // h0.AbstractC3574m
    public final boolean g(int i7, int i9, Object obj) {
        switch (this.f11224r) {
        }
        return false;
    }

    @Override // h0.AbstractC3574m
    public final boolean x(int i7, Object obj) {
        switch (this.f11224r) {
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0889f1(int i7, View view) {
        this(view, (FrameLayout) AbstractC3574m.f(view, 1, null)[0], 0);
        this.f11224r = i7;
        switch (i7) {
            case 2:
                this(view, (FrameLayout) AbstractC3574m.f(view, 1, null)[0], 2);
                this.f11226t = -1L;
                this.f11225s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11226t = 1L;
                    break;
                }
                i();
                return;
            default:
                this.f11226t = -1L;
                this.f11225s.setTag(null);
                v(view);
                synchronized (this) {
                    this.f11226t = 1L;
                    break;
                }
                i();
                return;
        }
    }
}
