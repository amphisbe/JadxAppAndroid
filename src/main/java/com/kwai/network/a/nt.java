package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kuaishou.weapon.p0.IWeaponInitParams;
import com.kuaishou.weapon.p0.WeaponHI;
import g8.EnumC3521a;

/* JADX INFO: loaded from: classes3.dex */
@qs({EnumC3521a.f32385c, EnumC3521a.f32384b})
public class nt extends ys {

    public class a implements IWeaponInitParams {
        public a(nt ntVar) {
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean getAPPLISTSwitch() {
            return false;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getAppKey() {
            return "500000";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getChannel() {
            return "GOOGLE";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getDeviceId() {
            return TextUtils.isEmpty(c7.f21859a) ? o7.b("ADVERTISE_ID_FILE", "advertise_id", "") : c7.f21859a;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean getPrivacySwitch() {
            return true;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getProductName() {
            return "ksadsdk";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getSecKey() {
            return "d662fd25fbe6e3c2d10adbd11edbb950";
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public String getUserId() {
            return null;
        }

        @Override // com.kuaishou.weapon.p0.IWeaponInitParams
        public boolean isLoadSo() {
            return false;
        }
    }

    @Override // com.kwai.network.a.ys
    public int a() {
        return 1002012;
    }

    @Override // com.kwai.network.a.ys
    public String b() {
        return "WeaponInitTask";
    }

    @Override // com.kwai.network.a.ys
    public void a(Context context) {
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        Boolean boolValueOf = e0Var != null ? Boolean.valueOf(e0Var.a((h0) d5.SWITCH_ENABLE_INIT_WEAPON_TASK, true)) : null;
        gc.a("SwitchKeyConstants", "switch_enable_init_weapon_task:" + boolValueOf);
        if (boolValueOf != null ? boolValueOf.booleanValue() : true) {
            WeaponHI.init(context.getApplicationContext(), new a(this));
            gc.a("init", "WeaponInitTask init finish");
        }
    }
}
