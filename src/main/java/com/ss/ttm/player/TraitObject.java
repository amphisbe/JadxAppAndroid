package com.ss.ttm.player;

/* JADX INFO: loaded from: classes3.dex */
@JNINamespace("PLAYER")
public class TraitObject {
    public static final int ExtVoice = 1;
    public static final int HLSChooseStream = 7;
    public static final int Illegal = 0;
    private long mNativeObj;
    private ReleaseNativeTrait mReleaseFunc;
    private final int mType;
    private final int mVersion;

    public interface ReleaseNativeTrait {
        void releaseNativeTrait(long j);
    }

    public TraitObject(int i7, long j) {
        this.mType = i7;
        this.mVersion = -1;
        this.mNativeObj = j;
    }

    private native void nativeRelease(long j);

    @CalledByNative
    private long takeNativeObj() {
        long j = this.mNativeObj;
        this.mNativeObj = 0L;
        return j;
    }

    public final void release() {
        long jTakeNativeObj = takeNativeObj();
        if (jTakeNativeObj != 0) {
            try {
                nativeRelease(jTakeNativeObj);
            } catch (UnsatisfiedLinkError unused) {
                if (this.mReleaseFunc != null) {
                    this.mReleaseFunc.releaseNativeTrait(jTakeNativeObj);
                }
            }
        }
    }

    @CalledByNative
    public boolean sameAs(TraitObject traitObject) {
        if (traitObject == null) {
            return false;
        }
        return equals(traitObject);
    }

    public final void setReleaseFunc(ReleaseNativeTrait releaseNativeTrait) {
        this.mReleaseFunc = releaseNativeTrait;
    }

    public final int type() {
        return this.mType;
    }

    public final int version() {
        return this.mVersion;
    }

    public TraitObject(int i7, int i9, long j) {
        this.mType = i7;
        this.mVersion = i9;
        this.mNativeObj = 0L;
    }
}
