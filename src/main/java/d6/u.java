package d6;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.formal.shortsky.R;

/* JADX INFO: loaded from: classes3.dex */
public final class u extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f31145e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public EditText f31146f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final B4.e f31147g;

    public u(m mVar, int i7) {
        super(mVar);
        this.f31145e = R.drawable.design_password_eye;
        this.f31147g = new B4.e(this, 8);
        if (i7 != 0) {
            this.f31145e = i7;
        }
    }

    @Override // d6.n
    public final void b() {
        q();
    }

    @Override // d6.n
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // d6.n
    public final int d() {
        return this.f31145e;
    }

    @Override // d6.n
    public final View.OnClickListener f() {
        return this.f31147g;
    }

    @Override // d6.n
    public final boolean k() {
        return true;
    }

    @Override // d6.n
    public final boolean l() {
        EditText editText = this.f31146f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // d6.n
    public final void m(EditText editText) {
        this.f31146f = editText;
        q();
    }

    @Override // d6.n
    public final void r() {
        EditText editText = this.f31146f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f31146f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // d6.n
    public final void s() {
        EditText editText = this.f31146f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
