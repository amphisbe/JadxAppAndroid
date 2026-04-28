package r0;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;
import p0.C4179h;

/* JADX INFO: renamed from: r0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4302d implements InputFilter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f36585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C4301c f36586b;

    public C4302d(TextView textView) {
        this.f36585a = textView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i7, int i9, Spanned spanned, int i10, int i11) {
        TextView textView = this.f36585a;
        if (textView.isInEditMode()) {
            return charSequence;
        }
        int iB = C4179h.a().b();
        if (iB != 0) {
            if (iB == 1) {
                if ((i11 == 0 && i10 == 0 && spanned.length() == 0 && charSequence == textView.getText()) || charSequence == null) {
                    return charSequence;
                }
                if (i7 != 0 || i9 != charSequence.length()) {
                    charSequence = charSequence.subSequence(i7, i9);
                }
                return C4179h.a().e(charSequence, 0, charSequence.length());
            }
            if (iB != 3) {
                return charSequence;
            }
        }
        C4179h c4179hA = C4179h.a();
        if (this.f36586b == null) {
            this.f36586b = new C4301c(textView, this);
        }
        c4179hA.f(this.f36586b);
        return charSequence;
    }
}
