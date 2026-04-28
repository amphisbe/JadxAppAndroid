package com.applovin.mediation.nativeAds;

import B.RunnableC0324a;
import B4.e;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.applovin.impl.mediation.ads.a;
import com.applovin.impl.mediation.ads.b;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.nativeAd.AppLovinStarRatingView;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.ImageViewUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.u2;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.nativeAds.MaxNativeAd;
import com.applovin.mediation.nativeAds.MaxNativeAdViewBinder;
import com.applovin.sdk.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MaxNativeAdView extends FrameLayout {
    public static final String MEDIUM_TEMPLATE_1 = "medium_template_1";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final View f16477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextView f16478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TextView f16479c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextView f16480d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Button f16481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ImageView f16482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final FrameLayout f16483g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ViewGroup f16484h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final FrameLayout f16485i;
    private final ViewGroup j;
    private final ViewGroup k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final FrameLayout f16486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private b f16487m;

    public class a implements ViewTreeObserver.OnPreDrawListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ WeakReference f16488a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f16489b;

        public a(WeakReference weakReference, ViewGroup viewGroup) {
            this.f16488a = weakReference;
            this.f16489b = viewGroup;
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            ViewTreeObserver viewTreeObserver = (ViewTreeObserver) this.f16488a.get();
            if (viewTreeObserver == null || !viewTreeObserver.isAlive()) {
                k.f15684C0.O();
                if (o.a()) {
                    k.f15684C0.O().k("MaxNativeAdView", "Failed to remove onPreDrawListener since the view tree observer is not alive.");
                }
            } else {
                viewTreeObserver.removeOnPreDrawListener(this);
            }
            this.f16488a.clear();
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f16489b.getLayoutParams();
            layoutParams.height = ((View) this.f16489b.getParent()).getWidth();
            this.f16489b.setLayoutParams(layoutParams);
            return true;
        }
    }

    public MaxNativeAdView(MaxNativeAd maxNativeAd, Activity activity) {
        this(maxNativeAd, (String) null, activity);
    }

    public b getAdViewTracker() {
        return this.f16487m;
    }

    public TextView getAdvertiserTextView() {
        return this.f16479c;
    }

    public TextView getBodyTextView() {
        return this.f16480d;
    }

    public Button getCallToActionButton() {
        return this.f16481e;
    }

    public List<View> getClickableViews() {
        ArrayList arrayList = new ArrayList(5);
        TextView textView = this.f16478b;
        if (textView != null) {
            arrayList.add(textView);
        }
        TextView textView2 = this.f16479c;
        if (textView2 != null) {
            arrayList.add(textView2);
        }
        TextView textView3 = this.f16480d;
        if (textView3 != null) {
            arrayList.add(textView3);
        }
        Button button = this.f16481e;
        if (button != null) {
            arrayList.add(button);
        }
        ImageView imageView = this.f16482f;
        if (imageView != null) {
            arrayList.add(imageView);
        }
        return arrayList;
    }

    @Deprecated
    public FrameLayout getIconContentView() {
        return this.f16483g;
    }

    public ImageView getIconImageView() {
        return this.f16482f;
    }

    public View getMainView() {
        return this.f16477a;
    }

    @Deprecated
    public FrameLayout getMediaContentView() {
        return this.f16486l;
    }

    public ViewGroup getMediaContentViewGroup() {
        ViewGroup viewGroup = this.k;
        return viewGroup != null ? viewGroup : this.f16486l;
    }

    @Deprecated
    public FrameLayout getOptionsContentView() {
        return this.f16485i;
    }

    public ViewGroup getOptionsContentViewGroup() {
        ViewGroup viewGroup = this.f16484h;
        return viewGroup != null ? viewGroup : this.f16485i;
    }

    public ViewGroup getStarRatingContentViewGroup() {
        return this.j;
    }

    public TextView getTitleTextView() {
        return this.f16478b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b bVar = this.f16487m;
        if (bVar != null) {
            bVar.c();
        }
        if (isHardwareAccelerated()) {
            return;
        }
        o.j("MaxNativeAdView", "Attached to non-hardware accelerated window: some native ad views require hardware accelerated Activities to render properly.");
    }

    public void recycle() {
        setOnClickListener(null);
        b bVar = this.f16487m;
        if (bVar != null) {
            bVar.a();
            this.f16487m = null;
        }
        View view = this.f16477a;
        if (view == null || view.getParent() == this) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) this.f16477a.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            removeView(viewGroup);
        }
        addView(this.f16477a);
    }

    public void render(u2 u2Var, a.InterfaceC0025a interfaceC0025a, k kVar) {
        recycle();
        if (!u2Var.p0().get() || !u2Var.n0().get()) {
            this.f16487m = new b(u2Var, this, interfaceC0025a, kVar);
        }
        MaxNativeAd nativeAd = u2Var.getNativeAd();
        if (u2Var.q0() && nativeAd.isContainerClickable()) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("MaxNativeAdView", "Enabling container click");
            }
            setOnClickListener(new e(nativeAd, 2));
        }
        if (StringUtils.isValidString(u2Var.o0())) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("MaxNativeAdView", "Rendering template ad view");
            }
            b(nativeAd);
            return;
        }
        kVar.O();
        if (o.a()) {
            kVar.O().a("MaxNativeAdView", "Rendering custom ad view");
        }
        a(nativeAd);
    }

    public MaxNativeAdView(String str, Context context) {
        this((MaxNativeAd) null, str, context);
    }

    private int a(String str, MaxAdFormat maxAdFormat) {
        if (maxAdFormat == MaxAdFormat.NATIVE) {
            if ("small_template_1".equalsIgnoreCase(str)) {
                return R.layout.max_native_ad_small_template_1;
            }
            if (MEDIUM_TEMPLATE_1.equalsIgnoreCase(str)) {
                return R.layout.max_native_ad_medium_template_1;
            }
            throw new IllegalArgumentException(Z1.a.l("Attempting to render MAX native ad with invalid format: ", str));
        }
        if (maxAdFormat == MaxAdFormat.BANNER) {
            return "vertical_banner_template".equals(str) ? R.layout.max_native_ad_vertical_banner_view : ("media_banner_template".equals(str) || "no_body_banner_template".equals(str)) ? R.layout.max_native_ad_media_banner_view : "vertical_media_banner_template".equals(str) ? R.layout.max_native_ad_vertical_media_banner_view : R.layout.max_native_ad_banner_view;
        }
        if (maxAdFormat == MaxAdFormat.LEADER) {
            return "vertical_leader_template".equals(str) ? R.layout.max_native_ad_vertical_leader_view : R.layout.max_native_ad_leader_view;
        }
        if (maxAdFormat == MaxAdFormat.MREC) {
            return R.layout.max_native_ad_mrec_view;
        }
        throw new IllegalArgumentException("Unsupported ad format: " + maxAdFormat);
    }

    private void b(MaxNativeAd maxNativeAd) {
        if (this.f16478b == null) {
            o.j("MaxNativeAdView", "Rendering template ad view without title text view");
        } else if (StringUtils.isValidString(maxNativeAd.getTitle())) {
            this.f16478b.setText(maxNativeAd.getTitle());
        } else {
            this.f16478b.setVisibility(8);
        }
        if (this.f16479c != null) {
            if (StringUtils.isValidString(maxNativeAd.getAdvertiser())) {
                this.f16479c.setText(maxNativeAd.getAdvertiser());
            } else {
                this.f16479c.setVisibility(8);
            }
        }
        if (this.f16480d != null) {
            if (StringUtils.isValidString(maxNativeAd.getBody())) {
                this.f16480d.setText(maxNativeAd.getBody());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f16480d.setVisibility(8);
            } else {
                this.f16480d.setVisibility(4);
            }
        }
        if (this.f16481e != null) {
            if (StringUtils.isValidString(maxNativeAd.getCallToAction())) {
                this.f16481e.setText(maxNativeAd.getCallToAction());
            } else if (maxNativeAd.getFormat() == MaxAdFormat.NATIVE || maxNativeAd.getFormat() == MaxAdFormat.MREC) {
                this.f16481e.setVisibility(8);
            } else {
                this.f16481e.setVisibility(4);
            }
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        View iconView = maxNativeAd.getIconView();
        FrameLayout frameLayout = this.f16483g;
        if (frameLayout != null) {
            if (icon == null || this.f16482f == null) {
                if (iconView != null) {
                    iconView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                    this.f16483g.removeAllViews();
                    this.f16483g.addView(iconView);
                } else {
                    frameLayout.setVisibility(8);
                }
            } else if (icon.getDrawable() != null) {
                this.f16482f.setImageDrawable(icon.getDrawable());
            } else if (icon.getUri() == null || !StringUtils.isValidString(icon.getUri().toString())) {
                this.f16483g.setVisibility(8);
            } else {
                ImageViewUtils.setAndDownscaleImageUri(this.f16482f, icon.getUri());
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        FrameLayout frameLayout2 = this.f16485i;
        if (frameLayout2 != null && optionsView != null) {
            optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            this.f16485i.addView(optionsView);
            this.f16485i.bringToFront();
        } else if (frameLayout2 != null) {
            frameLayout2.setVisibility(8);
        }
        View mediaView = maxNativeAd.getMediaView();
        if (this.f16486l != null) {
            if (mediaView != null) {
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f16486l.addView(mediaView);
            } else if (maxNativeAd.getFormat() == MaxAdFormat.LEADER) {
                this.f16486l.setVisibility(8);
            }
        }
        if (this.j != null) {
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                this.j.removeAllViews();
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.j.addView(appLovinStarRatingView);
            } else {
                this.j.setVisibility(8);
            }
        }
        b();
        postDelayed(new RunnableC0324a(this, 21), 2000L);
    }

    @Deprecated
    public MaxNativeAdView(MaxNativeAd maxNativeAd, String str, Activity activity) {
        this(maxNativeAd, str, activity.getApplicationContext());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaxNativeAdView(MaxNativeAd maxNativeAd, String str, Context context) {
        MaxNativeAdViewBinder.Builder iconContentViewId = new MaxNativeAdViewBinder.Builder(-1).setTemplateType(str).setTitleTextViewId(R.id.applovin_native_title_text_view).setAdvertiserTextViewId(R.id.applovin_native_advertiser_text_view).setBodyTextViewId(R.id.applovin_native_body_text_view).setCallToActionButtonId(R.id.applovin_native_cta_button).setIconImageViewId(R.id.applovin_native_icon_image_view).setIconContentViewId(R.id.applovin_native_icon_view);
        int i7 = R.id.applovin_native_options_view;
        MaxNativeAdViewBinder.Builder starRatingContentViewGroupId = iconContentViewId.setOptionsContentViewGroupId(i7).setOptionsContentFrameLayoutId(i7).setStarRatingContentViewGroupId(R.id.applovin_native_star_rating_view);
        int i9 = R.id.applovin_native_media_content_view;
        this(maxNativeAd, starRatingContentViewGroupId.setMediaContentViewGroupId(i9).setMediaContentFrameLayoutId(i9).build(), context);
    }

    public MaxNativeAdView(MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        this((MaxNativeAd) null, maxNativeAdViewBinder, context);
    }

    public MaxNativeAdView(MaxNativeAd maxNativeAd, MaxNativeAdViewBinder maxNativeAdViewBinder, Context context) {
        int iA;
        super(context);
        boolean z3 = maxNativeAdViewBinder.templateType != null;
        MaxAdFormat format = maxNativeAd != null ? maxNativeAd.getFormat() : MaxAdFormat.NATIVE;
        View view = maxNativeAdViewBinder.mainView;
        if (view != null) {
            this.f16477a = view;
        } else {
            if (z3) {
                iA = a(maxNativeAdViewBinder.templateType, format);
            } else {
                iA = maxNativeAdViewBinder.layoutResourceId;
            }
            this.f16477a = LayoutInflater.from(context).inflate(iA, (ViewGroup) this, false);
        }
        addView(this.f16477a);
        this.f16478b = (TextView) findViewById(maxNativeAdViewBinder.titleTextViewId);
        this.f16479c = (TextView) findViewById(maxNativeAdViewBinder.advertiserTextViewId);
        this.f16480d = (TextView) findViewById(maxNativeAdViewBinder.bodyTextViewId);
        this.f16481e = (Button) findViewById(maxNativeAdViewBinder.callToActionButtonId);
        this.f16482f = (ImageView) findViewById(maxNativeAdViewBinder.iconImageViewId);
        this.f16483g = (FrameLayout) findViewById(maxNativeAdViewBinder.iconContentViewId);
        this.f16484h = (ViewGroup) findViewById(maxNativeAdViewBinder.optionsContentViewGroupId);
        this.f16485i = (FrameLayout) findViewById(maxNativeAdViewBinder.optionsContentFrameLayoutId);
        this.j = (ViewGroup) findViewById(maxNativeAdViewBinder.starRatingContentViewGroupId);
        this.k = (ViewGroup) findViewById(maxNativeAdViewBinder.mediaContentViewGroupId);
        this.f16486l = (FrameLayout) findViewById(maxNativeAdViewBinder.mediaContentFrameLayoutId);
        if (maxNativeAd != null) {
            b(maxNativeAd);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a() {
        setSelected(true);
    }

    private void a(MaxNativeAd maxNativeAd) {
        TextView textView = this.f16478b;
        if (textView != null) {
            textView.setText(maxNativeAd.getTitle());
        }
        TextView textView2 = this.f16480d;
        if (textView2 != null) {
            textView2.setText(maxNativeAd.getBody());
        }
        TextView textView3 = this.f16479c;
        if (textView3 != null) {
            textView3.setText(maxNativeAd.getAdvertiser());
        }
        Button button = this.f16481e;
        if (button != null) {
            button.setText(maxNativeAd.getCallToAction());
        }
        MaxNativeAd.MaxNativeAdImage icon = maxNativeAd.getIcon();
        ImageView imageView = this.f16482f;
        if (imageView != null) {
            if (icon != null) {
                if (icon.getDrawable() != null) {
                    this.f16482f.setImageDrawable(icon.getDrawable());
                } else if (icon.getUri() != null) {
                    ImageViewUtils.setAndDownscaleImageUri(this.f16482f, icon.getUri());
                } else {
                    this.f16482f.setImageDrawable(null);
                }
            } else {
                imageView.setImageDrawable(null);
            }
        }
        View mediaView = maxNativeAd.getMediaView();
        ViewGroup viewGroup = this.k;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            if (mediaView != null) {
                ViewParent parent = mediaView.getParent();
                if (parent != null) {
                    ((ViewGroup) parent).removeAllViews();
                }
                mediaView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.k.addView(mediaView);
            }
        }
        View optionsView = maxNativeAd.getOptionsView();
        ViewGroup viewGroup2 = this.f16484h;
        if (viewGroup2 != null) {
            viewGroup2.removeAllViews();
            if (optionsView != null) {
                ViewParent parent2 = optionsView.getParent();
                if (parent2 != null) {
                    ((ViewGroup) parent2).removeAllViews();
                }
                optionsView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.f16484h.addView(optionsView);
                this.f16484h.bringToFront();
            }
        }
        ViewGroup viewGroup3 = this.j;
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
            Double starRating = maxNativeAd.getStarRating();
            if (starRating != null) {
                AppLovinStarRatingView appLovinStarRatingView = new AppLovinStarRatingView(starRating, getContext());
                appLovinStarRatingView.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                this.j.addView(appLovinStarRatingView);
            }
        }
    }

    private void b() {
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.applovin_native_inner_parent_layout);
        if (viewGroup == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.addOnPreDrawListener(new a(new WeakReference(viewTreeObserver), viewGroup));
        }
    }
}
