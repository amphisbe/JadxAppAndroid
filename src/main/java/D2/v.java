package D2;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Appendable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Appendable f1388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1389b = true;

    public v(Appendable appendable) {
        this.f1388a = appendable;
    }

    @Override // java.lang.Appendable
    public final Appendable append(char c5) throws IOException {
        boolean z3 = this.f1389b;
        Appendable appendable = this.f1388a;
        if (z3) {
            this.f1389b = false;
            appendable.append("  ");
        }
        this.f1389b = c5 == '\n';
        appendable.append(c5);
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        append(charSequence, 0, charSequence.length());
        return this;
    }

    @Override // java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i7, int i9) throws IOException {
        if (charSequence == null) {
            charSequence = "";
        }
        boolean z3 = this.f1389b;
        Appendable appendable = this.f1388a;
        boolean z7 = false;
        if (z3) {
            this.f1389b = false;
            appendable.append("  ");
        }
        if (charSequence.length() > 0 && charSequence.charAt(i9 - 1) == '\n') {
            z7 = true;
        }
        this.f1389b = z7;
        appendable.append(charSequence, i7, i9);
        return this;
    }
}
