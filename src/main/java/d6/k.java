package d6;

import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f31075a;

    public k(m mVar) {
        this.f31075a = mVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        m mVar = this.f31075a;
        if (mVar.f31094s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = mVar.f31094s;
        j jVar = mVar.f31097v;
        if (editText != null) {
            editText.removeTextChangedListener(jVar);
            if (mVar.f31094s.getOnFocusChangeListener() == mVar.b().e()) {
                mVar.f31094s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        mVar.f31094s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(jVar);
        }
        mVar.b().m(mVar.f31094s);
        mVar.j(mVar.b());
    }
}
