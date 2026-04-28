package androidx.media;

import M1.a;

/* JADX INFO: loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(a aVar) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f10222a = aVar.f(audioAttributesImplBase.f10222a, 1);
        audioAttributesImplBase.f10223b = aVar.f(audioAttributesImplBase.f10223b, 2);
        audioAttributesImplBase.f10224c = aVar.f(audioAttributesImplBase.f10224c, 3);
        audioAttributesImplBase.f10225d = aVar.f(audioAttributesImplBase.f10225d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, a aVar) {
        aVar.getClass();
        aVar.j(audioAttributesImplBase.f10222a, 1);
        aVar.j(audioAttributesImplBase.f10223b, 2);
        aVar.j(audioAttributesImplBase.f10224c, 3);
        aVar.j(audioAttributesImplBase.f10225d, 4);
    }
}
