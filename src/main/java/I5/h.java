package I5;

import Za.O;
import android.R;
import android.content.res.TypedArray;
import android.os.Message;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import i.C3652f;
import l.AbstractC3833b;
import m.C3890o;
import n.i1;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4049b;

    public /* synthetic */ h(Object obj, int i7) {
        this.f4048a = i7;
        this.f4049b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Message message;
        Message message2;
        Message message3;
        switch (this.f4048a) {
            case 0:
                m mVar = (m) this.f4049b;
                if (mVar.j && mVar.isShowing()) {
                    if (!mVar.f4063l) {
                        TypedArray typedArrayObtainStyledAttributes = mVar.getContext().obtainStyledAttributes(new int[]{R.attr.windowCloseOnTouchOutside});
                        mVar.k = typedArrayObtainStyledAttributes.getBoolean(0, true);
                        typedArrayObtainStyledAttributes.recycle();
                        mVar.f4063l = true;
                    }
                    if (mVar.k) {
                        mVar.cancel();
                    }
                    break;
                }
                break;
            case 1:
                com.google.android.material.datepicker.l lVar = (com.google.android.material.datepicker.l) this.f4049b;
                int i7 = lVar.f20223I;
                if (i7 == 2) {
                    lVar.e(1);
                } else if (i7 == 1) {
                    lVar.e(2);
                }
                break;
            case 2:
                C3652f c3652f = (C3652f) this.f4049b;
                Message messageObtain = (view != c3652f.f33034i || (message3 = c3652f.k) == null) ? (view != c3652f.f33035l || (message2 = c3652f.f33037n) == null) ? (view != c3652f.f33038o || (message = c3652f.f33040q) == null) ? null : Message.obtain(message) : Message.obtain(message2) : Message.obtain(message3);
                if (messageObtain != null) {
                    messageObtain.sendToTarget();
                }
                c3652f.f33024E.obtainMessage(1, c3652f.f33027b).sendToTarget();
                break;
            case 3:
                ((k5.k) this.f4049b).f33912g.showPrivacyActivity();
                break;
            case 4:
                ((AbstractC3833b) this.f4049b).a();
                break;
            case 5:
                i1 i1Var = ((Toolbar) this.f4049b).f9380M;
                C3890o c3890o = i1Var == null ? null : i1Var.f34742b;
                if (c3890o != null) {
                    c3890o.collapseActionView();
                }
                break;
            default:
                t8.h hVar = (t8.h) this.f4049b;
                O o9 = hVar.f37475a;
                if (o9 != null) {
                    S3.b bVar = (S3.b) o9.f8952g;
                    if (bVar != null) {
                        bVar.getClass();
                    }
                    if (((Boolean) hVar.f37475a.f8950e) != null) {
                        hVar.c();
                    }
                }
                break;
        }
    }
}
