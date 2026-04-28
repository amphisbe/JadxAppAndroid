package f4;

import E4.C0404b;
import E4.C0405c;
import E4.C0424w;
import K9.AbstractC0528l;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.view.LifecycleOwnerKt;
import b4.W;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.data.ZiXunInfo;
import com.example.shortsky.model.UnlockModel;
import com.example.shortsky.model.VideoModel;
import com.example.shortsky.modules.drama.DramaPlayActivity;
import com.example.shortsky.modules.drama.custom.CustomOverlayChangeListener;
import com.example.shortsky.modules.rewards.RewardActivity;
import com.formal.shortsky.R;
import com.hjq.toast.Toaster;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import i4.C3679j;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import w1.AbstractC4549a;
import y2.AbstractC4667b;

/* JADX INFO: renamed from: f4.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3451b implements W9.l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31857a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DramaPlayActivity f31858b;

    public /* synthetic */ C3451b(DramaPlayActivity dramaPlayActivity, int i7) {
        this.f31857a = i7;
        this.f31858b = dramaPlayActivity;
    }

    @Override // W9.l
    public final Object invoke(Object obj) {
        ZiXunInfo ziXunInfo;
        List listF0;
        int i7 = 12;
        ShortPlayFragment shortPlayFragmentCreateDetailFragment = null;
        final int i9 = 3;
        final int i10 = 0;
        final int i11 = 1;
        J9.A a3 = J9.A.f4453a;
        final DramaPlayActivity this$0 = this.f31858b;
        switch (this.f31857a) {
            case 0:
                int iIntValue = ((Integer) obj).intValue();
                Z5.e eVar = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ShortPlayFragment shortPlayFragment = this$0.j;
                if (shortPlayFragment != null) {
                    shortPlayFragment.startPlayIndex(iIntValue);
                }
                return a3;
            case 1:
                Z5.e eVar2 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f19278q = true;
                return a3;
            case 2:
                Z5.e eVar3 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f19278q = false;
                return a3;
            case 3:
                View it = (View) obj;
                Z5.e eVar4 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it, "it");
                this$0.onBackPressed();
                return a3;
            case 4:
                View it2 = (View) obj;
                Z5.e eVar5 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(it2, "it");
                Intrinsics.checkNotNullParameter(this$0, "context");
                J9.j[] jVarArr = (J9.j[]) Arrays.copyOf(new J9.j[]{new J9.j("ARG_PARAM_SCROLL_BOTTOM", Boolean.TRUE)}, 1);
                Intent intent = new Intent(this$0, (Class<?>) RewardActivity.class);
                if (jVarArr.length != 0) {
                    com.bumptech.glide.d.A0(intent, (J9.j[]) Arrays.copyOf(jVarArr, jVarArr.length));
                }
                if (this$0 == null) {
                    com.bumptech.glide.d.f0(intent);
                }
                this$0.startActivity(intent);
                return a3;
            case 5:
                VideoModel videoModel = (VideoModel) obj;
                Z5.e eVar6 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (videoModel != null) {
                    ((W) this$0.j()).f11025A.setText(videoModel.getTitle());
                    ((W) this$0.j()).f11031u.setText(AbstractC4549a.f("(", this$0.v(), "/", videoModel.getTotal(), ")"));
                    ba.z[] zVarArr = DramaPlayActivity.f19264x;
                    if (((Boolean) this$0.f19270g.b(this$0, zVarArr[2])).booleanValue()) {
                        this$0.y(this$0.v());
                    }
                    PSSDK.DetailPageConfig.Builder builder = new PSSDK.DetailPageConfig.Builder();
                    builder.displayBottomExtraView(false).startPlayIndex(this$0.v()).enableAutoPlayNext(true).setVideoDisplayMode(2).displayProgressBar(false).hideLeftTopCloseAndTitle(true, null).displayTextFont(1, null).displayTextVisibility(2, false).displayTextVisibility(3, false);
                    C3457h c3457h = new C3457h(this$0, videoModel);
                    if (videoModel.getUseAli()) {
                        g4.m mVar = g4.p.f32295N;
                        int iV = this$0.v();
                        int iP = AbstractC4667b.p(170);
                        mVar.getClass();
                        shortPlayFragmentCreateDetailFragment = g4.m.a(videoModel, iV, false, false, iP, c3457h);
                    } else {
                        ShortPlay shortPlay = videoModel.getShortPlay();
                        if (shortPlay != null) {
                            shortPlayFragmentCreateDetailFragment = PSSDK.createDetailFragment(shortPlay, builder.build(), c3457h);
                        }
                    }
                    this$0.j = shortPlayFragmentCreateDetailFragment;
                    if (shortPlayFragmentCreateDetailFragment != null) {
                        AbstractC0766i0 supportFragmentManager = this$0.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        C0749a c0749a = new C0749a(supportFragmentManager);
                        ShortPlayFragment shortPlayFragment2 = this$0.j;
                        Intrinsics.checkNotNull(shortPlayFragment2);
                        c0749a.d(shortPlayFragment2, R.id.fragmentContainer);
                        ShortPlayFragment shortPlayFragment3 = this$0.j;
                        Intrinsics.checkNotNull(shortPlayFragment3);
                        c0749a.l(shortPlayFragment3);
                        c0749a.g();
                    } else if (((Boolean) this$0.f19272i.b(this$0, zVarArr[4])).booleanValue()) {
                        C0404b.k(this$0);
                    } else {
                        StateLayout.i(((W) this$0.j()).f11036z);
                    }
                }
                return a3;
            case 6:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                Z5.e eVar7 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (zBooleanValue) {
                    CustomOverlayChangeListener updateCustomOverlay = (CustomOverlayChangeListener) this$0.f19274m.get(this$0.f19273l);
                    if (updateCustomOverlay != null) {
                        Intrinsics.checkNotNullParameter(updateCustomOverlay, "$this$updateCustomOverlay");
                        updateCustomOverlay.hideLockView();
                    }
                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C3464o(this$0, null), 3);
                }
                return a3;
            case 7:
                ((Boolean) obj).getClass();
                Z5.e eVar8 = DramaPlayActivity.f19263w;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$0), null, null, new C3465p(this$0, null), 3);
                return a3;
            case 8:
                final FrameLayout view = (FrameLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(view, "view");
                int i12 = C3679j.f33227D;
                List list = this$0.l().j;
                ArrayList speedList = new ArrayList(K9.q.k0(list, 10));
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    speedList.add(((Number) it3.next()).floatValue() + "X");
                }
                int i13 = this$0.l().k;
                C3451b onSelectedSpeed = new C3451b(this$0, i7);
                Intrinsics.checkNotNullParameter(speedList, "speedList");
                Intrinsics.checkNotNullParameter(onSelectedSpeed, "onSelectedSpeed");
                C3679j c3679j = new C3679j(com.example.shortsky.common.language.e.a("content_speed"), i13, speedList, new A4.a(onSelectedSpeed, 16), -1);
                final int i14 = 2;
                S3.c.t(c3679j, new W9.l() { // from class: f4.f
                    @Override // W9.l
                    public final Object invoke(Object obj2) {
                        switch (i14) {
                            case 0:
                                DramaPlayActivity this$02 = this$0;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                FrameLayout view2 = view;
                                Intrinsics.checkNotNullParameter(view2, "$view");
                                this$02.f19278q = true;
                                view2.setVisibility(8);
                                break;
                            case 1:
                                DramaPlayActivity this$03 = this$0;
                                Intrinsics.checkNotNullParameter(this$03, "this$0");
                                FrameLayout view3 = view;
                                Intrinsics.checkNotNullParameter(view3, "$view");
                                this$03.f19278q = false;
                                view3.setVisibility(0);
                                break;
                            case 2:
                                DramaPlayActivity this$04 = this$0;
                                Intrinsics.checkNotNullParameter(this$04, "this$0");
                                FrameLayout view4 = view;
                                Intrinsics.checkNotNullParameter(view4, "$view");
                                this$04.f19278q = true;
                                view4.setVisibility(8);
                                break;
                            default:
                                DramaPlayActivity this$05 = this$0;
                                Intrinsics.checkNotNullParameter(this$05, "this$0");
                                FrameLayout view5 = view;
                                Intrinsics.checkNotNullParameter(view5, "$view");
                                this$05.f19278q = false;
                                view5.setVisibility(0);
                                break;
                        }
                        return J9.A.f4453a;
                    }
                }, new W9.l() { // from class: f4.f
                    @Override // W9.l
                    public final Object invoke(Object obj2) {
                        switch (i9) {
                            case 0:
                                DramaPlayActivity this$02 = this$0;
                                Intrinsics.checkNotNullParameter(this$02, "this$0");
                                FrameLayout view2 = view;
                                Intrinsics.checkNotNullParameter(view2, "$view");
                                this$02.f19278q = true;
                                view2.setVisibility(8);
                                break;
                            case 1:
                                DramaPlayActivity this$03 = this$0;
                                Intrinsics.checkNotNullParameter(this$03, "this$0");
                                FrameLayout view3 = view;
                                Intrinsics.checkNotNullParameter(view3, "$view");
                                this$03.f19278q = false;
                                view3.setVisibility(0);
                                break;
                            case 2:
                                DramaPlayActivity this$04 = this$0;
                                Intrinsics.checkNotNullParameter(this$04, "this$0");
                                FrameLayout view4 = view;
                                Intrinsics.checkNotNullParameter(view4, "$view");
                                this$04.f19278q = true;
                                view4.setVisibility(8);
                                break;
                            default:
                                DramaPlayActivity this$05 = this$0;
                                Intrinsics.checkNotNullParameter(this$05, "this$0");
                                FrameLayout view5 = view;
                                Intrinsics.checkNotNullParameter(view5, "$view");
                                this$05.f19278q = false;
                                view5.setVisibility(0);
                                break;
                        }
                        return J9.A.f4453a;
                    }
                }, 53);
                c3679j.q();
                return a3;
            case 9:
                ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.l().f31829d;
            case 10:
                UnlockModel it4 = (UnlockModel) obj;
                final DramaPlayActivity activity = this.f31858b;
                Intrinsics.checkNotNullParameter(activity, "this$0");
                Intrinsics.checkNotNullParameter(it4, "it");
                Z5.e eVar9 = DramaPlayActivity.f19263w;
                activity.getClass();
                if (!it4.isAdUnlock()) {
                    Toaster.show((CharSequence) com.example.shortsky.common.language.e.a("drama_unlock_error"));
                } else if (it4.lookAdCompleted()) {
                    com.facebook.appevents.g.w(activity, new C3467s(activity, false, new C0405c(25), null));
                } else {
                    final int index = it4.getIndex();
                    if (!it4.isRewardsVideo()) {
                        VideoModel videoModel2 = activity.l().f31829d;
                        if (videoModel2 != null && (ziXunInfo = videoModel2.getZiXunInfo()) != null) {
                            String taskId = ziXunInfo.getTaskId();
                            String url = ziXunInfo.getUrl();
                            W9.a onStateRefresh = new W9.a() { // from class: f4.c
                                @Override // W9.a
                                public final Object invoke() {
                                    Z5.e eVar10 = DramaPlayActivity.f19263w;
                                    DramaPlayActivity this$02 = activity;
                                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                                    AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$02), null, null, new C3461l(this$02, index, null), 3);
                                    return J9.A.f4453a;
                                }
                            };
                            C3462m onComplete = new C3462m(activity, null);
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(taskId, "taskId");
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter("drama", "type");
                            Intrinsics.checkNotNullParameter(onStateRefresh, "onStateRefresh");
                            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
                            com.facebook.appevents.g.w(activity, new E4.M(taskId, onComplete, activity, url, "drama", onStateRefresh, null));
                        }
                    } else if (Intrinsics.areEqual("com.example.dramasdk", com.example.shortsky.b.a().getPackageName())) {
                        com.facebook.appevents.g.w(activity, new C3460k(activity, index, (N9.d) null));
                    } else {
                        A0.o oVar = new A0.o(index, 12, activity);
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter("unlock_video", "position");
                        boolean z3 = M3.c.f5634a;
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        Intrinsics.checkNotNullParameter("unlock_video", "position");
                        M3.c.b(0, oVar, activity, "unlock_video");
                    }
                }
                return a3;
            case 11:
                t8.f dialog = (t8.f) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(dialog, "dialog");
                C0424w c0424w = new C0424w(dialog, 2);
                Z5.e eVar10 = DramaPlayActivity.f19263w;
                this$0.getClass();
                com.facebook.appevents.g.w(this$0, new C3467s(this$0, true, c0424w, null));
                return a3;
            case 12:
                int iIntValue2 = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.l().k = iIntValue2;
                float fFloatValue = ((Number) this$0.l().j.get(iIntValue2)).floatValue();
                ShortPlayFragment shortPlayFragment4 = this$0.j;
                if (shortPlayFragment4 != null) {
                    shortPlayFragment4.setVideoSpeed(fFloatValue);
                }
                Toaster.show((CharSequence) com.example.shortsky.common.language.e.b("speed_successful", String.valueOf(fFloatValue)));
                CustomOverlayChangeListener updateCustomOverlay2 = (CustomOverlayChangeListener) this$0.f19274m.get(this$0.f19273l);
                if (updateCustomOverlay2 != null) {
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(updateCustomOverlay2, "$this$updateCustomOverlay");
                    updateCustomOverlay2.onSpeedChanged(this$0.l().e());
                }
                return a3;
            case 13:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f19278q = true;
                ShortPlayFragment shortPlayFragment5 = this$0.j;
                if (shortPlayFragment5 != null) {
                    shortPlayFragment5.pausePlay();
                }
                return a3;
            case 14:
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f19278q = false;
                this$0.z();
                return a3;
            case 15:
                boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                DramaPlayActivity.s(this$0, zBooleanValue2);
                return a3;
            case 16:
                final FrameLayout view2 = (FrameLayout) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(view2, "view");
                PSSDK.VideoPlayInfo currentInfo = this$0.k;
                if (currentInfo != null) {
                    int i15 = C3679j.f33227D;
                    int i16 = this$0.f19280s;
                    A4.h onSelectedResolution = new A4.h(6, this$0, currentInfo);
                    Intrinsics.checkNotNullParameter(currentInfo, "currentInfo");
                    Intrinsics.checkNotNullParameter(onSelectedResolution, "onSelectedResolution");
                    Resolution[] supportResolutions = currentInfo.supportResolutions;
                    Intrinsics.checkNotNullExpressionValue(supportResolutions, "supportResolutions");
                    Intrinsics.checkNotNullParameter(supportResolutions, "<this>");
                    if (3 >= supportResolutions.length) {
                        listF0 = AbstractC0528l.F0(supportResolutions);
                    } else {
                        ArrayList arrayList = new ArrayList(3);
                        int length = supportResolutions.length;
                        int i17 = 0;
                        int i18 = 0;
                        while (i17 < length) {
                            arrayList.add(supportResolutions[i17]);
                            int i19 = i18 + 1;
                            if (i19 == 3) {
                                listF0 = arrayList;
                            } else {
                                i17++;
                                i18 = i19;
                            }
                        }
                        listF0 = arrayList;
                    }
                    Iterator it5 = listF0.iterator();
                    int i20 = 0;
                    while (true) {
                        if (!it5.hasNext()) {
                            i20 = -1;
                        } else if (!Intrinsics.areEqual(((Resolution) it5.next()).toString(VideoRef.TYPE_VIDEO), Resolution.ExtremelyHigh.toString(VideoRef.TYPE_VIDEO))) {
                            i20++;
                        }
                    }
                    if (i20 != -1) {
                        i20++;
                    }
                    int i21 = i20;
                    List list2 = listF0;
                    ArrayList arrayList2 = new ArrayList(K9.q.k0(list2, 10));
                    Iterator it6 = list2.iterator();
                    while (it6.hasNext()) {
                        arrayList2.add(((Resolution) it6.next()).toString(VideoRef.TYPE_VIDEO));
                    }
                    ArrayList arrayListD1 = K9.t.d1(arrayList2);
                    arrayListD1.add(0, com.example.shortsky.common.language.e.a("play_auto"));
                    C3679j c3679j2 = new C3679j(com.example.shortsky.common.language.e.a("content_quality"), i16, arrayListD1, new E4.r(2, onSelectedResolution, listF0), i21);
                    S3.c.t(c3679j2, new W9.l() { // from class: f4.f
                        @Override // W9.l
                        public final Object invoke(Object obj2) {
                            switch (i10) {
                                case 0:
                                    DramaPlayActivity this$02 = this$0;
                                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                                    FrameLayout view22 = view2;
                                    Intrinsics.checkNotNullParameter(view22, "$view");
                                    this$02.f19278q = true;
                                    view22.setVisibility(8);
                                    break;
                                case 1:
                                    DramaPlayActivity this$03 = this$0;
                                    Intrinsics.checkNotNullParameter(this$03, "this$0");
                                    FrameLayout view3 = view2;
                                    Intrinsics.checkNotNullParameter(view3, "$view");
                                    this$03.f19278q = false;
                                    view3.setVisibility(0);
                                    break;
                                case 2:
                                    DramaPlayActivity this$04 = this$0;
                                    Intrinsics.checkNotNullParameter(this$04, "this$0");
                                    FrameLayout view4 = view2;
                                    Intrinsics.checkNotNullParameter(view4, "$view");
                                    this$04.f19278q = true;
                                    view4.setVisibility(8);
                                    break;
                                default:
                                    DramaPlayActivity this$05 = this$0;
                                    Intrinsics.checkNotNullParameter(this$05, "this$0");
                                    FrameLayout view5 = view2;
                                    Intrinsics.checkNotNullParameter(view5, "$view");
                                    this$05.f19278q = false;
                                    view5.setVisibility(0);
                                    break;
                            }
                            return J9.A.f4453a;
                        }
                    }, new W9.l() { // from class: f4.f
                        @Override // W9.l
                        public final Object invoke(Object obj2) {
                            switch (i11) {
                                case 0:
                                    DramaPlayActivity this$02 = this$0;
                                    Intrinsics.checkNotNullParameter(this$02, "this$0");
                                    FrameLayout view22 = view2;
                                    Intrinsics.checkNotNullParameter(view22, "$view");
                                    this$02.f19278q = true;
                                    view22.setVisibility(8);
                                    break;
                                case 1:
                                    DramaPlayActivity this$03 = this$0;
                                    Intrinsics.checkNotNullParameter(this$03, "this$0");
                                    FrameLayout view3 = view2;
                                    Intrinsics.checkNotNullParameter(view3, "$view");
                                    this$03.f19278q = false;
                                    view3.setVisibility(0);
                                    break;
                                case 2:
                                    DramaPlayActivity this$04 = this$0;
                                    Intrinsics.checkNotNullParameter(this$04, "this$0");
                                    FrameLayout view4 = view2;
                                    Intrinsics.checkNotNullParameter(view4, "$view");
                                    this$04.f19278q = true;
                                    view4.setVisibility(8);
                                    break;
                                default:
                                    DramaPlayActivity this$05 = this$0;
                                    Intrinsics.checkNotNullParameter(this$05, "this$0");
                                    FrameLayout view5 = view2;
                                    Intrinsics.checkNotNullParameter(view5, "$view");
                                    this$05.f19278q = false;
                                    view5.setVisibility(0);
                                    break;
                            }
                            return J9.A.f4453a;
                        }
                    }, 53);
                    c3679j2.q();
                }
                return a3;
            case 17:
                int iIntValue3 = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ShortPlayFragment shortPlayFragment6 = this$0.j;
                if (shortPlayFragment6 != null) {
                    shortPlayFragment6.setCurrentPlayTimeSeconds(iIntValue3);
                }
                this$0.z();
                return a3;
            default:
                int iIntValue4 = ((Integer) obj).intValue();
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                return this$0.l().d(iIntValue4);
        }
    }
}
