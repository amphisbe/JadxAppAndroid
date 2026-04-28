package com.tencent.mmkv;

import V8.a;
import V8.b;
import android.content.SharedPreferences;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import androidx.annotation.Nullable;
import com.example.shortsky.App;
import dalvik.annotation.optimization.FastNative;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class MMKV implements SharedPreferences, SharedPreferences.Editor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final EnumMap f30795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final EnumMap f30796b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a[] f30797c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashSet f30798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f30799e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static boolean f30800f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final HashMap f30801g;
    private final long nativeHandle;

    static {
        EnumMap enumMap = new EnumMap(b.class);
        f30795a = enumMap;
        enumMap.put(b.f7963a, 0);
        enumMap.put(b.f7964b, 1);
        EnumMap enumMap2 = new EnumMap(a.class);
        f30796b = enumMap2;
        a aVar = a.f7957a;
        enumMap2.put(aVar, 0);
        a aVar2 = a.f7958b;
        enumMap2.put(aVar2, 1);
        a aVar3 = a.f7959c;
        enumMap2.put(aVar3, 2);
        a aVar4 = a.f7960d;
        enumMap2.put(aVar4, 3);
        a aVar5 = a.f7961e;
        enumMap2.put(aVar5, 4);
        f30797c = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        f30798d = new HashSet();
        f30799e = null;
        f30800f = true;
        f30801g = new HashMap();
    }

    public MMKV(long j) {
        this.nativeHandle = j;
    }

    private native long actualSize(long j);

    private native String[] allKeys(long j, boolean z3);

    public static native long backupAllToDirectory(String str);

    public static native boolean backupOneToDirectory(String str, String str2, @Nullable String str3);

    private static native boolean checkProcessMode(long j);

    private native boolean containsKey(long j, String str);

    private native long count(long j, boolean z3);

    private static native long createNB(int i7);

    private native boolean decodeBool(long j, String str, boolean z3);

    @Nullable
    private native byte[] decodeBytes(long j, String str);

    private native double decodeDouble(long j, String str, double d9);

    private native float decodeFloat(long j, String str, float f5);

    private native int decodeInt(long j, String str, int i7);

    private native long decodeLong(long j, String str, long j9);

    @Nullable
    private native String decodeString(long j, String str, @Nullable String str2);

    @Nullable
    private native String[] decodeStringSet(long j, String str);

    private static native void destroyNB(long j, int i7);

    private native boolean encodeBool(long j, String str, boolean z3);

    private native boolean encodeBool_2(long j, String str, boolean z3, int i7);

    private native boolean encodeBytes(long j, String str, @Nullable byte[] bArr);

    private native boolean encodeBytes_2(long j, String str, @Nullable byte[] bArr, int i7);

    private native boolean encodeDouble(long j, String str, double d9);

    private native boolean encodeDouble_2(long j, String str, double d9, int i7);

    private native boolean encodeFloat(long j, String str, float f5);

    private native boolean encodeFloat_2(long j, String str, float f5, int i7);

    private native boolean encodeInt(long j, String str, int i7);

    private native boolean encodeInt_2(long j, String str, int i7, int i9);

    private native boolean encodeLong(long j, String str, long j9);

    private native boolean encodeLong_2(long j, String str, long j9, int i7);

    private native boolean encodeSet(long j, String str, @Nullable String[] strArr);

    private native boolean encodeSet_2(long j, String str, @Nullable String[] strArr, int i7);

    private native boolean encodeString(long j, String str, @Nullable String str2);

    private native boolean encodeString_2(long j, String str, @Nullable String str2, int i7);

    public static MMKV f() {
        if (f30799e == null) {
            throw new IllegalStateException("You should Call MMKV.initialize() first.");
        }
        long defaultMMKV = getDefaultMMKV(1, null);
        if (defaultMMKV == 0) {
            throw new RuntimeException("Fail to create an MMKV instance [DefaultMMKV] in JNI");
        }
        if (!f30800f) {
            return new MMKV(defaultMMKV);
        }
        HashSet hashSet = f30798d;
        synchronized (hashSet) {
            try {
                if (!hashSet.contains(Long.valueOf(defaultMMKV))) {
                    if (!checkProcessMode(defaultMMKV)) {
                        throw new IllegalArgumentException("Opening a multi-process MMKV instance [DefaultMMKV] with SINGLE_PROCESS_MODE!");
                    }
                    hashSet.add(Long.valueOf(defaultMMKV));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return new MMKV(defaultMMKV);
    }

    private static native long getDefaultMMKV(int i7, @Nullable String str);

    private static native long getMMKVWithAshmemFD(String str, int i7, int i9, @Nullable String str2);

    private static native long getMMKVWithID(String str, int i7, @Nullable String str2, @Nullable String str3, long j);

    private static native long getMMKVWithIDAndSize(String str, int i7, int i9, @Nullable String str2);

    private native boolean isCompareBeforeSetEnabled();

    @FastNative
    private native boolean isEncryptionEnabled();

    @FastNative
    private native boolean isExpirationEnabled();

    public static native boolean isFileValid(String str, @Nullable String str2);

    private static native void jniInitialize(String str, String str2, int i7, boolean z3);

    private static void mmkvLogImp(int i7, String str, int i9, String str2, String str3) {
        int iOrdinal = f30797c[i7].ordinal();
        if (iOrdinal == 0) {
            Log.d("MMKV", str3);
            return;
        }
        if (iOrdinal == 1) {
            Log.i("MMKV", str3);
        } else if (iOrdinal == 2) {
            Log.w("MMKV", str3);
        } else {
            if (iOrdinal != 3) {
                return;
            }
            Log.e("MMKV", str3);
        }
    }

    @FastNative
    private native void nativeEnableCompareBeforeSet();

    public static void o(App app) {
        String str = app.getFilesDir().getAbsolutePath() + "/mmkv";
        if ((app.getApplicationInfo().flags & 2) == 0) {
            synchronized (f30798d) {
                f30800f = false;
            }
            Log.i("MMKV", "Disable checkProcessMode()");
        } else {
            synchronized (f30798d) {
                f30800f = true;
            }
            Log.i("MMKV", "Enable checkProcessMode()");
        }
        String absolutePath = app.getCacheDir().getAbsolutePath();
        System.loadLibrary("mmkv");
        jniInitialize(str, absolutePath, 1, false);
        f30799e = str;
    }

    private static void onContentChangedByOuterProcess(String str) {
    }

    public static native void onExit();

    private static int onMMKVCRCCheckFail(String str) {
        b bVar = b.f7963a;
        p(a.f7958b, "Recover strategic for " + str + " is " + bVar);
        Integer num = (Integer) f30795a.get(bVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private static int onMMKVFileLengthError(String str) {
        b bVar = b.f7963a;
        p(a.f7958b, "Recover strategic for " + str + " is " + bVar);
        Integer num = (Integer) f30795a.get(bVar);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static void p(a aVar, String str) {
        StackTraceElement stackTraceElement = Thread.currentThread().getStackTrace()[r0.length - 1];
        Integer num = (Integer) f30796b.get(aVar);
        mmkvLogImp(num == null ? 0 : num.intValue(), stackTraceElement.getFileName(), stackTraceElement.getLineNumber(), stackTraceElement.getMethodName(), str);
    }

    public static native int pageSize();

    public static native boolean removeStorage(String str, @Nullable String str2);

    private native void removeValueForKey(long j, String str);

    public static native long restoreAllFromDirectory(String str);

    public static native boolean restoreOneMMKVFromDirectory(String str, String str2, @Nullable String str3);

    private static native void setCallbackHandler(boolean z3, boolean z7);

    private static native void setLogLevel(int i7);

    private static native void setWantsContentChangeNotify(boolean z3);

    private native void sync(boolean z3);

    private native long totalSize(long j);

    private native int valueSize(long j, String str, boolean z3);

    public static native String version();

    private native int writeValueToNB(long j, String str, long j9, int i7);

    public final boolean a(String str, boolean z3) {
        return decodeBool(this.nativeHandle, str, z3);
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        sync(false);
    }

    public native int ashmemFD();

    public native int ashmemMetaFD();

    public final int b(String str, int i7) {
        return decodeInt(this.nativeHandle, str, i7);
    }

    public final long c(long j, String str) {
        return decodeLong(this.nativeHandle, str, j);
    }

    public native void checkContentChangedByOuterProcess();

    public native void checkReSetCryptKey(@Nullable String str);

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        clearAll();
        return this;
    }

    public native void clearAll();

    public native void clearAllWithKeepingSpace();

    public native void clearMemoryCache();

    public native void close();

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        sync(true);
        return true;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return containsKey(this.nativeHandle, str);
    }

    @Nullable
    public native String cryptKey();

    public final Parcelable d(Class cls, String str) {
        Parcelable.Creator creator;
        byte[] bArrDecodeBytes = decodeBytes(this.nativeHandle, str);
        if (bArrDecodeBytes == null) {
            return null;
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.unmarshall(bArrDecodeBytes, 0, bArrDecodeBytes.length);
        parcelObtain.setDataPosition(0);
        try {
            String string = cls.toString();
            HashMap map = f30801g;
            synchronized (map) {
                try {
                    creator = (Parcelable.Creator) map.get(string);
                    if (creator == null && (creator = (Parcelable.Creator) cls.getField("CREATOR").get(null)) != null) {
                        map.put(string, creator);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (creator != null) {
                return (Parcelable) creator.createFromParcel(parcelObtain);
            }
            throw new Exception("Parcelable protocol requires a non-null static Parcelable.Creator object called CREATOR on class " + string);
        } catch (Exception e2) {
            p(a.f7960d, e2.toString());
            return null;
        } finally {
            parcelObtain.recycle();
        }
    }

    public native boolean disableAutoKeyExpire();

    public native void disableCompareBeforeSet();

    public final String e(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return this;
    }

    public native boolean enableAutoKeyExpire(int i7);

    public final boolean g(int i7, String str) {
        return encodeInt(this.nativeHandle, str, i7);
    }

    @Override // android.content.SharedPreferences
    public final Map getAll() {
        throw new UnsupportedOperationException("Intentionally Not Supported. Use allKeys() instead, getAll() not implement because type-erasure inside mmkv");
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z3) {
        return decodeBool(this.nativeHandle, str, z3);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f5) {
        return decodeFloat(this.nativeHandle, str, f5);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i7) {
        return decodeInt(this.nativeHandle, str, i7);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return decodeLong(this.nativeHandle, str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return decodeString(this.nativeHandle, str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set getStringSet(String str, Set set) {
        String[] strArrDecodeStringSet = decodeStringSet(this.nativeHandle, str);
        if (strArrDecodeStringSet == null) {
            return set;
        }
        try {
            Set set2 = (Set) HashSet.class.newInstance();
            set2.addAll(Arrays.asList(strArrDecodeStringSet));
            return set2;
        } catch (IllegalAccessException | InstantiationException unused) {
            return set;
        }
    }

    public final boolean h(long j, String str) {
        return encodeLong(this.nativeHandle, str, j);
    }

    public final boolean i(String str, double d9) {
        return encodeDouble(this.nativeHandle, str, d9);
    }

    public final boolean j(String str, float f5) {
        return encodeFloat(this.nativeHandle, str, f5);
    }

    public final boolean k(String str, Parcelable parcelable) {
        if (parcelable == null) {
            return encodeBytes(this.nativeHandle, str, null);
        }
        Parcel parcelObtain = Parcel.obtain();
        parcelable.writeToParcel(parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        return encodeBytes(this.nativeHandle, str, bArrMarshall);
    }

    public final boolean l(String str, String str2) {
        return encodeString(this.nativeHandle, str, str2);
    }

    public native void lock();

    public final boolean m(String str, boolean z3) {
        return encodeBool(this.nativeHandle, str, z3);
    }

    public native String mmapID();

    public final boolean n(String str, byte[] bArr) {
        return encodeBytes(this.nativeHandle, str, bArr);
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z3) {
        encodeBool(this.nativeHandle, str, z3);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f5) {
        encodeFloat(this.nativeHandle, str, f5);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i7) {
        encodeInt(this.nativeHandle, str, i7);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        encodeLong(this.nativeHandle, str, j);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        encodeString(this.nativeHandle, str, str2);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set set) {
        encodeSet(this.nativeHandle, str, set == null ? null : (String[]) set.toArray(new String[0]));
        return this;
    }

    public native boolean reKey(@Nullable String str);

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        removeValueForKey(this.nativeHandle, str);
        return this;
    }

    public native void removeValuesForKeys(String[] strArr);

    public native void trim();

    public native boolean tryLock();

    public native void unlock();

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        throw new UnsupportedOperationException("Intentionally Not implement in MMKV");
    }
}
