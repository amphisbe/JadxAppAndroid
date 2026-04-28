package r0;

import android.os.Bundle;
import android.text.Editable;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputConnectionWrapper;
import android.widget.EditText;
import java.nio.ByteBuffer;
import n7.C4040b;
import p0.C4176e;
import p0.C4179h;

/* JADX INFO: renamed from: r0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4300b extends InputConnectionWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EditText f36581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C4040b f36582b;

    public C4300b(EditText editText, InputConnection inputConnection, EditorInfo editorInfo) {
        C4040b c4040b = new C4040b();
        super(inputConnection, false);
        this.f36581a = editText;
        this.f36582b = c4040b;
        if (C4179h.j != null) {
            C4179h c4179hA = C4179h.a();
            if (c4179hA.b() != 1 || editorInfo == null) {
                return;
            }
            if (editorInfo.extras == null) {
                editorInfo.extras = new Bundle();
            }
            C4176e c4176e = c4179hA.f35775e;
            c4176e.getClass();
            Bundle bundle = editorInfo.extras;
            q0.b bVar = (q0.b) ((Y1.h) c4176e.f35768b).f8618b;
            int iA = bVar.a(4);
            bundle.putInt("android.support.text.emoji.emojiCompat_metadataVersion", iA != 0 ? ((ByteBuffer) bVar.f5383d).getInt(iA + bVar.f5380a) : 0);
            Bundle bundle2 = editorInfo.extras;
            ((C4179h) c4176e.f35769c).getClass();
            bundle2.putBoolean("android.support.text.emoji.emojiCompat_replaceAll", false);
        }
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingText(int i7, int i9) {
        Editable editableText = this.f36581a.getEditableText();
        this.f36582b.getClass();
        return C4040b.a(this, editableText, i7, i9, false) || super.deleteSurroundingText(i7, i9);
    }

    @Override // android.view.inputmethod.InputConnectionWrapper, android.view.inputmethod.InputConnection
    public final boolean deleteSurroundingTextInCodePoints(int i7, int i9) {
        Editable editableText = this.f36581a.getEditableText();
        this.f36582b.getClass();
        return C4040b.a(this, editableText, i7, i9, true) || super.deleteSurroundingTextInCodePoints(i7, i9);
    }
}
