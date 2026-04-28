package l;

import M.C0581o0;
import android.view.View;
import android.view.animation.BaseInterpolator;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BaseInterpolator f34102c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public P4.f f34103d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f34104e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f34101b = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final k f34105f = new k(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f34100a = new ArrayList();

    public final void a() {
        if (this.f34104e) {
            Iterator it = this.f34100a.iterator();
            while (it.hasNext()) {
                ((C0581o0) it.next()).b();
            }
            this.f34104e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f34104e) {
            return;
        }
        for (C0581o0 c0581o0 : this.f34100a) {
            long j = this.f34101b;
            if (j >= 0) {
                c0581o0.c(j);
            }
            BaseInterpolator baseInterpolator = this.f34102c;
            if (baseInterpolator != null && (view = (View) c0581o0.f5546a.get()) != null) {
                view.animate().setInterpolator(baseInterpolator);
            }
            if (this.f34103d != null) {
                c0581o0.d(this.f34105f);
            }
            View view2 = (View) c0581o0.f5546a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f34104e = true;
    }
}
