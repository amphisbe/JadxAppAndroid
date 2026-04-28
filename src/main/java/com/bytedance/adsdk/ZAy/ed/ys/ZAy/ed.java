package com.bytedance.adsdk.ZAy.ed.ys.ZAy;

import Z1.a;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    private static boolean ZAy(int i7, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return i7 == number.intValue();
        }
        if (number instanceof Long) {
            return ((long) i7) == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) i7) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) i7) == number.doubleValue();
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static boolean ZAy(long j, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return j == ((long) number.intValue());
        }
        if (number instanceof Long) {
            return j == number.longValue();
        }
        if (number instanceof Float) {
            return ((float) j) == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) j) == number.doubleValue();
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static boolean ZAy(float f5, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return f5 == ((float) number.intValue());
        }
        if (number instanceof Long) {
            return f5 == ((float) number.longValue());
        }
        if (number instanceof Float) {
            return f5 == number.floatValue();
        }
        if (number instanceof Double) {
            return ((double) f5) == number.doubleValue();
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    private static boolean ZAy(double d9, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return d9 == ((double) number.intValue());
        }
        if (number instanceof Long) {
            return d9 == ((double) number.longValue());
        }
        if (number instanceof Float) {
            return d9 == ((double) number.floatValue());
        }
        if (number instanceof Double) {
            return d9 == number.doubleValue();
        }
        throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
    }

    public static boolean ZAy(Number number, Number number2) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return ZAy(number.longValue(), number2);
            }
            if (number instanceof Float) {
                return ZAy(number.floatValue(), number2);
            }
            if (number instanceof Double) {
                return ZAy(number.doubleValue(), number2);
            }
            throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
        }
        return ZAy(number.intValue(), number2);
    }
}
