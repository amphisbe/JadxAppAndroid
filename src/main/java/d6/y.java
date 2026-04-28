package d6;

import M.C0554b;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import com.google.android.material.textfield.TextInputLayout;
import n.C3961e0;

/* JADX INFO: loaded from: classes3.dex */
public final class y extends C0554b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f31162a;

    public y(TextInputLayout textInputLayout) {
        this.f31162a = textInputLayout;
    }

    @Override // M.C0554b
    public final void onInitializeAccessibilityNodeInfo(View view, N.i iVar) {
        super.onInitializeAccessibilityNodeInfo(view, iVar);
        TextInputLayout textInputLayout = this.f31162a;
        EditText editText = textInputLayout.getEditText();
        Editable text = editText != null ? editText.getText() : null;
        CharSequence hint = textInputLayout.getHint();
        CharSequence error = textInputLayout.getError();
        CharSequence placeholderText = textInputLayout.getPlaceholderText();
        int counterMaxLength = textInputLayout.getCounterMaxLength();
        CharSequence counterOverflowDescription = textInputLayout.getCounterOverflowDescription();
        boolean zIsEmpty = TextUtils.isEmpty(text);
        boolean zIsEmpty2 = TextUtils.isEmpty(hint);
        boolean z3 = textInputLayout.f20432u0;
        boolean zIsEmpty3 = TextUtils.isEmpty(error);
        boolean z7 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
        String string = !zIsEmpty2 ? hint.toString() : "";
        v vVar = textInputLayout.f20396b;
        C3961e0 c3961e0 = vVar.f31149b;
        int visibility = c3961e0.getVisibility();
        AccessibilityNodeInfo accessibilityNodeInfo = iVar.f5843a;
        if (visibility == 0) {
            accessibilityNodeInfo.setLabelFor(c3961e0);
            accessibilityNodeInfo.setTraversalAfter(c3961e0);
        } else {
            accessibilityNodeInfo.setTraversalAfter(vVar.f31151d);
        }
        if (!zIsEmpty) {
            accessibilityNodeInfo.setText(text);
        } else if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setText(string);
            if (!z3 && placeholderText != null) {
                accessibilityNodeInfo.setText(string + ", " + ((Object) placeholderText));
            }
        } else if (placeholderText != null) {
            accessibilityNodeInfo.setText(placeholderText);
        }
        if (!TextUtils.isEmpty(string)) {
            accessibilityNodeInfo.setHintText(string);
            accessibilityNodeInfo.setShowingHintText(zIsEmpty);
        }
        if (text == null || text.length() != counterMaxLength) {
            counterMaxLength = -1;
        }
        accessibilityNodeInfo.setMaxTextLength(counterMaxLength);
        if (z7) {
            if (zIsEmpty3) {
                error = counterOverflowDescription;
            }
            accessibilityNodeInfo.setError(error);
        }
        C3961e0 c3961e02 = textInputLayout.j.f31132y;
        if (c3961e02 != null) {
            accessibilityNodeInfo.setLabelFor(c3961e02);
        }
        textInputLayout.f20398c.b().n(iVar);
    }

    @Override // M.C0554b
    public final void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        this.f31162a.f20398c.b().o(accessibilityEvent);
    }
}
