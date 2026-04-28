package r0;

import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import p0.AbstractC4177f;
import p0.C4179h;

/* JADX INFO: renamed from: r0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4301c extends AbstractC4177f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f36583a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakReference f36584b;

    public C4301c(TextView textView, C4302d c4302d) {
        this.f36583a = new WeakReference(textView);
        this.f36584b = new WeakReference(c4302d);
    }

    @Override // p0.AbstractC4177f
    public final void a() {
        InputFilter[] filters;
        int length;
        TextView textView = (TextView) this.f36583a.get();
        InputFilter inputFilter = (InputFilter) this.f36584b.get();
        if (inputFilter == null || textView == null || (filters = textView.getFilters()) == null) {
            return;
        }
        for (InputFilter inputFilter2 : filters) {
            if (inputFilter2 == inputFilter) {
                if (textView.isAttachedToWindow()) {
                    CharSequence text = textView.getText();
                    C4179h c4179hA = C4179h.a();
                    if (text == null) {
                        length = 0;
                    } else {
                        c4179hA.getClass();
                        length = text.length();
                    }
                    CharSequence charSequenceE = c4179hA.e(text, 0, length);
                    if (text == charSequenceE) {
                        return;
                    }
                    int selectionStart = Selection.getSelectionStart(charSequenceE);
                    int selectionEnd = Selection.getSelectionEnd(charSequenceE);
                    textView.setText(charSequenceE);
                    if (charSequenceE instanceof Spannable) {
                        Spannable spannable = (Spannable) charSequenceE;
                        if (selectionStart >= 0 && selectionEnd >= 0) {
                            Selection.setSelection(spannable, selectionStart, selectionEnd);
                            return;
                        } else if (selectionStart >= 0) {
                            Selection.setSelection(spannable, selectionStart);
                            return;
                        } else {
                            if (selectionEnd >= 0) {
                                Selection.setSelection(spannable, selectionEnd);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
    }
}
