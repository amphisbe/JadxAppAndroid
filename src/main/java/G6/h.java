package g6;

import d4.C3303a;
import java.util.Iterator;
import java.util.NoSuchElementException;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
public final class h implements Iterator {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f32336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CharSequence f32337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f32338d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f32340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C3303a f32341g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32335a = 2;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f32339e = 0;

    public h(C3303a c3303a, B8.d dVar, CharSequence charSequence) {
        this.f32341g = c3303a;
        this.f32338d = (c) dVar.f577c;
        this.f32340f = dVar.f576b;
        this.f32337c = charSequence;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        String string;
        int i7 = this.f32335a;
        if (i7 == 4) {
            throw new IllegalStateException();
        }
        int iD = AbstractC4428f.d(i7);
        if (iD == 0) {
            return true;
        }
        if (iD == 2) {
            return false;
        }
        this.f32335a = 4;
        int i9 = this.f32339e;
        while (true) {
            int length = this.f32339e;
            if (length == -1) {
                this.f32335a = 3;
                string = null;
                break;
            }
            C3516b c3516b = (C3516b) this.f32341g.f31009b;
            CharSequence charSequence = this.f32337c;
            int length2 = charSequence.length();
            U8.b.l(length, length2);
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (charSequence.charAt(length) == c3516b.f32328c) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = charSequence.length();
                this.f32339e = -1;
            } else {
                this.f32339e = length + 1;
            }
            int i10 = this.f32339e;
            if (i10 == i9) {
                int i11 = i10 + 1;
                this.f32339e = i11;
                if (i11 > charSequence.length()) {
                    this.f32339e = -1;
                }
            } else {
                c cVar = this.f32338d;
                if (i9 < length) {
                    charSequence.charAt(i9);
                    cVar.getClass();
                }
                if (length > i9) {
                    charSequence.charAt(length - 1);
                    cVar.getClass();
                }
                int i12 = this.f32340f;
                if (i12 == 1) {
                    length = charSequence.length();
                    this.f32339e = -1;
                    if (length > i9) {
                        charSequence.charAt(length - 1);
                        cVar.getClass();
                    }
                } else {
                    this.f32340f = i12 - 1;
                }
                string = charSequence.subSequence(i9, length).toString();
            }
        }
        this.f32336b = string;
        if (this.f32335a == 3) {
            return false;
        }
        this.f32335a = 1;
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        this.f32335a = 2;
        String str = this.f32336b;
        this.f32336b = null;
        return str;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
