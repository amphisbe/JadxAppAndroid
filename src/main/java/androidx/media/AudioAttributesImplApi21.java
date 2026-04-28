package androidx.media;

import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public AudioAttributes f10220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10221b = -1;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f10220a.equals(((AudioAttributesImplApi21) obj).f10220a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f10220a.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f10220a;
    }
}
