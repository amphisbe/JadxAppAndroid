package com.mbridge.msdk.dycreator.wrapper;

import com.mbridge.msdk.dycreator.listener.DyCountDownListenerWrapper;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class DyOption {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private List<String> f25064a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File f25065b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CampaignEx f25066c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DyAdType f25067d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f25068e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f25069f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f25070g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f25071h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f25072i;
    private boolean j;
    private boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f25073l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f25074m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f25075n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f25076o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f25077p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f25078q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DyCountDownListenerWrapper f25079r;

    public static class Builder implements IViewOptionBuilder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private List<String> f25080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private File f25081b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CampaignEx f25082c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private DyAdType f25083d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f25084e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private String f25085f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f25086g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f25087h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private boolean f25088i;
        private boolean j;
        private boolean k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private int f25089l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private int f25090m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private int f25091n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private int f25092o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private int f25093p;

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder adChoiceLink(String str) {
            this.f25085f = str;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public DyOption build() {
            return new DyOption(this);
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder campaignEx(CampaignEx campaignEx) {
            this.f25082c = campaignEx;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder canSkip(boolean z3) {
            this.f25084e = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder countDownTime(int i7) {
            this.f25092o = i7;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder dyAdType(DyAdType dyAdType) {
            this.f25083d = dyAdType;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder file(File file) {
            this.f25081b = file;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder fileDirs(List<String> list) {
            this.f25080a = list;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isApkInfoVisible(boolean z3) {
            this.j = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isClickButtonVisible(boolean z3) {
            this.f25087h = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isLogoVisible(boolean z3) {
            this.k = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isScreenClick(boolean z3) {
            this.f25086g = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder isShakeVisible(boolean z3) {
            this.f25088i = z3;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder orientation(int i7) {
            this.f25091n = i7;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeStrenght(int i7) {
            this.f25089l = i7;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder shakeTime(int i7) {
            this.f25090m = i7;
            return this;
        }

        @Override // com.mbridge.msdk.dycreator.wrapper.DyOption.IViewOptionBuilder
        public IViewOptionBuilder templateType(int i7) {
            this.f25093p = i7;
            return this;
        }
    }

    public interface IViewOptionBuilder {
        IViewOptionBuilder adChoiceLink(String str);

        DyOption build();

        IViewOptionBuilder campaignEx(CampaignEx campaignEx);

        IViewOptionBuilder canSkip(boolean z3);

        IViewOptionBuilder countDownTime(int i7);

        IViewOptionBuilder dyAdType(DyAdType dyAdType);

        IViewOptionBuilder file(File file);

        IViewOptionBuilder fileDirs(List<String> list);

        IViewOptionBuilder isApkInfoVisible(boolean z3);

        IViewOptionBuilder isClickButtonVisible(boolean z3);

        IViewOptionBuilder isLogoVisible(boolean z3);

        IViewOptionBuilder isScreenClick(boolean z3);

        IViewOptionBuilder isShakeVisible(boolean z3);

        IViewOptionBuilder orientation(int i7);

        IViewOptionBuilder shakeStrenght(int i7);

        IViewOptionBuilder shakeTime(int i7);

        IViewOptionBuilder templateType(int i7);
    }

    public DyOption(Builder builder) {
        this.f25064a = builder.f25080a;
        this.f25065b = builder.f25081b;
        this.f25066c = builder.f25082c;
        this.f25067d = builder.f25083d;
        this.f25070g = builder.f25084e;
        this.f25068e = builder.f25085f;
        this.f25069f = builder.f25086g;
        this.f25071h = builder.f25087h;
        this.j = builder.j;
        this.f25072i = builder.f25088i;
        this.k = builder.k;
        this.f25073l = builder.f25089l;
        this.f25074m = builder.f25090m;
        this.f25075n = builder.f25091n;
        this.f25076o = builder.f25092o;
        this.f25078q = builder.f25093p;
    }

    public String getAdChoiceLink() {
        return this.f25068e;
    }

    public CampaignEx getCampaignEx() {
        return this.f25066c;
    }

    public int getCountDownTime() {
        return this.f25076o;
    }

    public int getCurrentCountDown() {
        return this.f25077p;
    }

    public DyAdType getDyAdType() {
        return this.f25067d;
    }

    public File getFile() {
        return this.f25065b;
    }

    public List<String> getFileDirs() {
        return this.f25064a;
    }

    public int getOrientation() {
        return this.f25075n;
    }

    public int getShakeStrenght() {
        return this.f25073l;
    }

    public int getShakeTime() {
        return this.f25074m;
    }

    public int getTemplateType() {
        return this.f25078q;
    }

    public boolean isApkInfoVisible() {
        return this.j;
    }

    public boolean isCanSkip() {
        return this.f25070g;
    }

    public boolean isClickButtonVisible() {
        return this.f25071h;
    }

    public boolean isClickScreen() {
        return this.f25069f;
    }

    public boolean isLogoVisible() {
        return this.k;
    }

    public boolean isShakeVisible() {
        return this.f25072i;
    }

    public void setDyCountDownListener(int i7) {
        DyCountDownListenerWrapper dyCountDownListenerWrapper = this.f25079r;
        if (dyCountDownListenerWrapper != null) {
            dyCountDownListenerWrapper.getCountDownValue(i7);
        }
        this.f25077p = i7;
    }

    public void setDyCountDownListenerWrapper(DyCountDownListenerWrapper dyCountDownListenerWrapper) {
        this.f25079r = dyCountDownListenerWrapper;
    }
}
