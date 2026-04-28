package d6;

import M.AbstractC0561e0;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes3.dex */
public final class x implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f31159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EditText f31160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f31161c;

    public x(TextInputLayout textInputLayout, EditText editText) {
        this.f31161c = textInputLayout;
        this.f31160b = editText;
        this.f31159a = editText.getLineCount();
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        TextInputLayout textInputLayout = this.f31161c;
        textInputLayout.u(!textInputLayout.f20371A0, false);
        if (textInputLayout.k) {
            textInputLayout.n(editable);
        }
        if (textInputLayout.f20427s) {
            textInputLayout.v(editable);
        }
        EditText editText = this.f31160b;
        int lineCount = editText.getLineCount();
        int i7 = this.f31159a;
        if (lineCount != i7) {
            if (lineCount < i7) {
                WeakHashMap weakHashMap = AbstractC0561e0.f5514a;
                int minimumHeight = editText.getMinimumHeight();
                int i9 = textInputLayout.f20430t0;
                if (minimumHeight != i9) {
                    editText.setMinimumHeight(i9);
                }
            }
            this.f31159a = lineCount;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
    }
}
