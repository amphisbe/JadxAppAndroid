package com.google.gson;

import c7.AbstractC1079d;
import java.io.Serializable;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class x extends s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f20691a;

    public x(Boolean bool) {
        Objects.requireNonNull(bool);
        this.f20691a = bool;
    }

    public static boolean n(x xVar) {
        Serializable serializable = xVar.f20691a;
        if (!(serializable instanceof Number)) {
            return false;
        }
        Number number = (Number) serializable;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    @Override // com.google.gson.s
    public final double b() {
        return this.f20691a instanceof Number ? m().doubleValue() : Double.parseDouble(j());
    }

    @Override // com.google.gson.s
    public final float c() {
        return this.f20691a instanceof Number ? m().floatValue() : Float.parseFloat(j());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || x.class != obj.getClass()) {
            return false;
        }
        x xVar = (x) obj;
        Serializable serializable = this.f20691a;
        Serializable serializable2 = xVar.f20691a;
        if (serializable == null) {
            return serializable2 == null;
        }
        if (n(this) && n(xVar)) {
            return ((serializable instanceof BigInteger) || (serializable2 instanceof BigInteger)) ? k().equals(xVar.k()) : m().longValue() == xVar.m().longValue();
        }
        if (!(serializable instanceof Number) || !(serializable2 instanceof Number)) {
            return serializable.equals(serializable2);
        }
        if ((serializable instanceof BigDecimal) && (serializable2 instanceof BigDecimal)) {
            return (serializable instanceof BigDecimal ? (BigDecimal) serializable : AbstractC1079d.k(j())).compareTo(serializable2 instanceof BigDecimal ? (BigDecimal) serializable2 : AbstractC1079d.k(xVar.j())) == 0;
        }
        double dB = b();
        double dB2 = xVar.b();
        if (dB != dB2) {
            return Double.isNaN(dB) && Double.isNaN(dB2);
        }
        return true;
    }

    @Override // com.google.gson.s
    public final int g() {
        return this.f20691a instanceof Number ? m().intValue() : Integer.parseInt(j());
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        Serializable serializable = this.f20691a;
        if (serializable == null) {
            return 31;
        }
        if (n(this)) {
            jDoubleToLongBits = m().longValue();
        } else {
            if (!(serializable instanceof Number)) {
                return serializable.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(m().doubleValue());
        }
        return (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
    }

    @Override // com.google.gson.s
    public final long i() {
        return this.f20691a instanceof Number ? m().longValue() : Long.parseLong(j());
    }

    @Override // com.google.gson.s
    public final String j() {
        Serializable serializable = this.f20691a;
        if (serializable instanceof String) {
            return (String) serializable;
        }
        if (serializable instanceof Number) {
            return m().toString();
        }
        if (serializable instanceof Boolean) {
            return ((Boolean) serializable).toString();
        }
        throw new AssertionError("Unexpected value type: " + serializable.getClass());
    }

    public final BigInteger k() {
        Serializable serializable = this.f20691a;
        if (serializable instanceof BigInteger) {
            return (BigInteger) serializable;
        }
        if (n(this)) {
            return BigInteger.valueOf(m().longValue());
        }
        String strJ = j();
        AbstractC1079d.d(strJ);
        return new BigInteger(strJ);
    }

    public final boolean l() {
        Serializable serializable = this.f20691a;
        return serializable instanceof Boolean ? ((Boolean) serializable).booleanValue() : Boolean.parseBoolean(j());
    }

    public final Number m() {
        Serializable serializable = this.f20691a;
        if (serializable instanceof Number) {
            return (Number) serializable;
        }
        if (serializable instanceof String) {
            return new c7.h((String) serializable);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public x(Number number) {
        Objects.requireNonNull(number);
        this.f20691a = number;
    }

    public x(String str) {
        Objects.requireNonNull(str);
        this.f20691a = str;
    }
}
