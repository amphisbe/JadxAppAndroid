package com.bytedance.adsdk.ZAy.ed.ys.ZAy;

import Z1.a;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    private static Object ZAy(int i7, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(i7 > number.intValue());
        }
        if (number instanceof Long) {
            return Boolean.valueOf(((long) i7) > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) i7) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) i7) > number.doubleValue());
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static Object ZAy(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(j > ((long) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(j > number.longValue());
        }
        if (number instanceof Float) {
            return Boolean.valueOf(((float) j) > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) j) > number.doubleValue());
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static Object ZAy(float f5, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(f5 > ((float) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(f5 > ((float) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(f5 > number.floatValue());
        }
        if (number instanceof Double) {
            return Boolean.valueOf(((double) f5) > number.doubleValue());
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static Object ZAy(double d9, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Boolean.valueOf(d9 > ((double) number.intValue()));
        }
        if (number instanceof Long) {
            return Boolean.valueOf(d9 > ((double) number.longValue()));
        }
        if (number instanceof Float) {
            return Boolean.valueOf(d9 > ((double) number.floatValue()));
        }
        if (number instanceof Double) {
            return Boolean.valueOf(d9 > number.doubleValue());
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    public static Object ZAy(Object obj, Number number) {
        if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
            if (obj instanceof Long) {
                return ZAy(((Long) obj).longValue(), number);
            }
            if (obj instanceof Float) {
                return ZAy(((Float) obj).floatValue(), number);
            }
            if (obj instanceof Double) {
                return ZAy(((Double) obj).doubleValue(), number);
            }
            if (obj instanceof String) {
                try {
                    return ZAy(Float.parseFloat((String) obj), number);
                } catch (NumberFormatException unused) {
                    throw new UnsupportedOperationException(obj.getClass().getName().concat("This type of addition operation is not supported"));
                }
            }
            throw new UnsupportedOperationException(obj.getClass().getName().concat("This type of addition operation is not supported"));
        }
        return ZAy(((Number) obj).intValue(), number);
    }
}
