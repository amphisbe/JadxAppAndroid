package r0;

import android.text.Editable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextWatcher;
import android.widget.EditText;
import p0.C4179h;

/* JADX INFO: renamed from: r0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4307i implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f36594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4306h f36595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f36596c = true;

    public C4307i(EditText editText) {
        this.f36594a = editText;
    }

    public static void a(EditText editText, int i7) {
        int length;
        if (i7 == 1 && editText != null && editText.isAttachedToWindow()) {
            Editable editableText = editText.getEditableText();
            int selectionStart = Selection.getSelectionStart(editableText);
            int selectionEnd = Selection.getSelectionEnd(editableText);
            C4179h c4179hA = C4179h.a();
            if (editableText == null) {
                length = 0;
            } else {
                c4179hA.getClass();
                length = editableText.length();
            }
            c4179hA.e(editableText, 0, length);
            if (selectionStart >= 0 && selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionStart, selectionEnd);
            } else if (selectionStart >= 0) {
                Selection.setSelection(editableText, selectionStart);
            } else if (selectionEnd >= 0) {
                Selection.setSelection(editableText, selectionEnd);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        EditText editText = this.f36594a;
        if (editText.isInEditMode() || !this.f36596c || C4179h.j == null || i9 > i10 || !(charSequence instanceof Spannable)) {
            return;
        }
        int iB = C4179h.a().b();
        if (iB != 0) {
            if (iB == 1) {
                C4179h.a().e((Spannable) charSequence, i7, i10 + i7);
                return;
            } else if (iB != 3) {
                return;
            }
        }
        C4179h c4179hA = C4179h.a();
        if (this.f36595b == null) {
            this.f36595b = new C4306h(editText);
        }
        c4179hA.f(this.f36595b);
    }
}
