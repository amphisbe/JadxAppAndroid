package com.applovin.impl;

import com.applovin.impl.adview.AppLovinTouchToClickListener;
import com.applovin.impl.i4;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinEventTypes;
import com.ss.ttvideoengine.superresolution.SRStrategy;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class l4 implements Comparable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final l4 f14261A;

    /* JADX INFO: renamed from: A0, reason: collision with root package name */
    public static final l4 f14262A0;

    /* JADX INFO: renamed from: A1, reason: collision with root package name */
    public static final l4 f14263A1;

    /* JADX INFO: renamed from: A2, reason: collision with root package name */
    public static final l4 f14264A2;
    public static final l4 A3;

    /* JADX INFO: renamed from: A4, reason: collision with root package name */
    public static final l4 f14265A4;

    /* JADX INFO: renamed from: A5, reason: collision with root package name */
    public static final l4 f14266A5;

    /* JADX INFO: renamed from: A6, reason: collision with root package name */
    public static final l4 f14267A6;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final l4 f14268B;

    /* JADX INFO: renamed from: B0, reason: collision with root package name */
    public static final l4 f14269B0;

    /* JADX INFO: renamed from: B1, reason: collision with root package name */
    public static final l4 f14270B1;

    /* JADX INFO: renamed from: B2, reason: collision with root package name */
    public static final l4 f14271B2;

    /* JADX INFO: renamed from: B3, reason: collision with root package name */
    public static final l4 f14272B3;

    /* JADX INFO: renamed from: B4, reason: collision with root package name */
    public static final l4 f14273B4;

    /* JADX INFO: renamed from: B5, reason: collision with root package name */
    public static final l4 f14274B5;

    /* JADX INFO: renamed from: B6, reason: collision with root package name */
    public static final l4 f14275B6;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final l4 f14276C;

    /* JADX INFO: renamed from: C0, reason: collision with root package name */
    public static final l4 f14277C0;

    /* JADX INFO: renamed from: C1, reason: collision with root package name */
    public static final l4 f14278C1;

    /* JADX INFO: renamed from: C2, reason: collision with root package name */
    public static final l4 f14279C2;

    /* JADX INFO: renamed from: C3, reason: collision with root package name */
    public static final l4 f14280C3;

    /* JADX INFO: renamed from: C4, reason: collision with root package name */
    public static final l4 f14281C4;

    /* JADX INFO: renamed from: C5, reason: collision with root package name */
    public static final l4 f14282C5;

    /* JADX INFO: renamed from: C6, reason: collision with root package name */
    public static final l4 f14283C6;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final l4 f14284D;

    /* JADX INFO: renamed from: D0, reason: collision with root package name */
    public static final l4 f14285D0;

    /* JADX INFO: renamed from: D1, reason: collision with root package name */
    public static final l4 f14286D1;

    /* JADX INFO: renamed from: D2, reason: collision with root package name */
    public static final l4 f14287D2;

    /* JADX INFO: renamed from: D3, reason: collision with root package name */
    public static final l4 f14288D3;

    /* JADX INFO: renamed from: D4, reason: collision with root package name */
    public static final l4 f14289D4;

    /* JADX INFO: renamed from: D5, reason: collision with root package name */
    public static final l4 f14290D5;

    /* JADX INFO: renamed from: D6, reason: collision with root package name */
    public static final l4 f14291D6;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final l4 f14292E;

    /* JADX INFO: renamed from: E0, reason: collision with root package name */
    public static final l4 f14293E0;

    /* JADX INFO: renamed from: E1, reason: collision with root package name */
    public static final l4 f14294E1;

    /* JADX INFO: renamed from: E2, reason: collision with root package name */
    public static final l4 f14295E2;

    /* JADX INFO: renamed from: E3, reason: collision with root package name */
    public static final l4 f14296E3;

    /* JADX INFO: renamed from: E4, reason: collision with root package name */
    public static final l4 f14297E4;

    /* JADX INFO: renamed from: E5, reason: collision with root package name */
    public static final l4 f14298E5;

    /* JADX INFO: renamed from: E6, reason: collision with root package name */
    public static final l4 f14299E6;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final l4 f14300F;

    /* JADX INFO: renamed from: F0, reason: collision with root package name */
    public static final l4 f14301F0;

    /* JADX INFO: renamed from: F1, reason: collision with root package name */
    public static final l4 f14302F1;

    /* JADX INFO: renamed from: F2, reason: collision with root package name */
    public static final l4 f14303F2;

    /* JADX INFO: renamed from: F3, reason: collision with root package name */
    public static final l4 f14304F3;

    /* JADX INFO: renamed from: F4, reason: collision with root package name */
    public static final l4 f14305F4;

    /* JADX INFO: renamed from: F5, reason: collision with root package name */
    public static final l4 f14306F5;

    /* JADX INFO: renamed from: F6, reason: collision with root package name */
    public static final l4 f14307F6;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final l4 f14308G;

    /* JADX INFO: renamed from: G0, reason: collision with root package name */
    public static final l4 f14309G0;

    /* JADX INFO: renamed from: G1, reason: collision with root package name */
    public static final l4 f14310G1;

    /* JADX INFO: renamed from: G2, reason: collision with root package name */
    public static final l4 f14311G2;

    /* JADX INFO: renamed from: G3, reason: collision with root package name */
    public static final l4 f14312G3;
    public static final l4 G4;

    /* JADX INFO: renamed from: G5, reason: collision with root package name */
    public static final l4 f14313G5;

    /* JADX INFO: renamed from: G6, reason: collision with root package name */
    public static final l4 f14314G6;
    public static final l4 H;

    /* JADX INFO: renamed from: H0, reason: collision with root package name */
    public static final l4 f14315H0;

    /* JADX INFO: renamed from: H1, reason: collision with root package name */
    public static final l4 f14316H1;

    /* JADX INFO: renamed from: H2, reason: collision with root package name */
    public static final l4 f14317H2;

    /* JADX INFO: renamed from: H3, reason: collision with root package name */
    public static final l4 f14318H3;

    /* JADX INFO: renamed from: H4, reason: collision with root package name */
    public static final l4 f14319H4;

    /* JADX INFO: renamed from: H5, reason: collision with root package name */
    public static final l4 f14320H5;
    public static final l4 H6;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final l4 f14321I;

    /* JADX INFO: renamed from: I0, reason: collision with root package name */
    public static final l4 f14322I0;

    /* JADX INFO: renamed from: I1, reason: collision with root package name */
    public static final l4 f14323I1;

    /* JADX INFO: renamed from: I2, reason: collision with root package name */
    public static final l4 f14324I2;

    /* JADX INFO: renamed from: I3, reason: collision with root package name */
    public static final l4 f14325I3;

    /* JADX INFO: renamed from: I4, reason: collision with root package name */
    public static final l4 f14326I4;

    /* JADX INFO: renamed from: I5, reason: collision with root package name */
    public static final l4 f14327I5;

    /* JADX INFO: renamed from: I6, reason: collision with root package name */
    public static final l4 f14328I6;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final l4 f14329J;

    /* JADX INFO: renamed from: J0, reason: collision with root package name */
    public static final l4 f14330J0;

    /* JADX INFO: renamed from: J1, reason: collision with root package name */
    public static final l4 f14331J1;

    /* JADX INFO: renamed from: J2, reason: collision with root package name */
    public static final l4 f14332J2;

    /* JADX INFO: renamed from: J3, reason: collision with root package name */
    public static final l4 f14333J3;

    /* JADX INFO: renamed from: J4, reason: collision with root package name */
    public static final l4 f14334J4;

    /* JADX INFO: renamed from: J5, reason: collision with root package name */
    public static final l4 f14335J5;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final l4 f14336K;

    /* JADX INFO: renamed from: K0, reason: collision with root package name */
    public static final l4 f14337K0;
    public static final l4 K1;

    /* JADX INFO: renamed from: K2, reason: collision with root package name */
    public static final l4 f14338K2;
    public static final l4 K3;

    /* JADX INFO: renamed from: K4, reason: collision with root package name */
    public static final l4 f14339K4;

    /* JADX INFO: renamed from: K5, reason: collision with root package name */
    public static final l4 f14340K5;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final l4 f14341L;

    /* JADX INFO: renamed from: L0, reason: collision with root package name */
    public static final l4 f14342L0;

    /* JADX INFO: renamed from: L1, reason: collision with root package name */
    public static final l4 f14343L1;

    /* JADX INFO: renamed from: L2, reason: collision with root package name */
    public static final l4 f14344L2;

    /* JADX INFO: renamed from: L3, reason: collision with root package name */
    public static final l4 f14345L3;

    /* JADX INFO: renamed from: L4, reason: collision with root package name */
    public static final l4 f14346L4;

    /* JADX INFO: renamed from: L5, reason: collision with root package name */
    public static final l4 f14347L5;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final l4 f14348M;

    /* JADX INFO: renamed from: M0, reason: collision with root package name */
    public static final l4 f14349M0;

    /* JADX INFO: renamed from: M1, reason: collision with root package name */
    public static final l4 f14350M1;

    /* JADX INFO: renamed from: M2, reason: collision with root package name */
    public static final l4 f14351M2;

    /* JADX INFO: renamed from: M3, reason: collision with root package name */
    public static final l4 f14352M3;

    /* JADX INFO: renamed from: M4, reason: collision with root package name */
    public static final l4 f14353M4;

    /* JADX INFO: renamed from: M5, reason: collision with root package name */
    public static final l4 f14354M5;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final l4 f14355N;

    /* JADX INFO: renamed from: N0, reason: collision with root package name */
    public static final l4 f14356N0;
    public static final l4 N1;
    public static final l4 N2;

    /* JADX INFO: renamed from: N3, reason: collision with root package name */
    public static final l4 f14357N3;

    /* JADX INFO: renamed from: N4, reason: collision with root package name */
    public static final l4 f14358N4;
    public static final l4 N5;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final l4 f14359O;

    /* JADX INFO: renamed from: O0, reason: collision with root package name */
    public static final l4 f14360O0;

    /* JADX INFO: renamed from: O1, reason: collision with root package name */
    public static final l4 f14361O1;

    /* JADX INFO: renamed from: O2, reason: collision with root package name */
    public static final l4 f14362O2;

    /* JADX INFO: renamed from: O3, reason: collision with root package name */
    public static final l4 f14363O3;

    /* JADX INFO: renamed from: O4, reason: collision with root package name */
    public static final l4 f14364O4;

    /* JADX INFO: renamed from: O5, reason: collision with root package name */
    public static final l4 f14365O5;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final l4 f14366P;

    /* JADX INFO: renamed from: P0, reason: collision with root package name */
    public static final l4 f14367P0;

    /* JADX INFO: renamed from: P1, reason: collision with root package name */
    public static final l4 f14368P1;

    /* JADX INFO: renamed from: P2, reason: collision with root package name */
    public static final l4 f14369P2;

    /* JADX INFO: renamed from: P3, reason: collision with root package name */
    public static final l4 f14370P3;

    /* JADX INFO: renamed from: P4, reason: collision with root package name */
    public static final l4 f14371P4;

    /* JADX INFO: renamed from: P5, reason: collision with root package name */
    public static final l4 f14372P5;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final l4 f14373Q;

    /* JADX INFO: renamed from: Q0, reason: collision with root package name */
    public static final l4 f14374Q0;

    /* JADX INFO: renamed from: Q1, reason: collision with root package name */
    public static final l4 f14375Q1;

    /* JADX INFO: renamed from: Q2, reason: collision with root package name */
    public static final l4 f14376Q2;

    /* JADX INFO: renamed from: Q3, reason: collision with root package name */
    public static final l4 f14377Q3;

    /* JADX INFO: renamed from: Q4, reason: collision with root package name */
    public static final l4 f14378Q4;

    /* JADX INFO: renamed from: Q5, reason: collision with root package name */
    public static final l4 f14379Q5;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final l4 f14380R;

    /* JADX INFO: renamed from: R0, reason: collision with root package name */
    public static final l4 f14381R0;

    /* JADX INFO: renamed from: R1, reason: collision with root package name */
    public static final l4 f14382R1;
    public static final l4 R2;

    /* JADX INFO: renamed from: R3, reason: collision with root package name */
    public static final l4 f14383R3;

    /* JADX INFO: renamed from: R4, reason: collision with root package name */
    public static final l4 f14384R4;

    /* JADX INFO: renamed from: R5, reason: collision with root package name */
    public static final l4 f14385R5;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final l4 f14386S;

    /* JADX INFO: renamed from: S0, reason: collision with root package name */
    public static final l4 f14387S0;

    /* JADX INFO: renamed from: S1, reason: collision with root package name */
    public static final l4 f14388S1;

    /* JADX INFO: renamed from: S2, reason: collision with root package name */
    public static final l4 f14389S2;

    /* JADX INFO: renamed from: S3, reason: collision with root package name */
    public static final l4 f14390S3;

    /* JADX INFO: renamed from: S4, reason: collision with root package name */
    public static final l4 f14391S4;
    public static final l4 S5;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final l4 f14392T;

    /* JADX INFO: renamed from: T0, reason: collision with root package name */
    public static final l4 f14393T0;

    /* JADX INFO: renamed from: T1, reason: collision with root package name */
    public static final l4 f14394T1;

    /* JADX INFO: renamed from: T2, reason: collision with root package name */
    public static final l4 f14395T2;

    /* JADX INFO: renamed from: T3, reason: collision with root package name */
    public static final l4 f14396T3;

    /* JADX INFO: renamed from: T4, reason: collision with root package name */
    public static final l4 f14397T4;

    /* JADX INFO: renamed from: T5, reason: collision with root package name */
    public static final l4 f14398T5;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final l4 f14399U;

    /* JADX INFO: renamed from: U0, reason: collision with root package name */
    public static final l4 f14400U0;

    /* JADX INFO: renamed from: U1, reason: collision with root package name */
    public static final l4 f14401U1;

    /* JADX INFO: renamed from: U2, reason: collision with root package name */
    public static final l4 f14402U2;

    /* JADX INFO: renamed from: U3, reason: collision with root package name */
    public static final l4 f14403U3;

    /* JADX INFO: renamed from: U4, reason: collision with root package name */
    public static final l4 f14404U4;

    /* JADX INFO: renamed from: U5, reason: collision with root package name */
    public static final l4 f14405U5;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public static final l4 f14406V;

    /* JADX INFO: renamed from: V0, reason: collision with root package name */
    public static final l4 f14407V0;

    /* JADX INFO: renamed from: V1, reason: collision with root package name */
    public static final l4 f14408V1;

    /* JADX INFO: renamed from: V2, reason: collision with root package name */
    public static final l4 f14409V2;

    /* JADX INFO: renamed from: V3, reason: collision with root package name */
    public static final l4 f14410V3;

    /* JADX INFO: renamed from: V4, reason: collision with root package name */
    public static final l4 f14411V4;

    /* JADX INFO: renamed from: V5, reason: collision with root package name */
    public static final l4 f14412V5;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final l4 f14413W;

    /* JADX INFO: renamed from: W0, reason: collision with root package name */
    public static final l4 f14414W0;

    /* JADX INFO: renamed from: W1, reason: collision with root package name */
    public static final l4 f14415W1;

    /* JADX INFO: renamed from: W2, reason: collision with root package name */
    public static final l4 f14416W2;

    /* JADX INFO: renamed from: W3, reason: collision with root package name */
    public static final l4 f14417W3;

    /* JADX INFO: renamed from: W4, reason: collision with root package name */
    public static final l4 f14418W4;

    /* JADX INFO: renamed from: W5, reason: collision with root package name */
    public static final l4 f14419W5;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final l4 f14420X;

    /* JADX INFO: renamed from: X0, reason: collision with root package name */
    public static final l4 f14421X0;

    /* JADX INFO: renamed from: X1, reason: collision with root package name */
    public static final l4 f14422X1;

    /* JADX INFO: renamed from: X2, reason: collision with root package name */
    public static final l4 f14423X2;

    /* JADX INFO: renamed from: X3, reason: collision with root package name */
    public static final l4 f14424X3;

    /* JADX INFO: renamed from: X4, reason: collision with root package name */
    public static final l4 f14425X4;

    /* JADX INFO: renamed from: X5, reason: collision with root package name */
    public static final l4 f14426X5;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final l4 f14427Y;

    /* JADX INFO: renamed from: Y0, reason: collision with root package name */
    public static final l4 f14428Y0;

    /* JADX INFO: renamed from: Y1, reason: collision with root package name */
    public static final l4 f14429Y1;

    /* JADX INFO: renamed from: Y2, reason: collision with root package name */
    public static final l4 f14430Y2;

    /* JADX INFO: renamed from: Y3, reason: collision with root package name */
    public static final l4 f14431Y3;

    /* JADX INFO: renamed from: Y4, reason: collision with root package name */
    public static final l4 f14432Y4;

    /* JADX INFO: renamed from: Y5, reason: collision with root package name */
    public static final l4 f14433Y5;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final l4 f14434Z;

    /* JADX INFO: renamed from: Z0, reason: collision with root package name */
    public static final l4 f14435Z0;

    /* JADX INFO: renamed from: Z1, reason: collision with root package name */
    public static final l4 f14436Z1;
    public static final l4 Z2;

    /* JADX INFO: renamed from: Z3, reason: collision with root package name */
    public static final l4 f14437Z3;

    /* JADX INFO: renamed from: Z4, reason: collision with root package name */
    public static final l4 f14438Z4;

    /* JADX INFO: renamed from: Z5, reason: collision with root package name */
    public static final l4 f14439Z5;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final l4 f14440a0;

    /* JADX INFO: renamed from: a1, reason: collision with root package name */
    public static final l4 f14441a1;

    /* JADX INFO: renamed from: a2, reason: collision with root package name */
    public static final l4 f14442a2;
    public static final l4 a3;

    /* JADX INFO: renamed from: a4, reason: collision with root package name */
    public static final l4 f14443a4;

    /* JADX INFO: renamed from: a5, reason: collision with root package name */
    public static final l4 f14444a5;

    /* JADX INFO: renamed from: a6, reason: collision with root package name */
    public static final l4 f14445a6;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final l4 f14446b0;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    public static final l4 f14447b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    public static final l4 f14448b2;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final l4 f14449b3;

    /* JADX INFO: renamed from: b4, reason: collision with root package name */
    public static final l4 f14450b4;

    /* JADX INFO: renamed from: b5, reason: collision with root package name */
    public static final l4 f14451b5;

    /* JADX INFO: renamed from: b6, reason: collision with root package name */
    public static final l4 f14452b6;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final l4 f14454c0;

    /* JADX INFO: renamed from: c1, reason: collision with root package name */
    public static final l4 f14455c1;

    /* JADX INFO: renamed from: c2, reason: collision with root package name */
    public static final l4 f14456c2;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final l4 f14457c3;

    /* JADX INFO: renamed from: c4, reason: collision with root package name */
    public static final l4 f14458c4;
    public static final l4 c5;

    /* JADX INFO: renamed from: c6, reason: collision with root package name */
    public static final l4 f14459c6;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final l4 f14461d0;

    /* JADX INFO: renamed from: d1, reason: collision with root package name */
    public static final l4 f14462d1;

    /* JADX INFO: renamed from: d2, reason: collision with root package name */
    public static final l4 f14463d2;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final l4 f14464d3;

    /* JADX INFO: renamed from: d4, reason: collision with root package name */
    public static final l4 f14465d4;

    /* JADX INFO: renamed from: d5, reason: collision with root package name */
    public static final l4 f14466d5;

    /* JADX INFO: renamed from: d6, reason: collision with root package name */
    public static final l4 f14467d6;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l4 f14468e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final l4 f14469e0;

    /* JADX INFO: renamed from: e1, reason: collision with root package name */
    public static final l4 f14470e1;
    public static final l4 e2;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final l4 f14471e3;

    /* JADX INFO: renamed from: e4, reason: collision with root package name */
    public static final l4 f14472e4;

    /* JADX INFO: renamed from: e5, reason: collision with root package name */
    public static final l4 f14473e5;

    /* JADX INFO: renamed from: e6, reason: collision with root package name */
    public static final l4 f14474e6;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final l4 f14475f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final l4 f14476f0;

    /* JADX INFO: renamed from: f1, reason: collision with root package name */
    public static final l4 f14477f1;

    /* JADX INFO: renamed from: f2, reason: collision with root package name */
    public static final l4 f14478f2;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final l4 f14479f3;

    /* JADX INFO: renamed from: f4, reason: collision with root package name */
    public static final l4 f14480f4;
    public static final l4 f5;

    /* JADX INFO: renamed from: f6, reason: collision with root package name */
    public static final l4 f14481f6;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l4 f14482g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final l4 f14483g0;

    /* JADX INFO: renamed from: g1, reason: collision with root package name */
    public static final l4 f14484g1;

    /* JADX INFO: renamed from: g2, reason: collision with root package name */
    public static final l4 f14485g2;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final l4 f14486g3;

    /* JADX INFO: renamed from: g4, reason: collision with root package name */
    public static final l4 f14487g4;

    /* JADX INFO: renamed from: g5, reason: collision with root package name */
    public static final l4 f14488g5;

    /* JADX INFO: renamed from: g6, reason: collision with root package name */
    public static final l4 f14489g6;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final l4 f14490h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final l4 f14491h0;

    /* JADX INFO: renamed from: h1, reason: collision with root package name */
    public static final l4 f14492h1;

    /* JADX INFO: renamed from: h2, reason: collision with root package name */
    public static final l4 f14493h2;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final l4 f14494h3;

    /* JADX INFO: renamed from: h4, reason: collision with root package name */
    public static final l4 f14495h4;

    /* JADX INFO: renamed from: h5, reason: collision with root package name */
    public static final l4 f14496h5;

    /* JADX INFO: renamed from: h6, reason: collision with root package name */
    public static final l4 f14497h6;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final l4 f14498i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final l4 f14499i0;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    public static final l4 f14500i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    public static final l4 f14501i2;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final l4 f14502i3;

    /* JADX INFO: renamed from: i4, reason: collision with root package name */
    public static final l4 f14503i4;

    /* JADX INFO: renamed from: i5, reason: collision with root package name */
    public static final l4 f14504i5;

    /* JADX INFO: renamed from: i6, reason: collision with root package name */
    public static final l4 f14505i6;
    public static final l4 j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final l4 f14506j0;

    /* JADX INFO: renamed from: j1, reason: collision with root package name */
    public static final l4 f14507j1;

    /* JADX INFO: renamed from: j2, reason: collision with root package name */
    public static final l4 f14508j2;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final l4 f14509j3;

    /* JADX INFO: renamed from: j4, reason: collision with root package name */
    public static final l4 f14510j4;

    /* JADX INFO: renamed from: j5, reason: collision with root package name */
    public static final l4 f14511j5;

    /* JADX INFO: renamed from: j6, reason: collision with root package name */
    public static final l4 f14512j6;
    public static final l4 k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final l4 f14513k0;

    /* JADX INFO: renamed from: k1, reason: collision with root package name */
    public static final l4 f14514k1;

    /* JADX INFO: renamed from: k2, reason: collision with root package name */
    public static final l4 f14515k2;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final l4 f14516k3;

    /* JADX INFO: renamed from: k4, reason: collision with root package name */
    public static final l4 f14517k4;

    /* JADX INFO: renamed from: k5, reason: collision with root package name */
    public static final l4 f14518k5;

    /* JADX INFO: renamed from: k6, reason: collision with root package name */
    public static final l4 f14519k6;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final l4 f14520l;
    public static final l4 l0;

    /* JADX INFO: renamed from: l1, reason: collision with root package name */
    public static final l4 f14521l1;

    /* JADX INFO: renamed from: l2, reason: collision with root package name */
    public static final l4 f14522l2;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final l4 f14523l3;

    /* JADX INFO: renamed from: l4, reason: collision with root package name */
    public static final l4 f14524l4;

    /* JADX INFO: renamed from: l5, reason: collision with root package name */
    public static final l4 f14525l5;

    /* JADX INFO: renamed from: l6, reason: collision with root package name */
    public static final l4 f14526l6;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final l4 f14527m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final l4 f14528m0;

    /* JADX INFO: renamed from: m1, reason: collision with root package name */
    public static final l4 f14529m1;

    /* JADX INFO: renamed from: m2, reason: collision with root package name */
    public static final l4 f14530m2;
    public static final l4 m3;

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    public static final l4 f14531m4;

    /* JADX INFO: renamed from: m5, reason: collision with root package name */
    public static final l4 f14532m5;

    /* JADX INFO: renamed from: m6, reason: collision with root package name */
    public static final l4 f14533m6;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final l4 f14534n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final l4 f14535n0;

    /* JADX INFO: renamed from: n1, reason: collision with root package name */
    public static final l4 f14536n1;

    /* JADX INFO: renamed from: n2, reason: collision with root package name */
    public static final l4 f14537n2;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final l4 f14538n3;

    /* JADX INFO: renamed from: n4, reason: collision with root package name */
    public static final l4 f14539n4;

    /* JADX INFO: renamed from: n5, reason: collision with root package name */
    public static final l4 f14540n5;

    /* JADX INFO: renamed from: n6, reason: collision with root package name */
    public static final l4 f14541n6;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l4 f14542o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final l4 f14543o0;

    /* JADX INFO: renamed from: o1, reason: collision with root package name */
    public static final l4 f14544o1;

    /* JADX INFO: renamed from: o2, reason: collision with root package name */
    public static final l4 f14545o2;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final l4 f14546o3;

    /* JADX INFO: renamed from: o4, reason: collision with root package name */
    public static final l4 f14547o4;

    /* JADX INFO: renamed from: o5, reason: collision with root package name */
    public static final l4 f14548o5;

    /* JADX INFO: renamed from: o6, reason: collision with root package name */
    public static final l4 f14549o6;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l4 f14550p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final l4 f14551p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final l4 f14552p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final l4 f14553p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final l4 f14554p3;

    /* JADX INFO: renamed from: p4, reason: collision with root package name */
    public static final l4 f14555p4;

    /* JADX INFO: renamed from: p5, reason: collision with root package name */
    public static final l4 f14556p5;

    /* JADX INFO: renamed from: p6, reason: collision with root package name */
    public static final l4 f14557p6;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l4 f14558q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final l4 f14559q0;

    /* JADX INFO: renamed from: q1, reason: collision with root package name */
    public static final l4 f14560q1;

    /* JADX INFO: renamed from: q2, reason: collision with root package name */
    public static final l4 f14561q2;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final l4 f14562q3;

    /* JADX INFO: renamed from: q4, reason: collision with root package name */
    public static final l4 f14563q4;

    /* JADX INFO: renamed from: q5, reason: collision with root package name */
    public static final l4 f14564q5;

    /* JADX INFO: renamed from: q6, reason: collision with root package name */
    public static final l4 f14565q6;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l4 f14566r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final l4 f14567r0;

    /* JADX INFO: renamed from: r1, reason: collision with root package name */
    public static final l4 f14568r1;

    /* JADX INFO: renamed from: r2, reason: collision with root package name */
    public static final l4 f14569r2;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final l4 f14570r3;

    /* JADX INFO: renamed from: r4, reason: collision with root package name */
    public static final l4 f14571r4;

    /* JADX INFO: renamed from: r5, reason: collision with root package name */
    public static final l4 f14572r5;

    /* JADX INFO: renamed from: r6, reason: collision with root package name */
    public static final l4 f14573r6;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final l4 f14574s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final l4 f14575s0;

    /* JADX INFO: renamed from: s1, reason: collision with root package name */
    public static final l4 f14576s1;

    /* JADX INFO: renamed from: s2, reason: collision with root package name */
    public static final l4 f14577s2;
    public static final l4 s3;

    /* JADX INFO: renamed from: s4, reason: collision with root package name */
    public static final l4 f14578s4;
    public static final l4 s5;

    /* JADX INFO: renamed from: s6, reason: collision with root package name */
    public static final l4 f14579s6;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l4 f14580t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final l4 f14581t0;

    /* JADX INFO: renamed from: t1, reason: collision with root package name */
    public static final l4 f14582t1;

    /* JADX INFO: renamed from: t2, reason: collision with root package name */
    public static final l4 f14583t2;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final l4 f14584t3;

    /* JADX INFO: renamed from: t4, reason: collision with root package name */
    public static final l4 f14585t4;

    /* JADX INFO: renamed from: t5, reason: collision with root package name */
    public static final l4 f14586t5;

    /* JADX INFO: renamed from: t6, reason: collision with root package name */
    public static final l4 f14587t6;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final l4 f14588u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final l4 f14589u0;

    /* JADX INFO: renamed from: u1, reason: collision with root package name */
    public static final l4 f14590u1;

    /* JADX INFO: renamed from: u2, reason: collision with root package name */
    public static final l4 f14591u2;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final l4 f14592u3;

    /* JADX INFO: renamed from: u4, reason: collision with root package name */
    public static final l4 f14593u4;

    /* JADX INFO: renamed from: u5, reason: collision with root package name */
    public static final l4 f14594u5;

    /* JADX INFO: renamed from: u6, reason: collision with root package name */
    public static final l4 f14595u6;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final l4 f14596v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final l4 f14597v0;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    public static final l4 f14598v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    public static final l4 f14599v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final l4 f14600v3;

    /* JADX INFO: renamed from: v4, reason: collision with root package name */
    public static final l4 f14601v4;

    /* JADX INFO: renamed from: v5, reason: collision with root package name */
    public static final l4 f14602v5;

    /* JADX INFO: renamed from: v6, reason: collision with root package name */
    public static final l4 f14603v6;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final l4 f14604w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final l4 f14605w0;

    /* JADX INFO: renamed from: w1, reason: collision with root package name */
    public static final l4 f14606w1;

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final l4 f14607w2;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final l4 f14608w3;

    /* JADX INFO: renamed from: w4, reason: collision with root package name */
    public static final l4 f14609w4;

    /* JADX INFO: renamed from: w5, reason: collision with root package name */
    public static final l4 f14610w5;

    /* JADX INFO: renamed from: w6, reason: collision with root package name */
    public static final l4 f14611w6;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final l4 f14612x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final l4 f14613x0;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    public static final l4 f14614x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final l4 f14615x2;
    public static final l4 x3;

    /* JADX INFO: renamed from: x4, reason: collision with root package name */
    public static final l4 f14616x4;

    /* JADX INFO: renamed from: x5, reason: collision with root package name */
    public static final l4 f14617x5;

    /* JADX INFO: renamed from: x6, reason: collision with root package name */
    public static final l4 f14618x6;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final l4 f14619y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final l4 f14620y0;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    public static final l4 f14621y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final l4 f14622y2;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public static final l4 f14623y3;

    /* JADX INFO: renamed from: y4, reason: collision with root package name */
    public static final l4 f14624y4;

    /* JADX INFO: renamed from: y5, reason: collision with root package name */
    public static final l4 f14625y5;

    /* JADX INFO: renamed from: y6, reason: collision with root package name */
    public static final l4 f14626y6;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final l4 f14627z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final l4 f14628z0;

    /* JADX INFO: renamed from: z1, reason: collision with root package name */
    public static final l4 f14629z1;

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final l4 f14630z2;
    public static final l4 z3;

    /* JADX INFO: renamed from: z4, reason: collision with root package name */
    public static final l4 f14631z4;

    /* JADX INFO: renamed from: z5, reason: collision with root package name */
    public static final l4 f14632z5;

    /* JADX INFO: renamed from: z6, reason: collision with root package name */
    public static final l4 f14633z6;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f14634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f14635b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List f14453c = Arrays.asList(Boolean.class, Float.class, Double.class, Integer.class, Long.class, String.class);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f14460d = new HashMap(512);

    static {
        Boolean bool = Boolean.FALSE;
        f14468e = a("is_disabled", bool);
        f14475f = a("device_id", "");
        Boolean bool2 = Boolean.TRUE;
        f14482g = a("rss", bool2);
        f14490h = a("rssoitf", bool);
        f14498i = a("cpoitf", bool);
        j = a("device_token", "");
        k = a("is_verbose_logging", bool);
        f14520l = a(SRStrategy.KEY_SR_STRATEGY_CONFIG, "");
        f14527m = a("sc2", "");
        f14534n = a("sc3", "");
        f14542o = a("server_installed_at", "");
        f14550p = a("clear_completion_callback_on_failure", bool);
        f14558q = a("sicd_ms", 0L);
        f14566r = a("logcat_max_line_size", 1000);
        f14574s = a("exception_handler_enabled", bool2);
        f14580t = a("md", "");
        f14588u = a("ps_atu", "");
        f14596v = a("lsu", bool);
        f14604w = a("tla_ms", -1L);
        f14612x = a("uactlac", bool);
        f14619y = a("vsk", bool);
        f14627z = a("error_reporter_v1_sample_percent", 100);
        f14261A = a("health_events_reporter_v1_endpoint", "https://sts.applovin.com/v1/stats/sdk");
        f14268B = a("health_events_reporter_v1_event_level_sampling_percentages", "");
        Float fValueOf = Float.valueOf(-1.0f);
        f14276C = a("health_events_reporter_v1_ad_sampling_percent", fValueOf);
        f14284D = a("health_events_reporter_v1_error_sampling_percent", fValueOf);
        f14292E = a("health_events_reporter_v1_user_session_sampling_percent", fValueOf);
        f14300F = a("health_events_reporter_v1_sampling_percent", Float.valueOf(1.0f));
        f14308G = a("health_events_reporter_v1_batch_grouped_events", bool);
        H = a("health_events_reporter_should_skip_al_events_in_max", bool);
        f14321I = a("health_events_reporter_valid_network_status_codes", "");
        f14329J = a("health_events_reporter_include_cached_asset_info", bool);
        f14336K = a("health_events_reporter_include_html_source", bool);
        f14341L = a("stps", 2);
        f14348M = a("auxiliary_operations_threads", 1);
        f14355N = a("apsobt", bool2);
        f14359O = a("tmtp", 1);
        f14366P = a("network_thread_count", 2);
        f14373Q = a("ntp", 5);
        f14380R = a("ueq", bool);
        f14386S = a("coretc", 1);
        f14392T = a("cachetc", 1);
        f14399U = a("mtc", 1);
        f14406V = a("ttc", 1);
        f14413W = a("otc", 1);
        f14420X = a("uaeq", bool);
        f14427Y = a("ubsm", bool);
        f14434Z = a("ah_cvc", bool2);
        f14440a0 = a("ah_cdde", bool2);
        f14446b0 = a("ah_crut", bool2);
        f14454c0 = a("ah_sae", bool2);
        f14461d0 = a("ah_mvcwges", -1);
        f14469e0 = a("init_omsdk", bool2);
        f14476f0 = a("omsdk_partner_name", "applovin");
        TimeUnit timeUnit = TimeUnit.SECONDS;
        f14483g0 = N.d("ttc_max_click_duration_ms", 1L, timeUnit);
        f14491h0 = a("ttc_max_click_distance_dp", 10);
        AppLovinTouchToClickListener.ClickRecognitionState clickRecognitionState = AppLovinTouchToClickListener.ClickRecognitionState.ACTION_DOWN;
        f14499i0 = a("ttc_acrsv2a", Integer.valueOf(clickRecognitionState.ordinal()));
        f14506j0 = a("ttc_acrsnv", Integer.valueOf(clickRecognitionState.ordinal()));
        f14513k0 = a("ttc_acrsn", Integer.valueOf(clickRecognitionState.ordinal()));
        l0 = a("ttc_edge_buffer_dp", 0);
        f14528m0 = a("whitelisted_postback_endpoints", "https://prod-a.applovin.com,https://rt.applovin.com/4.0/pix, https://rt.applvn.com/4.0/pix,https://ms.applovin.com/,https://ms.applvn.com/");
        f14535n0 = a("fetch_settings_endpoint", "https://ms.applovin.com/");
        f14543o0 = a("fetch_settings_backup_endpoint", "https://ms.applvn.com/");
        f14551p0 = a("adserver_endpoint", "https://a.applovin.com/");
        f14559q0 = a("adserver_backup_endpoint", "https://a.applvn.com/");
        f14567r0 = a("api_endpoint", "https://d.applovin.com/");
        f14575s0 = a("api_backup_endpoint", "https://d.applvn.com/");
        f14581t0 = a("event_tracking_endpoint_v2", "https://rt.applovin.com/");
        f14589u0 = a("event_tracking_backup_endpoint_v2", "https://rt.applvn.com/");
        f14597v0 = a("eete", "https://b.applovin.com/");
        f14605w0 = a("eetbe", "");
        f14613x0 = a("webview_network_error_endpoints_to_report", "applovin.com,applvn.com");
        f14620y0 = a("token_type_prefixes_r", "4!");
        f14628z0 = a("token_type_prefixes_arj", "json_v3!");
        f14262A0 = a("top_level_events", "landing,paused,resumed,cf_start,tos_ok,gdpr_ok,ref,rdf,checkout,iap");
        f14269B0 = a("axon_events", String.join(",", "page_view", "view_item", "add_to_cart", "begin_checkout", "purchase", "add_payment_info", "generate_lead", AppLovinEventTypes.USER_LOGGED_IN, "sign_up", AppLovinEventTypes.USER_EXECUTED_SEARCH, "subscribe", "remove_from_cart"));
        TimeUnit timeUnit2 = TimeUnit.DAYS;
        f14277C0 = a("cache_file_ttl_seconds", Long.valueOf(timeUnit2.toSeconds(1L)));
        f14285D0 = a("cache_max_size_mb", -1);
        f14293E0 = a("precache_delimiters", ")]', ");
        f14301F0 = a("ad_resource_caching_enabled", bool2);
        f14309G0 = a("resource_cache_prefix", "https://vid.applovin.com/,https://stage-vid.applovin.com/,https://pdn.applovin.com/,https://stage-pdn.applovin.com/,https://img.applovin.com/,https://stage-img.applovin.com/,https://d.applovin.com/,https://assets.applovin.com/,https://stage-assets.applovin.com/,https://cdnjs.cloudflare.com/,http://vid.applovin.com/,http://stage-vid.applovin.com/,http://pdn.applovin.com/,http://stage-pdn.applovin.com/,http://img.applovin.com/,http://stage-img.applovin.com/,http://d.applovin.com/,http://assets.applovin.com/,http://stage-assets.applovin.com/,http://cdnjs.cloudflare.com/,http://u.appl.vn/,https://u.appl.vn/,https://res.applovin.com/,https://res1.applovin.com/,https://res2.applovin.com/,https://res3.applovin.com/,http://res.applovin.com/,http://res1.applovin.com/,http://res2.applovin.com/,http://res3.applovin.com/");
        f14315H0 = a("preserved_cached_assets", "sound_off.png,sound_on.png,closeOptOut.png,1381250003_28x28.png,zepto-1.1.3.min.js,jquery-2.1.1.min.js,jquery-1.9.1.min.js,jquery.knob.js");
        f14322I0 = a("resource_max_filename_length", 255);
        f14330J0 = a("dfirf", bool);
        f14337K0 = a("dfipf", bool);
        f14342L0 = a("dcrome", bool);
        f14349M0 = a("dcrobs", bool);
        f14356N0 = a("pcro", bool);
        f14360O0 = a("serfaad", bool);
        f14367P0 = a("mdafra", 1);
        f14374Q0 = a("ssch", bool2);
        f14381R0 = a("suaf", bool);
        f14387S0 = a("lfblrs", bool);
        f14393T0 = a("ape", bool);
        f14400U0 = a("pafqi", bool);
        TimeUnit timeUnit3 = TimeUnit.MINUTES;
        f14407V0 = N.d("pae_ms", 5L, timeUnit3);
        f14414W0 = N.d("pamttl_ms", 5L, timeUnit);
        f14421X0 = a("saewib", bool);
        f14428Y0 = a("fsae_ms", -1L);
        f14435Z0 = a("raae", bool);
        f14441a1 = a("vr_retry_count_v1", 1);
        f14447b1 = a("cr_retry_count_v1", 1);
        f14455c1 = a("text_incent_warning_title", "Attention!");
        f14462d1 = a("text_incent_warning_body", "You won’t get your reward if the video hasn’t finished.");
        f14470e1 = a("text_incent_warning_close_option", "Close");
        f14477f1 = a("text_incent_warning_continue_option", "Keep Watching");
        f14484g1 = a("close_button_touch_area", 0);
        f14492h1 = a("close_button_outside_touch_area", 0);
        f14500i1 = a("creative_debugger_enabled", bool2);
        f14507j1 = a("smdfhcdb", bool2);
        f14514k1 = a("use_background_view_for_ad_clicks", bool2);
        f14521l1 = N.d("viewability_adview_imp_delay_ms", 1L, timeUnit);
        f14529m1 = a("viewability_adview_banner_min_width", 320);
        f14536n1 = a("viewability_adview_banner_min_height", Integer.valueOf(AppLovinAdSize.BANNER.getHeight()));
        MaxAdFormat maxAdFormat = MaxAdFormat.MREC;
        f14544o1 = a("viewability_adview_mrec_min_width", Integer.valueOf(maxAdFormat.getSize().getWidth()));
        f14552p1 = a("viewability_adview_mrec_min_height", Integer.valueOf(maxAdFormat.getSize().getHeight()));
        f14560q1 = a("viewability_adview_leader_min_width", 728);
        f14568r1 = a("viewability_adview_leader_min_height", Integer.valueOf(AppLovinAdSize.LEADER.getHeight()));
        f14576s1 = a("viewability_adview_native_min_width", 0);
        f14582t1 = a("viewability_adview_native_min_height", 0);
        f14590u1 = a("viewability_adview_min_alpha", Float.valueOf(10.0f));
        f14598v1 = N.d("viewability_timer_min_visible_ms", 1L, timeUnit);
        f14606w1 = a("viewability_timer_interval_ms", 100L);
        f14614x1 = a("expandable_close_button_size", 27);
        f14621y1 = a("expandable_h_close_button_margin", 10);
        f14629z1 = a("expandable_t_close_button_margin", 10);
        f14263A1 = a("expandable_lhs_close_button", bool);
        f14270B1 = a("expandable_close_button_touch_area", 0);
        f14278C1 = a("forward_lifecycle_events_to_adview_webview", bool);
        f14286D1 = a("forward_in_app_browser_events_to_adview_webview", bool);
        f14294E1 = a("forward_external_redirect_events_to_adview_webview", bool);
        f14302F1 = a("forward_preload_events_to_adview_webview", bool);
        f14310G1 = a("iaad", bool);
        f14316H1 = N.d("fullscreen_ad_pending_display_state_timeout_ms", 10L, timeUnit);
        f14323I1 = N.d("fullscreen_ad_showing_state_timeout_ms", 2L, timeUnit3);
        f14331J1 = a("lhs_close_button_video", bool);
        K1 = a("close_button_right_margin_video", 4);
        f14343L1 = a("close_button_size_video", 30);
        f14350M1 = a("close_button_top_margin_video", 8);
        N1 = a("video_countdown_clock_margin", 10);
        f14361O1 = a("video_countdown_clock_gravity", 83);
        f14368P1 = a("countdown_clock_size", 32);
        f14375Q1 = a("countdown_clock_stroke_size", 4);
        f14382R1 = a("countdown_clock_text_size", 28);
        f14388S1 = a("draw_countdown_clock", bool2);
        f14394T1 = a("inter_display_delay", 200L);
        f14401U1 = a("maximum_close_button_delay_seconds", 999L);
        f14408V1 = a("respect_close_button", bool2);
        f14415W1 = a("lhs_skip_button", bool2);
        f14422X1 = a("track_app_killed", bool);
        f14429Y1 = a("track_ad_duration", bool);
        f14436Z1 = N.d("track_ad_duration_interval_ms", 1L, timeUnit);
        f14442a2 = a("simplified_app_killed_detection", bool);
        f14448b2 = N.d("app_closed_time_threshold_for_app_killed_event_ms", 60L, timeUnit);
        f14456c2 = a("mute_controls_enabled", bool);
        f14463d2 = a("allow_user_muting", bool2);
        e2 = a("mute_videos", bool);
        f14478f2 = a("show_mute_by_default", bool);
        f14485g2 = a("mute_with_user_settings", bool2);
        f14493h2 = a("mute_button_size", 32);
        f14501i2 = a("mute_button_margin", 10);
        f14508j2 = a("mute_button_gravity", 85);
        f14515k2 = a("progress_bar_step", 25L);
        f14522l2 = a("progress_bar_scale", 10000);
        f14530m2 = a("progress_bar_vertical_padding", -8);
        f14537n2 = a("vs_buffer_indicator_size", 50);
        f14545o2 = a("video_zero_length_as_computed", bool);
        f14553p2 = a("set_poststitial_muted_initial_delay_ms", 500L);
        f14561q2 = a("fasuic", bool2);
        f14569r2 = a("fsahrpg", bool2);
        f14577s2 = a("eaafrwsoa", bool2);
        f14583t2 = a("postitial_progress_bar_step_ms", 25L);
        f14591u2 = a("postitial_progress_bar_on_bottom", bool2);
        f14599v2 = a("postitial_progress_bar_vertical_padding", -8);
        f14607w2 = a("postitial_progress_bar_scale", 10000);
        f14615x2 = a("fahosu", bool);
        f14622y2 = a("system_insets_mask", Integer.valueOf(a7.f()));
        f14630z2 = a("nsuttcl", bool);
        f14264A2 = a("submit_postback_timeout", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f14271B2 = a("submit_postback_retries", 4);
        f14279C2 = a("max_postback_attempts", 3);
        f14287D2 = a("max_persisted_postbacks", 100);
        f14295E2 = a("submit_web_tracker_timeout", Integer.valueOf((int) timeUnit.toMillis(7L)));
        f14303F2 = a("sossp", bool);
        f14311G2 = a("spp", bool2);
        f14317H2 = a("fire_native_ad_postbacks_from_webview", bool);
        f14324I2 = a("use_requests_for_native_ad_click_postbacks", bool);
        f14332J2 = a("preload_postback_webview", bool);
        f14338K2 = a("get_retry_delay_v1", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f14344L2 = a("http_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f14351M2 = a("http_socket_timeout", Integer.valueOf((int) timeUnit.toMillis(20L)));
        N2 = a("fetch_ad_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f14362O2 = a("fetch_ad_retry_count_v1", 1);
        f14369P2 = a("faer", bool);
        f14376Q2 = a("faroae", bool);
        R2 = a("submit_data_retry_count_v1", 1);
        f14389S2 = a("response_buffer_size", 16000);
        f14395T2 = a("fetch_basic_settings_connection_timeout_ms", Integer.valueOf((int) timeUnit.toMillis(10L)));
        f14402U2 = a("fetch_basic_settings_retry_count", 3);
        f14409V2 = a("fetch_basic_settings_on_reconnect", bool);
        f14416W2 = a("skip_fetch_basic_settings_if_not_connected", bool);
        f14423X2 = a("fetch_basic_settings_retry_delay_ms", Integer.valueOf((int) timeUnit.toMillis(2L)));
        f14430Y2 = a("idflrwbe", bool);
        Z2 = a("falawpr", bool);
        a3 = a("sort_query_parameters", bool);
        f14449b3 = N.d("communicator_request_timeout_ms", 10L, timeUnit);
        f14457c3 = a("communicator_request_retry_count", 3);
        f14464d3 = N.d("communicator_request_retry_delay_ms", 2L, timeUnit);
        f14471e3 = a("rfbsd_ms", -1L);
        f14479f3 = a("ehkpd_ms", 500L);
        f14486g3 = a("rironc", bool);
        f14494h3 = a("rroncbd", bool);
        f14502i3 = N.d("wverc_ms", 5L, timeUnit);
        f14509j3 = a("sducifm", bool);
        f14516k3 = a("session_tracking_cooldown_on_event_fire", bool2);
        f14523l3 = a("session_tracking_resumed_cooldown_minutes", 90L);
        m3 = a("session_tracking_paused_cooldown_minutes", 90L);
        f14538n3 = a("qq", bool);
        f14546o3 = a("qq1", bool2);
        f14554p3 = a("qq2", bool2);
        f14562q3 = a("qq3", bool2);
        f14570r3 = a("qq4", bool2);
        s3 = a("qq5", bool2);
        f14584t3 = a("qq6", bool2);
        f14592u3 = a("qq7", bool2);
        f14600v3 = a("qq8", bool2);
        f14608w3 = a("qq9", bool);
        x3 = a("qq10", bool2);
        f14623y3 = a("qq11", bool2);
        z3 = a("qq12", bool2);
        A3 = a("pui", bool2);
        f14272B3 = a("plugin_version", "");
        f14280C3 = a("validate_admob_adapter_sdk_version", bool2);
        f14288D3 = a("ccbtbsic", bool);
        f14296E3 = a("hgn", bool2);
        f14304F3 = a("cso", bool2);
        f14312G3 = a("cfs", bool2);
        f14318H3 = a("cmi", bool2);
        f14325I3 = a("crat", bool2);
        f14333J3 = a("cvs", bool2);
        K3 = a("caf", bool2);
        f14345L3 = a("cf", bool2);
        f14352M3 = a("cmtl", bool2);
        f14357N3 = a("cnr", bool2);
        f14363O3 = a("ccr", bool);
        f14370P3 = a("adr", bool2);
        f14377Q3 = a("volume_normalization_factor", Float.valueOf(100.0f));
        f14383R3 = a("system_user_agent_collection_enabled", bool);
        f14390S3 = a("user_agent_collection_enabled", bool);
        f14396T3 = a("use_cached_user_agent_as_default", bool2);
        f14403U3 = a("collect_device_angle", bool2);
        f14410V3 = a("collect_device_movement", bool2);
        f14417W3 = a("movement_degradation", Float.valueOf(0.75f));
        f14424X3 = a("device_sensor_period_ms", 250);
        f14431Y3 = a("mps", "");
        f14437Z3 = a("mpsl", 3);
        f14443a4 = a("mpis", "com.applovin,dalvik,java,android,com.android");
        f14450b4 = a("cmps", bool);
        f14458c4 = a("rmps", bool);
        f14465d4 = a("collect_webview_package_info", bool);
        f14472e4 = a("webview_package_names", "com.google.android.webview,com.android.webview");
        f14480f4 = a("collect_opengl_version", bool);
        f14487g4 = a("ncre", bool);
        f14495h4 = a("ncrs", "4,5,6,7,8,11,16");
        f14503i4 = a("ncrcs", bool);
        f14510j4 = a("ncrcai", bool2);
        f14517k4 = a("tmas", "");
        f14524l4 = a("cin_v2", bool);
        f14531m4 = a("suia", bool2);
        f14539n4 = a("umsm", bool);
        f14547o4 = a("vast_image_html", "<html><head><style>html,body{height:100%;width:100%}body{background-image:url({SOURCE});background-repeat:no-repeat;background-size:contain;background-position:center;}a{position:absolute;top:0;bottom:0;left:0;right:0}</style></head><body><a href=\"applovin://com.applovin.sdk/adservice/track_click_now\"></a></body></html>");
        f14555p4 = a("vast_link_html", "<html><head><style>html,body,iframe{height:100%;width:100%;}body{margin:0}iframe{border:0;overflow:hidden;position:absolute}</style></head><body><iframe src={SOURCE} frameborder=0></iframe></body></html>");
        f14563q4 = a("vast_max_response_length", 640000);
        f14571r4 = a("vast_max_wrapper_depth", 5);
        f14578s4 = a("vast_unsupported_video_extensions", "ogv,flv");
        f14585t4 = a("vast_unsupported_video_types", "video/ogg,video/x-flv");
        f14593u4 = a("vast_validate_with_extension_if_no_video_type", bool2);
        f14601v4 = a("vast_wrapper_resolution_retry_count_v1", 1);
        f14609w4 = a("vast_wrapper_resolution_connection_timeout", Integer.valueOf((int) timeUnit.toMillis(30L)));
        f14616x4 = a("vast_industry_icon_max_size", 20);
        f14624y4 = a("vast_industry_icon_margin", 12);
        f14631z4 = a("vast_industry_icon_gravity", 85);
        f14265A4 = a("vast_native_mute_button_size", 24);
        f14273B4 = a("vast_native_play_pause_button_size", 24);
        f14281C4 = a("vast_native_video_widget_padding", 6);
        f14289D4 = a("vast_native_video_widget_alpha", Float.valueOf(0.5f));
        f14297E4 = a("vast_native_video_widgets_enabled", bool2);
        f14305F4 = a("vast_replay_video_upon_completion", bool2);
        G4 = a("vast_replay_icon_size", 64);
        f14319H4 = a("vcjfhr", bool);
        f14326I4 = a("vcjfhrr", "(?:<|%3C)script[^>]*src=\"(https[^\"]*\\.js[^\"]*)\".*?(?:>|%3E)");
        f14334J4 = a("vpenfxr", "(<Error><!\\[CDATA\\[[^>]*><\\/Error>)");
        f14339K4 = a("vast_fire_trackers_from_webview", bool);
        f14346L4 = a("ree", bool2);
        i4.a aVar = i4.a.DEFAULT;
        f14353M4 = a("ree_t", Integer.valueOf(aVar.b()));
        f14358N4 = a("btee", bool2);
        f14364O4 = a("btet", Integer.valueOf(aVar.b()));
        f14371P4 = a("reetoa", bool);
        f14378Q4 = a("reet_msfs", Integer.valueOf(aVar.b()));
        i4.a aVar2 = i4.a.V2;
        f14384R4 = a("reet_msma", Integer.valueOf(aVar2.b()));
        f14391S4 = a("reet_msmd", Integer.valueOf(aVar.b()));
        f14397T4 = a("reet_asfp", Integer.valueOf(aVar.b()));
        f14404U4 = a("reet_asfg", Integer.valueOf(aVar.b()));
        f14411V4 = a("reet_aset", Integer.valueOf(aVar.b()));
        f14418W4 = a("reet_asaet", Integer.valueOf(aVar2.b()));
        f14425X4 = a("reet_esdi", Integer.valueOf(aVar.b()));
        f14432Y4 = a("reet_esrp", Integer.valueOf(aVar.b()));
        f14438Z4 = a("apdra", bool);
        f14444a5 = a("apdrfs", bool);
        f14451b5 = a("apdrma", bool);
        c5 = a("apdrmd", bool);
        f14466d5 = a("apdrfa", bool);
        f14473e5 = a("apdrev", bool);
        f5 = a("apdrdi", bool);
        f14488g5 = a("apdrrp", bool);
        f14496h5 = a("server_timestamp_ms", 0L);
        f14504i5 = a("device_timestamp_ms", 0L);
        f14511j5 = a("gzip_min_length", 0);
        f14518k5 = a("gzip_encoding_default", bool);
        f14525l5 = a("fetch_settings_gzip", bool);
        f14532m5 = a("device_init_gzip", bool);
        f14540n5 = a("fetch_ad_gzip", bool);
        f14548o5 = a("event_tracking_gzip", bool);
        f14556p5 = a("reward_postback_gzip", bool);
        f14564q5 = a("handle_render_process_gone", bool2);
        f14572r5 = a("rworpg", bool2);
        s5 = a("fdadaomr", bool2);
        f14586t5 = a("vfswccar", bool);
        f14594u5 = a("sparafad", bool);
        f14602v5 = a("fahctdmr", bool);
        f14610w5 = a("teorpc", bool);
        f14617x5 = a("set_webview_render_process_client", bool);
        f14625y5 = a("disable_webview_hardware_acceleration", bool);
        f14632z5 = a("anr_detection_enabled", bool);
        f14266A5 = a("anr_trigger_millis", 4000L);
        f14274B5 = a("anr_touch_millis", 3000L);
        f14282C5 = a("anr_check_millis", 3000L);
        f14290D5 = a("spadib", bool);
        f14298E5 = a("uobid", bool2);
        f14306F5 = a("bvde", bool);
        f14313G5 = a("bvdidm", 1000L);
        f14320H5 = a("bvdim", 4000L);
        f14327I5 = a("bvdrs", 10);
        f14335J5 = a("bvdct", 230);
        f14340K5 = a("bvdict", 3);
        f14347L5 = a("bvad", bool);
        f14354M5 = a("bvebb", bool2);
        N5 = a("bvscb", bool2);
        f14365O5 = a("bvlmtb", -1L);
        f14372P5 = a("bvsafw", bool2);
        f14379Q5 = a("aocve", bool);
        f14385R5 = a("dwvvb", bool);
        S5 = a("stcpc", bool);
        f14398T5 = a("stcic", bool2);
        f14405U5 = a("qjscwwvl", bool);
        f14412V5 = a("web_contents_debugging_enabled", bool);
        f14419W5 = a("fcioiauiidb", bool2);
        f14426X5 = a("teouauiidb", bool2);
        f14433Y5 = a("usc", bool);
        f14439Z5 = a("should_apply_web_view_settings_to_web_view_button", bool);
        f14445a6 = a("should_use_cached_screen_size_for_foldable_devices", bool2);
        f14452b6 = a("should_persist_shared_prefs_with_background_commit", bool);
        f14459c6 = a("wvmldt", -1);
        f14467d6 = a("fmldt", -1);
        f14474e6 = a("csl", -1);
        f14481f6 = a("should_use_applovin_adaptive_sizing_formula", bool);
        f14489g6 = a("cdbpn", bool);
        f14497h6 = a("cavdi", bool);
        f14505i6 = a("pvdiaqp", bool);
        f14512j6 = a("sudbia", bool);
        f14519k6 = a("pbpn", "");
        f14526l6 = a("nvelifapd", bool);
        f14533m6 = a("sufecfhrd", bool);
        f14541n6 = a("ignored_auto_redirect_schemes", String.join(",", "about", "data", "file"));
        f14549o6 = a("config_consent_dialog_state", "unknown");
        f14557p6 = a("country_code", "");
        f14565q6 = a("approved_installers_for_package_name_override", "com.google.android.packageinstaller");
        f14573r6 = a("consent_flow_doc_url", "https://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow");
        f14579s6 = a("consent_flow_unity_doc_url", "https://developers.applovin.com/en/unity/overview/terms-and-privacy-policy-flow");
        f14587t6 = a("cfadtml", 20);
        f14595u6 = a("cfgcsmrc", -1);
        f14603v6 = a("cfgcsrec", String.valueOf(3));
        f14611w6 = a("enable_custom_tabs_service", bool2);
        f14618x6 = a("custom_tabs_chrome_package_names", "com.android.chrome");
        f14626y6 = a("custom_tabs_prefer_default_browser", bool2);
        f14633z6 = a("custom_tabs_animation_enabled", bool2);
        f14267A6 = a("ps_etr", bool);
        f14275B6 = N.d("ps_tri_ms", 7L, timeUnit2);
        f14283C6 = a("ps_ftri_ms", -1L);
        f14291D6 = a("ps_sroftr", bool);
        f14299E6 = a("ps_sroftrof", bool);
        f14307F6 = a("gawvbu", "https://applovin.com");
        f14314G6 = a("c_sticky_topics", "safedk_init,user_info");
        H6 = a("communicator_enabled", bool2);
        f14328I6 = a("adse", bool2);
    }

    public l4(String str, Object obj) {
        if (str == null) {
            throw new IllegalArgumentException("No name specified");
        }
        if (obj == null) {
            throw new IllegalArgumentException("No default value specified");
        }
        this.f14634a = str;
        this.f14635b = obj;
    }

    public static Collection c() {
        return Collections.synchronizedCollection(f14460d.values());
    }

    public Object a() {
        return this.f14635b;
    }

    public String b() {
        return this.f14634a;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (!(obj instanceof l4)) {
            return 0;
        }
        return this.f14634a.compareTo(((l4) obj).b());
    }

    public Object a(Object obj) {
        return this.f14635b.getClass().cast(obj);
    }

    public static l4 a(String str, Object obj) {
        if (obj != null) {
            if (f14453c.contains(obj.getClass())) {
                l4 l4Var = new l4(str, obj);
                Map map = f14460d;
                if (!map.containsKey(str)) {
                    map.put(str, l4Var);
                    return l4Var;
                }
                throw new IllegalArgumentException(Z1.a.l("Setting has already been used: ", str));
            }
            throw new IllegalArgumentException("Unsupported value type: " + obj.getClass());
        }
        throw new IllegalArgumentException("No default value specified");
    }

    public static l4 a(String str) {
        return (l4) f14460d.get(str);
    }
}
