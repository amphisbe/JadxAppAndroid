package com.mbridge.msdk.video.dynview.ordercamp.adapter;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.a1;
import com.mbridge.msdk.foundation.tools.h0;
import com.mbridge.msdk.foundation.tools.l0;
import com.mbridge.msdk.foundation.tools.n0;
import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.foundation.tools.u0;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.setting.h;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public class a extends BaseAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f29410a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f29411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f29412c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.ordercamp.adapter.a$a, reason: collision with other inner class name */
    public class C0287a implements c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f29413a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f29414b;

        public C0287a(ImageView imageView, boolean z3) {
            this.f29413a = imageView;
            this.f29414b = z3;
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onFailedLoad(String str, String str2) {
            if (this.f29414b) {
                this.f29413a.setVisibility(8);
            }
        }

        @Override // com.mbridge.msdk.foundation.same.image.c
        public void onSuccessLoad(Bitmap bitmap, String str) {
            try {
                if (bitmap.isRecycled()) {
                    return;
                }
                this.f29413a.setImageBitmap(bitmap);
            } catch (Throwable th) {
                p0.b("OrderCampAdapter", th.getMessage());
            }
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        RelativeLayout f29416a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        MBRotationView f29417b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        MBridgeImageView f29418c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        RoundImageView f29419d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        TextView f29420e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        TextView f29421f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        TextView f29422g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        TextView f29423h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        MBridgeLevelLayoutView f29424i;
        ImageView j;
        ImageView k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        MBCusRoundImageView f29425l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        MBCusRoundImageView f29426m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        MBStarLevelLayoutView f29427n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        MBHeatLevelLayoutView f29428o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        MBFrameLayout f29429p;
    }

    public a(List<CampaignEx> list) {
        this.f29412c = list;
    }

    private void a(int i7, ViewGroup viewGroup) {
        List<CampaignEx> list = this.f29412c;
        if (list == null || this.f29411b == null || list.size() == 0) {
            return;
        }
        MBridgeImageView mBridgeImageView = this.f29411b.f29418c;
        if (mBridgeImageView != null) {
            a(mBridgeImageView, this.f29412c.get(i7).getImageUrl(), false);
        }
        ImageView imageView = this.f29411b.k;
        if (imageView != null) {
            a(imageView, this.f29412c.get(i7).getImageUrl(), false);
        }
        RoundImageView roundImageView = this.f29411b.f29419d;
        if (roundImageView != null) {
            roundImageView.setBorderRadius(25);
            a(this.f29411b.f29419d, this.f29412c.get(i7).getIconUrl(), true);
        }
        double rating = this.f29412c.get(i7).getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        MBridgeLevelLayoutView mBridgeLevelLayoutView = this.f29411b.f29424i;
        if (mBridgeLevelLayoutView != null) {
            mBridgeLevelLayoutView.setRatingAndUser(rating, this.f29412c.get(i7).getNumberRating());
            this.f29411b.f29424i.setOrientation(0);
        }
        MBRotationView mBRotationView = this.f29411b.f29417b;
        if (mBRotationView != null) {
            mBRotationView.setWidthRatio(1.0f);
            this.f29411b.f29417b.setHeightRatio(1.0f);
            this.f29411b.f29417b.setAutoscroll(false);
        }
        MBridgeImageView mBridgeImageView2 = this.f29411b.f29418c;
        if (mBridgeImageView2 != null) {
            mBridgeImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
        }
    }

    private View b(int i7) throws Throwable {
        View viewA;
        String cMPTEntryUrl;
        String str;
        try {
            List<CampaignEx> list = this.f29412c;
            cMPTEntryUrl = "";
            if (list == null || list.get(i7) == null) {
                str = "501";
            } else {
                str = this.f29412c.get(i7).getMof_tplid() + "";
                cMPTEntryUrl = this.f29412c.get(i7).getCMPTEntryUrl();
            }
        } catch (Exception e2) {
            p0.b("OrderCampAdapter", e2.getMessage());
            viewA = null;
        }
        if (TextUtils.isEmpty(cMPTEntryUrl)) {
            return a();
        }
        int iF = l0.F(com.mbridge.msdk.foundation.controller.c.m().d());
        String strA = y.a(0, str, cMPTEntryUrl);
        if (TextUtils.isEmpty(strA)) {
            return a();
        }
        File file = new File(strA + File.separator + "template_config.json");
        if (file.isFile() && file.exists()) {
            List<String> listA = n0.a(strA, "template_" + str + "_" + iF + "_item");
            if (listA == null) {
                return a();
            }
            viewA = a(i7, listA);
            return this.f29410a ? viewA : a();
        }
        return a();
    }

    private int c(String str) {
        return h0.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), str, "id");
    }

    public int d(String str) {
        return h0.a(com.mbridge.msdk.foundation.controller.c.m().d().getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<CampaignEx> list = this.f29412c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f29412c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i7) {
        List<CampaignEx> list = this.f29412c;
        if (list != null) {
            return list.get(i7);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i7) {
        return i7;
    }

    @Override // android.widget.Adapter
    public View getView(int i7, View view, ViewGroup viewGroup) throws Throwable {
        try {
            if (view == null) {
                view = b(i7);
            } else {
                this.f29411b = (b) view.getTag();
            }
            a(view);
            if (this.f29410a) {
                b(i7, viewGroup);
            } else {
                a(i7, viewGroup);
            }
            a(i7);
        } catch (Exception e2) {
            p0.b("OrderCampAdapter", e2.getMessage());
        }
        List<CampaignEx> list = this.f29412c;
        if (list != null && list.size() > i7) {
            a1.a(view, this.f29412c.get(i7).getLocalRequestId(), this.f29412c.get(i7).getLocalAllowTrackClick());
        }
        return view;
    }

    private void b(int i7, ViewGroup viewGroup) {
        List<CampaignEx> list = this.f29412c;
        if (list == null || this.f29411b == null || list.size() == 0) {
            return;
        }
        MBCusRoundImageView mBCusRoundImageView = this.f29411b.f29425l;
        if (mBCusRoundImageView != null) {
            mBCusRoundImageView.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
            a(this.f29411b.f29425l, this.f29412c.get(i7).getImageUrl(), false);
        }
        ImageView imageView = this.f29411b.k;
        if (imageView != null) {
            a(imageView, this.f29412c.get(i7).getImageUrl(), false);
        }
        MBCusRoundImageView mBCusRoundImageView2 = this.f29411b.f29426m;
        if (mBCusRoundImageView2 != null) {
            mBCusRoundImageView2.setBorder(50, 20, -1);
            a(this.f29411b.f29426m, this.f29412c.get(i7).getIconUrl(), true);
        }
        double rating = this.f29412c.get(i7).getRating();
        if (rating <= 0.0d) {
            rating = 5.0d;
        }
        MBStarLevelLayoutView mBStarLevelLayoutView = this.f29411b.f29427n;
        if (mBStarLevelLayoutView != null) {
            mBStarLevelLayoutView.setRating((int) rating);
            this.f29411b.f29427n.setOrientation(0);
        }
        MBHeatLevelLayoutView mBHeatLevelLayoutView = this.f29411b.f29428o;
        if (mBHeatLevelLayoutView != null) {
            mBHeatLevelLayoutView.setHeatCount(this.f29412c.get(i7).getNumberRating());
        }
    }

    private View a(int i7, List<String> list) {
        int iF = l0.F(com.mbridge.msdk.foundation.controller.c.m().d());
        h.b().d(com.mbridge.msdk.foundation.controller.c.m().b());
        View viewCreateDynamicView = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.f29412c.get(i7)).fileDirs(list).dyAdType(DyAdType.REWARD).orientation(iF).adChoiceLink(u0.a(this.f29412c.get(i7))).build());
        if (viewCreateDynamicView != null) {
            this.f29410a = true;
            b bVar = new b();
            this.f29411b = bVar;
            bVar.f29425l = (MBCusRoundImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_iv"));
            this.f29411b.k = (ImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_iv_burl"));
            this.f29411b.f29426m = (MBCusRoundImageView) viewCreateDynamicView.findViewById(b("mbridge_lv_icon_iv"));
            this.f29411b.f29427n = (MBStarLevelLayoutView) viewCreateDynamicView.findViewById(b("mbridge_lv_sv_starlevel"));
            this.f29411b.f29429p = (MBFrameLayout) viewCreateDynamicView.findViewById(b("mbridge_lv_ration"));
            viewCreateDynamicView.setTag(this.f29411b);
        }
        return viewCreateDynamicView;
    }

    private int b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    private View a() {
        View viewInflate = LayoutInflater.from(com.mbridge.msdk.foundation.controller.c.m().d()).inflate(d("mbridge_order_layout_item"), (ViewGroup) null);
        b bVar = new b();
        this.f29411b = bVar;
        bVar.f29418c = (MBridgeImageView) viewInflate.findViewById(c("mbridge_lv_iv"));
        this.f29411b.k = (ImageView) viewInflate.findViewById(c("mbridge_lv_iv_burl"));
        this.f29411b.f29419d = (RoundImageView) viewInflate.findViewById(c("mbridge_lv_icon_iv"));
        this.f29411b.f29424i = (MBridgeLevelLayoutView) viewInflate.findViewById(c("mbridge_lv_sv_starlevel"));
        this.f29411b.f29417b = (MBRotationView) viewInflate.findViewById(c("mbridge_lv_ration"));
        viewInflate.setTag(this.f29411b);
        return viewInflate;
    }

    private void a(View view) {
        this.f29411b.f29416a = (RelativeLayout) view.findViewById(a("mbridge_lv_item_rl"));
        this.f29411b.f29420e = (TextView) view.findViewById(a("mbridge_lv_title_tv"));
        this.f29411b.f29422g = (TextView) view.findViewById(a("mbridge_lv_tv_install"));
        this.f29411b.f29428o = (MBHeatLevelLayoutView) view.findViewById(a("mbridge_lv_sv_heat_level"));
        this.f29411b.f29421f = (TextView) view.findViewById(a("mbridge_lv_desc_tv"));
        this.f29411b.j = (ImageView) view.findViewById(a("mbridge_iv_flag"));
        this.f29411b.f29423h = (TextView) view.findViewById(a("mbridge_order_viewed_tv"));
    }

    private void a(ImageView imageView, String str, boolean z3) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.mbridge.msdk.foundation.same.image.b.a(imageView.getContext()).a(str, new C0287a(imageView, z3));
        } else if (z3) {
            imageView.setVisibility(8);
        }
    }

    private void a(int i7) {
        b bVar = this.f29411b;
        if (bVar != null) {
            if (bVar.f29420e != null) {
                this.f29411b.f29420e.setText(this.f29412c.get(i7).getAppName());
            }
            if (this.f29411b.f29421f != null) {
                this.f29411b.f29421f.setText(this.f29412c.get(i7).getAppDesc());
            }
            if (this.f29411b.f29422g != null) {
                String adCall = this.f29412c.get(i7).getAdCall();
                if (this.f29411b.f29422g instanceof MBridgeTextView) {
                    ((MBridgeTextView) this.f29411b.f29422g).setObjectAnimator(new com.mbridge.msdk.video.dynview.ui.b().a(this.f29411b.f29422g));
                }
                this.f29411b.f29422g.setText(adCall);
            }
            if (this.f29411b.j != null) {
                try {
                    String language = Locale.getDefault().getLanguage();
                    Context contextD = com.mbridge.msdk.foundation.controller.c.m().d();
                    if (contextD != null) {
                        if (!TextUtils.isEmpty(language) && language.equals("zh")) {
                            this.f29411b.j.setImageDrawable(contextD.getResources().getDrawable(contextD.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
                        } else {
                            this.f29411b.j.setImageDrawable(contextD.getResources().getDrawable(contextD.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", com.mbridge.msdk.foundation.controller.c.m().h())));
                        }
                    }
                } catch (Exception e2) {
                    p0.b("OrderCampAdapter", e2.getMessage());
                }
                u0.a(2, this.f29411b.j, this.f29412c.get(i7), com.mbridge.msdk.foundation.controller.c.m().d(), false, null);
            }
            if (this.f29411b.f29423h != null) {
                try {
                    this.f29411b.f29423h.setText(com.mbridge.msdk.foundation.controller.c.m().d().getResources().getString(com.mbridge.msdk.foundation.controller.c.m().d().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", com.mbridge.msdk.foundation.controller.c.m().h())));
                    this.f29411b.f29423h.setVisibility(0);
                } catch (Exception e10) {
                    p0.b("OrderCampAdapter", e10.getMessage());
                }
            }
        }
    }

    private int a(String str) {
        if (this.f29410a) {
            return b(str);
        }
        return c(str);
    }
}
