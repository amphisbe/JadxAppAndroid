package com.google.gson;

import g7.C3517a;
import g7.C3519c;
import g7.C3520d;
import g7.EnumC3518b;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class k extends H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20649a;

    public /* synthetic */ k(int i7) {
        this.f20649a = i7;
    }

    @Override // com.google.gson.H
    public final Object read(C3517a c3517a) throws C3520d {
        switch (this.f20649a) {
            case 0:
                if (c3517a.Z() != EnumC3518b.f32370i) {
                    return Double.valueOf(c3517a.I());
                }
                c3517a.U();
                return null;
            case 1:
                if (c3517a.Z() != EnumC3518b.f32370i) {
                    return Float.valueOf((float) c3517a.I());
                }
                c3517a.U();
                return null;
            default:
                c3517a.g0();
                return null;
        }
    }

    public String toString() {
        switch (this.f20649a) {
            case 2:
                return "AnonymousOrNonStaticLocalClassAdapter";
            default:
                return super.toString();
        }
    }

    @Override // com.google.gson.H
    public final void write(C3519c c3519c, Object obj) throws IOException {
        switch (this.f20649a) {
            case 0:
                Number number = (Number) obj;
                if (number != null) {
                    double dDoubleValue = number.doubleValue();
                    o.a(dDoubleValue);
                    c3519c.G(dDoubleValue);
                } else {
                    c3519c.q();
                }
                break;
            case 1:
                Number numberValueOf = (Number) obj;
                if (numberValueOf != null) {
                    float fFloatValue = numberValueOf.floatValue();
                    o.a(fFloatValue);
                    if (!(numberValueOf instanceof Float)) {
                        numberValueOf = Float.valueOf(fFloatValue);
                    }
                    c3519c.P(numberValueOf);
                } else {
                    c3519c.q();
                }
                break;
            default:
                c3519c.q();
                break;
        }
    }
}
