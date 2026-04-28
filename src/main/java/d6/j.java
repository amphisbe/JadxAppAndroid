package d6;

import android.text.Editable;

/* JADX INFO: loaded from: classes3.dex */
public final class j extends R5.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f31074a;

    public j(m mVar) {
        this.f31074a = mVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f31074a.b().a();
    }

    @Override // R5.j, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i7, int i9, int i10) {
        this.f31074a.b().b();
    }
}
