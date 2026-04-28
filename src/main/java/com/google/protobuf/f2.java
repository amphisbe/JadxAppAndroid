package com.google.protobuf;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public final class f2 extends i2 {
    private static final long SMALL_ADDRESS_MASK = -1;

    public f2(Unsafe unsafe) {
        super(unsafe);
    }

    private static int smallAddress(long j) {
        return (int) j;
    }

    @Override // com.google.protobuf.i2
    public void copyMemory(long j, byte[] bArr, long j9, long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public boolean getBoolean(Object obj, long j) {
        return j2.IS_BIG_ENDIAN ? j2.getBooleanBigEndian(obj, j) : j2.getBooleanLittleEndian(obj, j);
    }

    @Override // com.google.protobuf.i2
    public byte getByte(Object obj, long j) {
        return j2.IS_BIG_ENDIAN ? j2.getByteBigEndian(obj, j) : j2.getByteLittleEndian(obj, j);
    }

    @Override // com.google.protobuf.i2
    public double getDouble(Object obj, long j) {
        return Double.longBitsToDouble(getLong(obj, j));
    }

    @Override // com.google.protobuf.i2
    public float getFloat(Object obj, long j) {
        return Float.intBitsToFloat(getInt(obj, j));
    }

    @Override // com.google.protobuf.i2
    public int getInt(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public long getLong(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public Object getStaticObject(java.lang.reflect.Field field) {
        try {
            return field.get(null);
        } catch (IllegalAccessException unused) {
            return null;
        }
    }

    @Override // com.google.protobuf.i2
    public void putBoolean(Object obj, long j, boolean z3) {
        if (j2.IS_BIG_ENDIAN) {
            j2.putBooleanBigEndian(obj, j, z3);
        } else {
            j2.putBooleanLittleEndian(obj, j, z3);
        }
    }

    @Override // com.google.protobuf.i2
    public void putByte(Object obj, long j, byte b8) {
        if (j2.IS_BIG_ENDIAN) {
            j2.putByteBigEndian(obj, j, b8);
        } else {
            j2.putByteLittleEndian(obj, j, b8);
        }
    }

    @Override // com.google.protobuf.i2
    public void putDouble(Object obj, long j, double d9) {
        putLong(obj, j, Double.doubleToLongBits(d9));
    }

    @Override // com.google.protobuf.i2
    public void putFloat(Object obj, long j, float f5) {
        putInt(obj, j, Float.floatToIntBits(f5));
    }

    @Override // com.google.protobuf.i2
    public void putInt(long j, int i7) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public void putLong(long j, long j9) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public boolean supportsUnsafeByteBufferOperations() {
        return false;
    }

    @Override // com.google.protobuf.i2
    public void copyMemory(byte[] bArr, long j, long j9, long j10) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public byte getByte(long j) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.protobuf.i2
    public void putByte(long j, byte b8) {
        throw new UnsupportedOperationException();
    }
}
