package Ja;

import androidx.datastore.preferences.protobuf.C0729f;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes4.dex */
public final class t implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4568a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4569b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Iterable f4571d;

    public t(C0729f c0729f) {
        this.f4571d = c0729f;
        this.f4570c = c0729f.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f4568a) {
            case 0:
                if (this.f4569b < this.f4570c) {
                }
                break;
            default:
                if (this.f4569b < this.f4570c) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f4568a) {
            case 0:
                return Byte.valueOf(nextByte());
            default:
                int i7 = this.f4569b;
                if (i7 >= this.f4570c) {
                    throw new NoSuchElementException();
                }
                this.f4569b = i7 + 1;
                return Byte.valueOf(((C0729f) this.f4571d).f9802b[i7]);
        }
    }

    public byte nextByte() {
        try {
            byte[] bArr = ((u) this.f4571d).f4572b;
            int i7 = this.f4569b;
            this.f4569b = i7 + 1;
            return bArr[i7];
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new NoSuchElementException(e2.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f4568a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public t(u uVar) {
        this.f4571d = uVar;
        this.f4570c = uVar.f4572b.length;
    }
}
