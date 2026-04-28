package androidx.media;

import M1.a;
import M1.b;
import android.media.AudioAttributes;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(a aVar) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f10220a = (AudioAttributes) aVar.g(audioAttributesImplApi21.f10220a, 1);
        audioAttributesImplApi21.f10221b = aVar.f(audioAttributesImplApi21.f10221b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, a aVar) {
        aVar.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f10220a;
        aVar.i(1);
        ((b) aVar).f5616e.writeParcelable(audioAttributes, 0);
        aVar.j(audioAttributesImplApi21.f10221b, 2);
    }
}
