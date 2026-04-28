package com.bytedance.adsdk.ZAy.ed.ys.ZAy;

import Z1.a;

/* JADX INFO: loaded from: classes.dex */
public class CjQ {
    private static Object ZAy(int i7, Number number) {
        if ((number instanceof Integer) || (number instanceof Short) || (number instanceof Byte)) {
            return Integer.valueOf(number.intValue() + i7);
        }
        if (number instanceof Long) {
            return Long.valueOf(number.longValue() + ((long) i7));
        }
        if (number instanceof Float) {
            return Float.valueOf(number.floatValue() + i7);
        }
        if (!(number instanceof Double)) {
            throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
        }
        return Double.valueOf(number.doubleValue() + ((double) i7));
    }

    private static Object ZAy(long j, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Long.valueOf(number.longValue() + j);
            }
            if (number instanceof Float) {
                return Float.valueOf(number.floatValue() + j);
            }
            if (number instanceof Double) {
                return Double.valueOf(number.doubleValue() + j);
            }
            throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
        }
        return Long.valueOf(j + ((long) number.intValue()));
    }

    private static Object ZAy(float f5, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Float.valueOf(f5 + number.longValue());
            }
            if (number instanceof Float) {
                return Float.valueOf(number.floatValue() + f5);
            }
            if (number instanceof Double) {
                return Double.valueOf(number.doubleValue() + ((double) f5));
            }
            throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
        }
        return Float.valueOf(f5 + number.intValue());
    }

    private static Object ZAy(double d9, Number number) {
        if (!(number instanceof Integer) && !(number instanceof Short) && !(number instanceof Byte)) {
            if (number instanceof Long) {
                return Double.valueOf(d9 + number.longValue());
            }
            if (number instanceof Float) {
                return Double.valueOf(d9 + ((double) number.floatValue()));
            }
            if (number instanceof Double) {
                return Double.valueOf(number.doubleValue() + d9);
            }
            throw new UnsupportedOperationException(a.j(number, "This type of addition operation is not supported"));
        }
        return Double.valueOf(d9 + ((double) number.intValue()));
    }

    public static Object ZAy(Number number, Number number2) {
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
