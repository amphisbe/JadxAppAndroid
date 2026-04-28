package com.aliyun.subtitle;

import android.content.Context;
import android.text.Html;
import android.text.SpannableStringBuilder;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class SubtitleView extends RelativeLayout {
    public static final String EXTRA_COLOR__STRING = "extra_color";
    public static final String EXTRA_GRAVITY__ENUM = "extra_gravity";
    public static final String EXTRA_LOCATION__INT = "extra_location";
    public static final String EXTRA_SIZE_PX__INT = "extra_size_px";
    private static final String TAG = "SubtitleView";
    private String mDefaultColor;
    private int mDefaultLocation;
    private float mDefaultPercent;
    private int mDefaultSize;
    private LinearLayout mLinerLayout;
    private Map<String, TextView> mSubtitleView;
    private TextViewPool mTextViewPool;
    private int maxSubtitleShowCount;

    public static class DefaultValueBuilder {
        int mLocation = 24;
        int mTextSize = -1;
        float mTextSizePercent = 0.08f;
        String mTextColor = "#FFFFFFFF";

        public DefaultValueBuilder setColor(String str) {
            this.mTextColor = str;
            return this;
        }

        public DefaultValueBuilder setLocation(int i7) {
            this.mLocation = i7;
            return this;
        }

        public DefaultValueBuilder setSize(int i7) {
            this.mTextSize = i7;
            return this;
        }

        public DefaultValueBuilder setSizePercent(float f5) {
            this.mTextSizePercent = f5;
            return this;
        }
    }

    public static class Subtitle {
        public String content;
        public Map<String, Object> extraInfo;
        public String id;
    }

    public SubtitleView(Context context) {
        super(context);
        this.maxSubtitleShowCount = 6;
        this.mSubtitleView = new HashMap();
        init();
    }

    private RelativeLayout.LayoutParams getFinalParam(Subtitle subtitle) {
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        LocationStyle.setLocation(layoutParams, subtitle.extraInfo, this.mDefaultLocation);
        return layoutParams;
    }

    private SpannableStringBuilder getFinalText(Subtitle subtitle) {
        String str;
        if (subtitle == null || (str = subtitle.content) == null) {
            return new SpannableStringBuilder("");
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(Html.fromHtml(str.replace("\n", "<br>")));
        Map<String, Object> map = subtitle.extraInfo;
        TextSytle.setTextColor(spannableStringBuilder, map, this.mDefaultColor);
        TextSytle.setTextSize(spannableStringBuilder, map, this.mDefaultSize);
        return spannableStringBuilder;
    }

    private TextView getFinalTextView(Subtitle subtitle) {
        TextView textView = new TextView(getContext());
        Map<String, Object> map = subtitle.extraInfo;
        if (map == null) {
            textView.setGravity(17);
        } else {
            map.containsKey(EXTRA_GRAVITY__ENUM);
        }
        return textView;
    }

    private void init() {
        this.mTextViewPool = new TextViewPool(getContext());
        setDefaultValue(new DefaultValueBuilder());
        if (this.mLinerLayout == null) {
            this.mLinerLayout = new LinearLayout(getContext());
        }
    }

    public void clearSubtitles() {
        this.mLinerLayout.removeAllViews();
        this.mSubtitleView.clear();
    }

    public void dismiss(String str) {
        this.mTextViewPool.recycle(this.mSubtitleView.remove(str));
    }

    public int getMaxSubtitleShowCount() {
        return this.maxSubtitleShowCount;
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z3, int i7, int i9, int i10, int i11) {
        super.onLayout(z3, i7, i9, i10, i11);
        int i12 = i11 - i9;
        if (this.mDefaultSize > 0) {
            return;
        }
        float f5 = this.mDefaultPercent;
        if (f5 > 0.0f) {
            this.mDefaultSize = (int) (f5 * i12);
        }
        if (this.mDefaultSize <= 0) {
            this.mDefaultSize = 20;
        }
    }

    public void setDefaultValue(DefaultValueBuilder defaultValueBuilder) {
        this.mDefaultLocation = defaultValueBuilder.mLocation;
        this.mDefaultPercent = defaultValueBuilder.mTextSizePercent;
        this.mDefaultSize = defaultValueBuilder.mTextSize;
        this.mDefaultColor = defaultValueBuilder.mTextColor;
    }

    public void setMaxSubtitleShowCount(int i7) {
        this.maxSubtitleShowCount = i7;
    }

    public void show(Subtitle subtitle) {
        SpannableStringBuilder finalText = getFinalText(subtitle);
        RelativeLayout.LayoutParams finalParam = getFinalParam(subtitle);
        TextView finalTextView = getFinalTextView(subtitle);
        finalTextView.setLayoutParams(finalParam);
        WeakReference weakReference = new WeakReference(finalTextView);
        ((TextView) weakReference.get()).setText(finalText);
        if (this.mLinerLayout.getChildCount() >= getMaxSubtitleShowCount()) {
            this.mLinerLayout.removeAllViews();
        }
        this.mLinerLayout.setOrientation(1);
        if (this.mLinerLayout.getParent() != null) {
            ((ViewGroup) this.mLinerLayout.getParent()).removeView(this.mLinerLayout);
        }
        this.mLinerLayout.setGravity(17);
        this.mLinerLayout.setLayoutParams(finalParam);
        this.mLinerLayout.addView((View) weakReference.get());
        addView(this.mLinerLayout);
        this.mSubtitleView.put(subtitle.id, (TextView) weakReference.get());
    }

    public SubtitleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.maxSubtitleShowCount = 6;
        this.mSubtitleView = new HashMap();
        init();
    }

    public SubtitleView(Context context, AttributeSet attributeSet, int i7) {
        super(context, attributeSet, i7);
        this.maxSubtitleShowCount = 6;
        this.mSubtitleView = new HashMap();
        init();
    }
}
