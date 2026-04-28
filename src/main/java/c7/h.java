package c7;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectStreamException;

/* JADX INFO: loaded from: classes3.dex */
public final class h extends Number {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f12186a;

    public h(String str) {
        this.f12186a = str;
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        throw new InvalidObjectException("Deserialization is unsupported");
    }

    private Object writeReplace() throws ObjectStreamException {
        return AbstractC1079d.k(this.f12186a);
    }

    @Override // java.lang.Number
    public final double doubleValue() {
        return Double.parseDouble(this.f12186a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof h) {
            return this.f12186a.equals(((h) obj).f12186a);
        }
        return false;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return Float.parseFloat(this.f12186a);
    }

    public final int hashCode() {
        return this.f12186a.hashCode();
    }

    @Override // java.lang.Number
    public final int intValue() {
        String str = this.f12186a;
        try {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return AbstractC1079d.k(str).intValue();
            }
        } catch (NumberFormatException unused2) {
            return (int) Long.parseLong(str);
        }
    }

    @Override // java.lang.Number
    public final long longValue() {
        String str = this.f12186a;
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return AbstractC1079d.k(str).longValue();
        }
    }

    public final String toString() {
        return this.f12186a;
    }
}
