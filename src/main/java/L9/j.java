package L9;

import a5.AbstractC0702b;
import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class j implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AbstractCollection f5399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5400b;

    public j(AbstractCollection collection, int i7) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        this.f5399a = collection;
        this.f5400b = i7;
    }

    private final Object readResolve() {
        return this.f5399a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) throws IOException {
        AbstractCollection abstractCollectionI;
        Intrinsics.checkNotNullParameter(input, "input");
        byte b8 = input.readByte();
        int i7 = b8 & 1;
        if ((b8 & (-2)) != 0) {
            throw new InvalidObjectException("Unsupported flags value: " + ((int) b8) + '.');
        }
        int i9 = input.readInt();
        if (i9 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i9 + '.');
        }
        int i10 = 0;
        if (i7 == 0) {
            c cVar = new c(i9);
            while (i10 < i9) {
                cVar.add(input.readObject());
                i10++;
            }
            abstractCollectionI = Yb.l.I(cVar);
        } else {
            if (i7 != 1) {
                throw new InvalidObjectException("Unsupported collection type tag: " + i7 + '.');
            }
            l lVar = new l(new g(i9));
            while (i10 < i9) {
                lVar.add(input.readObject());
                i10++;
            }
            abstractCollectionI = AbstractC0702b.f(lVar);
        }
        this.f5399a = abstractCollectionI;
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(this.f5400b);
        output.writeInt(this.f5399a.size());
        Iterator it = this.f5399a.iterator();
        while (it.hasNext()) {
            output.writeObject(it.next());
        }
    }
}
