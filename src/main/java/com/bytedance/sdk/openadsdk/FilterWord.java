package com.bytedance.sdk.openadsdk;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FilterWord {
    private boolean JXf;
    private String ZAy;
    private String ed;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private List<FilterWord> f18294pc;

    public FilterWord(String str, String str2) {
        this.ZAy = str;
        this.ed = str2;
    }

    public void addOption(FilterWord filterWord) {
        if (filterWord == null) {
            return;
        }
        if (this.f18294pc == null) {
            this.f18294pc = new ArrayList();
        }
        this.f18294pc.add(filterWord);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FilterWord)) {
            return false;
        }
        FilterWord filterWord = (FilterWord) obj;
        return filterWord.getId().equals(getId()) && filterWord.getName().equals(getName());
    }

    public String getId() {
        return this.ZAy;
    }

    public boolean getIsSelected() {
        return this.JXf;
    }

    public String getName() {
        return this.ed;
    }

    public List<FilterWord> getOptions() {
        return this.f18294pc;
    }

    public boolean hasSecondOptions() {
        List<FilterWord> list = this.f18294pc;
        return (list == null || list.isEmpty()) ? false : true;
    }

    public boolean isValid() {
        return (TextUtils.isEmpty(this.ZAy) || TextUtils.isEmpty(this.ed)) ? false : true;
    }

    public void setId(String str) {
        this.ZAy = str;
    }

    public void setIsSelected(boolean z3) {
        this.JXf = z3;
    }

    public void setName(String str) {
        this.ed = str;
    }

    public FilterWord() {
    }
}
