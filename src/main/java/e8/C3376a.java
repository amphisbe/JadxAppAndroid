package e8;

import android.util.Printer;

/* JADX INFO: renamed from: e8.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C3376a implements Printer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f31468a;

    public C3376a(StringBuilder sb2) {
        this.f31468a = sb2;
    }

    @Override // android.util.Printer
    public final void println(String str) {
        StringBuilder sb2 = this.f31468a;
        sb2.append(str);
        sb2.append("\n");
    }
}
