package i;

import M.InterfaceC0572k;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import com.formal.shortsky.R;
import l.AbstractC3833b;
import l.InterfaceC3832a;

/* JADX INFO: loaded from: classes.dex */
public abstract class x extends d.q implements InterfaceC3655i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f33142d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final w f33143e;

    /* JADX WARN: Type inference failed for: r2v2, types: [i.w] */
    public x(Context context, int i7) {
        int i9;
        if (i7 == 0) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i9 = typedValue.resourceId;
        } else {
            i9 = i7;
        }
        super(context, i9);
        this.f33143e = new InterfaceC0572k() { // from class: i.w
            @Override // M.InterfaceC0572k
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f33141a.e(keyEvent);
            }
        };
        AbstractC3658l abstractC3658lD = d();
        if (i7 == 0) {
            TypedValue typedValue2 = new TypedValue();
            context.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            i7 = typedValue2.resourceId;
        }
        ((v) abstractC3658lD).f33112T = i7;
        abstractC3658lD.d();
    }

    @Override // d.q, android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        v vVar = (v) d();
        vVar.w();
        ((ViewGroup) vVar.f33094A.findViewById(android.R.id.content)).addView(view, layoutParams);
        vVar.f33127m.a(vVar.f33126l.getCallback());
    }

    public final AbstractC3658l d() {
        if (this.f33142d == null) {
            C1.G g10 = AbstractC3658l.f33052a;
            this.f33142d = new v(getContext(), getWindow(), this, this);
        }
        return this.f33142d;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        d().f();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return J4.i.d(this.f33143e, getWindow().getDecorView(), this, keyEvent);
    }

    public final boolean e(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i7) {
        v vVar = (v) d();
        vVar.w();
        return vVar.f33126l.findViewById(i7);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        d().b();
    }

    @Override // d.q, android.app.Dialog
    public void onCreate(Bundle bundle) {
        d().a();
        super.onCreate(bundle);
        d().d();
    }

    @Override // d.q, android.app.Dialog
    public final void onStop() {
        super.onStop();
        v vVar = (v) d();
        vVar.B();
        AbstractC3647a abstractC3647a = vVar.f33129o;
        if (abstractC3647a != null) {
            abstractC3647a.n(false);
        }
    }

    @Override // i.InterfaceC3655i
    public final void onSupportActionModeFinished(AbstractC3833b abstractC3833b) {
    }

    @Override // i.InterfaceC3655i
    public final void onSupportActionModeStarted(AbstractC3833b abstractC3833b) {
    }

    @Override // i.InterfaceC3655i
    public final AbstractC3833b onWindowStartingSupportActionMode(InterfaceC3832a interfaceC3832a) {
        return null;
    }

    @Override // d.q, android.app.Dialog
    public void setContentView(int i7) {
        d().i(i7);
    }

    @Override // android.app.Dialog
    public void setTitle(CharSequence charSequence) {
        super.setTitle(charSequence);
        d().l(charSequence);
    }

    @Override // d.q, android.app.Dialog
    public void setContentView(View view) {
        d().j(view);
    }

    @Override // d.q, android.app.Dialog
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        d().k(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i7) {
        super.setTitle(i7);
        d().l(getContext().getString(i7));
    }
}
