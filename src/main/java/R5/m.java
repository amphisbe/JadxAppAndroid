package R5;

import M.AbstractC0561e0;
import M.P;
import android.view.View;
import com.formal.shortsky.R;
import h0.AbstractC3574m;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class m implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7048a;

    public /* synthetic */ m(int i7) {
        this.f7048a = i7;
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        switch (this.f7048a) {
            case 0:
                view.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                P.c(view);
                break;
            default:
                (view != null ? (AbstractC3574m) view.getTag(R.id.dataBinding) : null).f32520a.run();
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i7 = this.f7048a;
    }
}
