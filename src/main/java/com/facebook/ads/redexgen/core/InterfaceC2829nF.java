package com.facebook.ads.redexgen.core;

import android.os.Looper;
import com.facebook.ads.androidx.media3.common.Timeline;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.nF, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC2829nF extends InterfaceC12042s, CX, ET, C9Q {

    @MetaExoPlayerCustomization(type = {"TEMPORARY"}, value = "Temporary Noop Implementation until we completely migrate")
    public static final InterfaceC2829nF A00 = new InterfaceC2829nF() { // from class: com.facebook.ads.redexgen.X.9S
        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void ACv(C2875o0 c2875o0) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void ACw(List list) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AD6(int i7, C2773mL c2773mL, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADw(int i7, C2773mL c2773mL, CE ce, CG cg) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void ADy(int i7, C2773mL c2773mL, CE ce, CG cg, Object obj, Object obj2) {
        }

        @Override // com.facebook.ads.redexgen.core.CX
        public final /* synthetic */ void AE1(int i7, C2773mL c2773mL, CE ce, CG cg, IOException iOException, boolean z3) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AEb(C2910ob c2910ob) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AEd(C2912od c2912od) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AEf(boolean z3, int i7) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AFB() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AFQ(Timeline timeline, int i7) {
            AbstractC12032r.A00(this, timeline, i7);
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC12042s
        public final /* synthetic */ void AFU(C2881o6 c2881o6) {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC2829nF
        public final void AC5() {
        }

        @Override // com.facebook.ads.redexgen.core.InterfaceC2829nF
        public final void AIv(InterfaceC12112z interfaceC12112z, Looper looper) {
        }
    };

    void AC5();

    void AIv(InterfaceC12112z interfaceC12112z, Looper looper);
}
