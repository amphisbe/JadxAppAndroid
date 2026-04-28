package r0;

import android.text.Editable;
import p0.q;

/* JADX INFO: renamed from: r0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4299a extends Editable.Factory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f36578a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile C4299a f36579b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Class f36580c;

    @Override // android.text.Editable.Factory
    public final Editable newEditable(CharSequence charSequence) {
        Class cls = f36580c;
        return cls != null ? new q(cls, charSequence) : super.newEditable(charSequence);
    }
}
