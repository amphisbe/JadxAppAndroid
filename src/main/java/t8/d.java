package t8;

import Za.O;
import android.R;
import android.view.View;
import android.view.ViewGroup;
import androidx.view.Lifecycle;
import com.facebook.login.j;
import r8.AbstractC4353b;

/* JADX INFO: loaded from: classes3.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37473a;

    public d(f fVar) {
        this.f37473a = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View viewFindViewById;
        f fVar = this.f37473a;
        fVar.f37479e = 3;
        fVar.k.handleLifecycleEvent(Lifecycle.Event.ON_STOP);
        if (fVar.f37475a == null) {
            return;
        }
        fVar.n();
        int i7 = AbstractC4353b.f36976a;
        S3.b bVar = (S3.b) fVar.f37475a.f8952g;
        if (bVar != null) {
            switch (bVar.f7258a) {
                case 0:
                    bVar.f7262e.invoke(fVar);
                    break;
                default:
                    bVar.f7262e.invoke(fVar);
                    break;
            }
        }
        fVar.f37475a.getClass();
        if (fVar.f37475a.f8948c && fVar.getWindowDecorView() != null && (viewFindViewById = fVar.getWindowDecorView().findViewById(R.id.content)) != null) {
            viewFindViewById.setFocusable(true);
            viewFindViewById.setFocusableInTouchMode(true);
        }
        O o9 = fVar.f37475a;
        if (o9 == null || !o9.f8948c) {
            j jVar = fVar.f37484l;
            if (jVar != null) {
                jVar.dismiss();
                return;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) fVar.getParent();
        if (viewGroup != null) {
            viewGroup.removeView(fVar);
        }
    }
}
