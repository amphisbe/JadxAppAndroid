package Eb;

import K9.AbstractC0528l;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class A implements Ab.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Enum[] f2428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final J9.n f2429b;

    public A(String serialName, Enum[] values) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(values, "values");
        this.f2428a = values;
        this.f2429b = C8.a.l(new C0453z(0, this, serialName));
    }

    @Override // Ab.c
    public final Object deserialize(Db.c decoder) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        int iE = decoder.e(getDescriptor());
        Enum[] enumArr = this.f2428a;
        if (iE >= 0 && iE < enumArr.length) {
            return enumArr[iE];
        }
        throw new Ab.i(iE + " is not among valid " + getDescriptor().h() + " enum values, values size is " + enumArr.length);
    }

    @Override // Ab.c
    public final Cb.g getDescriptor() {
        return (Cb.g) this.f2429b.getValue();
    }

    @Override // Ab.c
    public final void serialize(Db.d encoder, Object obj) {
        Enum value = (Enum) obj;
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        Enum[] enumArr = this.f2428a;
        int iX0 = AbstractC0528l.x0(value, enumArr);
        if (iX0 != -1) {
            encoder.x(getDescriptor(), iX0);
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(value);
        sb2.append(" is not a valid enum ");
        sb2.append(getDescriptor().h());
        sb2.append(", must be one of ");
        String string = Arrays.toString(enumArr);
        Intrinsics.checkNotNullExpressionValue(string, "toString(this)");
        sb2.append(string);
        throw new Ab.i(sb2.toString());
    }

    public final String toString() {
        return "kotlinx.serialization.internal.EnumSerializer<" + getDescriptor().h() + '>';
    }
}
