package L9;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes4.dex */
public final class k implements Externalizable {
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public g f5401a;

    private final Object readResolve() {
        return this.f5401a;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput input) throws IOException {
        Intrinsics.checkNotNullParameter(input, "input");
        byte b8 = input.readByte();
        if (b8 != 0) {
            throw new InvalidObjectException(AbstractC3879d.k(b8, "Unsupported flags value: "));
        }
        int i7 = input.readInt();
        if (i7 < 0) {
            throw new InvalidObjectException("Illegal size value: " + i7 + '.');
        }
        g builder = new g(i7);
        for (int i9 = 0; i9 < i7; i9++) {
            builder.put(input.readObject(), input.readObject());
        }
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.f5401a = builder.b();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput output) throws IOException {
        Intrinsics.checkNotNullParameter(output, "output");
        output.writeByte(0);
        output.writeInt(this.f5401a.f5393i);
        g map = ((h) this.f5401a.entrySet()).f5397b;
        map.getClass();
        Intrinsics.checkNotNullParameter(map, "map");
        d dVar = new d(map, 0);
        while (dVar.hasNext()) {
            Map.Entry entry = (Map.Entry) dVar.next();
            output.writeObject(entry.getKey());
            output.writeObject(entry.getValue());
        }
    }
}
