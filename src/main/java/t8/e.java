package t8;

import android.view.KeyEvent;
import android.view.View;

/* JADX INFO: loaded from: classes3.dex */
public final class e implements View.OnKeyListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f37474a;

    public e(f fVar) {
        this.f37474a = fVar;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i7, KeyEvent keyEvent) {
        return this.f37474a.p(i7, keyEvent);
    }
}
