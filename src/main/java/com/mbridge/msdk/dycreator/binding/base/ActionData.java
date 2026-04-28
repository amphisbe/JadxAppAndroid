package com.mbridge.msdk.dycreator.binding.base;

import com.mbridge.msdk.dycreator.listener.action.EAction;
import com.mbridge.msdk.dycreator.viewdata.base.a;

/* JADX INFO: loaded from: classes3.dex */
public class ActionData {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private a f24884a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private EAction f24885b;

    public a getBaseViewData() {
        return this.f24884a;
    }

    public EAction geteAction() {
        return this.f24885b;
    }

    public void setBaseViewData(a aVar) {
        this.f24884a = aVar;
    }

    public void seteAction(EAction eAction) {
        this.f24885b = eAction;
    }
}
