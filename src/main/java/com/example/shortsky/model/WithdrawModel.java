package com.example.shortsky.model;

import E4.b0;
import J9.A;
import J9.j;
import K9.F;
import W9.l;
import Z5.e;
import androidx.view.LiveData;
import androidx.view.MediatorLiveData;
import androidx.view.MutableLiveData;
import com.example.shortsky.data.AccountDetailData;
import com.formal.shortsky.R;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l4.f;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b4\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b/\b\u0086\b\u0018\u0000 }2\u00020\u0001:\u0001}Bµ\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0001\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0018J\b\u0010_\u001a\u00020\u0011H\u0002J\u0006\u0010`\u001a\u00020\u0003J\u0006\u0010a\u001a\u00020\u0003J\u0006\u0010b\u001a\u00020\u0003J\u0006\u0010c\u001a\u00020\u0003J\u0006\u0010d\u001a\u00020\u0003J\u0006\u0010e\u001a\u00020\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u0003HÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003J\t\u0010i\u001a\u00020\u0007HÆ\u0003J\t\u0010j\u001a\u00020\u0001HÆ\u0003J\t\u0010k\u001a\u00020\u0003HÆ\u0003J\t\u0010l\u001a\u00020\u0003HÆ\u0003J\t\u0010m\u001a\u00020\u0003HÆ\u0003J\t\u0010n\u001a\u00020\u0003HÆ\u0003J\t\u0010o\u001a\u00020\u0003HÆ\u0003J\t\u0010p\u001a\u00020\u0003HÆ\u0003J\t\u0010q\u001a\u00020\u0003HÆ\u0003J\t\u0010r\u001a\u00020\u0011HÆ\u0003J\t\u0010s\u001a\u00020\u0011HÆ\u0003J\t\u0010t\u001a\u00020\u0011HÆ\u0003J\t\u0010u\u001a\u00020\u0011HÆ\u0003J\t\u0010v\u001a\u00020\u0011HÆ\u0003J\t\u0010w\u001a\u00020\u0011HÆ\u0003J½\u0001\u0010x\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00012\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00112\b\b\u0002\u0010\u0015\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u0011HÆ\u0001J\u0013\u0010y\u001a\u00020\u00112\b\u0010z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010{\u001a\u00020\u0007HÖ\u0001J\t\u0010|\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001a\"\u0004\b\u001e\u0010\u001cR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u001a\"\u0004\b \u0010\u001cR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001a\u0010\b\u001a\u00020\u0001X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001a\"\u0004\b*\u0010\u001cR\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001a\"\u0004\b,\u0010\u001cR\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010\u001cR\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u001a\"\u0004\b0\u0010\u001cR\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001a\"\u0004\b2\u0010\u001cR\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u001a\"\u0004\b4\u0010\u001cR\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u001a\"\u0004\b6\u0010\u001cR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u001a\u0010\u0012\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u00108\"\u0004\b<\u0010:R\u001a\u0010\u0013\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u00108\"\u0004\b>\u0010:R\u001a\u0010\u0014\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u00108\"\u0004\b@\u0010:R\u001a\u0010\u0015\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u00108\"\u0004\bB\u0010:R\u001a\u0010\u0016\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u00108\"\u0004\bD\u0010:R\u001d\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030F¢\u0006\b\n\u0000\u001a\u0004\bG\u0010HR\u001f\u0010I\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\bL\u0010MR\u0017\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00030O¢\u0006\b\n\u0000\u001a\u0004\bP\u0010QR\u001f\u0010R\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00110\u00110J¢\u0006\b\n\u0000\u001a\u0004\bS\u0010MR\u001f\u0010T\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\bU\u0010MR\u001f\u0010V\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\bW\u0010MR\u001f\u0010X\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\bY\u0010MR\u001f\u0010Z\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\b[\u0010MR\u001f\u0010\\\u001a\u0010\u0012\f\u0012\n K*\u0004\u0018\u00010\u00030\u00030J¢\u0006\b\n\u0000\u001a\u0004\b]\u0010MR\u0017\u0010^\u001a\b\u0012\u0004\u0012\u00020\u00110O¢\u0006\b\n\u0000\u001a\u0004\b^\u0010Q¨\u0006~"}, d2 = {"Lcom/example/shortsky/model/WithdrawModel;", "", "platform", "", "txType", "showPlatformName", "id", "", RewardPlus.ICON, "account", "name", "email", "phone", "address", "cpf", "type", "showAccount", "", "showPhone", "showName", "showEmail", "showCpf", "showType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZZZZ)V", "getPlatform", "()Ljava/lang/String;", "setPlatform", "(Ljava/lang/String;)V", "getTxType", "setTxType", "getShowPlatformName", "setShowPlatformName", "getId", "()I", "setId", "(I)V", "getIcon", "()Ljava/lang/Object;", "setIcon", "(Ljava/lang/Object;)V", "getAccount", "setAccount", "getName", "setName", "getEmail", "setEmail", "getPhone", "setPhone", "getAddress", "setAddress", "getCpf", "setCpf", "getType", "setType", "getShowAccount", "()Z", "setShowAccount", "(Z)V", "getShowPhone", "setShowPhone", "getShowName", "setShowName", "getShowEmail", "setShowEmail", "getShowCpf", "setShowCpf", "getShowType", "setShowType", "typeMap", "", "getTypeMap", "()Ljava/util/Map;", "typeData", "Landroidx/lifecycle/MutableLiveData;", "kotlin.jvm.PlatformType", "getTypeData", "()Landroidx/lifecycle/MutableLiveData;", "typeValueData", "Landroidx/lifecycle/LiveData;", "getTypeValueData", "()Landroidx/lifecycle/LiveData;", "showTypeList", "getShowTypeList", "accountData", "getAccountData", "phoneData", "getPhoneData", "nameData", "getNameData", "emailData", "getEmailData", "cpfData", "getCpfData", "isValid", "checkState", "getTitle", "getTips", "getAccountHint", "getConfirmName", "getConfirmCpf", "getConfirmType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "copy", "equals", "other", "hashCode", "toString", "Companion", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class WithdrawModel {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private String account;
    private final MutableLiveData<String> accountData;
    private String address;
    private String cpf;
    private final MutableLiveData<String> cpfData;
    private String email;
    private final MutableLiveData<String> emailData;
    private Object icon;
    private int id;
    private final LiveData<Boolean> isValid;
    private String name;
    private final MutableLiveData<String> nameData;
    private String phone;
    private final MutableLiveData<String> phoneData;
    private String platform;
    private boolean showAccount;
    private boolean showCpf;
    private boolean showEmail;
    private boolean showName;
    private boolean showPhone;
    private String showPlatformName;
    private boolean showType;
    private final MutableLiveData<Boolean> showTypeList;
    private String txType;
    private String type;
    private final MutableLiveData<String> typeData;
    private final Map<String, String> typeMap;
    private final LiveData<String> typeValueData;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J*\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\u000bJ\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\u000e"}, d2 = {"Lcom/example/shortsky/model/WithdrawModel$Companion;", "", "<init>", "()V", "create", "Lcom/example/shortsky/model/WithdrawModel;", "platform", "", "txType", "txTypeName", "account", "Lcom/example/shortsky/data/AccountDetailData;", "getIcon", "", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WithdrawModel create(String platform, String txType, String txTypeName, AccountDetailData account) {
            String name;
            String cpf;
            String mobile;
            String email;
            String account2;
            Intrinsics.checkNotNullParameter(platform, "platform");
            Intrinsics.checkNotNullParameter(txType, "txType");
            Intrinsics.checkNotNullParameter(txTypeName, "txTypeName");
            boolean zEqualsIgnoreCase = "payermax".equalsIgnoreCase(platform);
            int id = account != null ? account.getId() : 0;
            Integer numValueOf = Integer.valueOf(getIcon(txType));
            String str = (account == null || (account2 = account.getAccount()) == null) ? "" : account2;
            if (account == null || (name = account.getRealName()) == null) {
                b0 b0Var = b0.f2232a;
                name = b0.f2233b.getName();
            }
            WithdrawModel withdrawModel = new WithdrawModel(platform, txType, txTypeName, id, numValueOf, str, name, (account == null || (email = account.getEmail()) == null) ? "" : email, (account == null || (mobile = account.getMobile()) == null) ? "" : mobile, null, (account == null || (cpf = account.getCpf()) == null) ? "" : cpf, null, false, false, false, false, false, false, 260608, null);
            String lowerCase = txType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            e eVar = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "paypal")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, true, true, false, false, false, 233471, null);
            }
            e eVar2 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "paypal_official")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, false, false, false, false, 258047, null);
            }
            e eVar3 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "pix")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, true, true, false, true, false, 167935, null);
            }
            e eVar4 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "pagbank")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, true, false, true, false, 176127, null);
            }
            e eVar5 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "ovo")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, true, false, false, false, 241663, null);
            }
            e eVar6 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "dana")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, zEqualsIgnoreCase, false, false, false, 241663, null);
            }
            e eVar7 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "gopay")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, true, false, false, false, 241663, null);
            }
            e eVar8 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "lazada")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, zEqualsIgnoreCase, false, false, false, 241663, null);
            }
            e eVar9 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "gcash")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, true, false, false, false, 241663, null);
            }
            e eVar10 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "zalopay")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, zEqualsIgnoreCase, false, false, false, 241663, null);
            }
            e eVar11 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "truemoney")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, zEqualsIgnoreCase, false, false, false, 241663, null);
            }
            e eVar12 = f.f34135b;
            if (Intrinsics.areEqual(lowerCase, "tng")) {
                return WithdrawModel.copy$default(withdrawModel, null, null, null, 0, null, null, null, null, null, null, null, null, true, false, zEqualsIgnoreCase, false, false, false, 241663, null);
            }
            return null;
        }

        public final int getIcon(String platform) {
            Intrinsics.checkNotNullParameter(platform, "platform");
            String lowerCase = platform.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            e eVar = f.f34135b;
            if (!Intrinsics.areEqual(lowerCase, "paypal")) {
                e eVar2 = f.f34135b;
                if (!Intrinsics.areEqual(lowerCase, "paypal_official")) {
                    e eVar3 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "pix")) {
                        return R.drawable.withdraw_icon_pix;
                    }
                    e eVar4 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "pagbank")) {
                        return R.drawable.withdraw_icon_pagbank;
                    }
                    e eVar5 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "ovo")) {
                        return R.drawable.withdraw_icon_ovo;
                    }
                    e eVar6 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "dana")) {
                        return R.drawable.withdraw_icon_dana;
                    }
                    e eVar7 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "gopay")) {
                        return R.drawable.withdraw_icon_gopay;
                    }
                    e eVar8 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "lazada")) {
                        return R.drawable.withdraw_icon_lazada;
                    }
                    e eVar9 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "gcash")) {
                        return R.drawable.withdraw_icon_gcash;
                    }
                    e eVar10 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "zalopay")) {
                        return R.drawable.withdraw_icon_zalopay;
                    }
                    e eVar11 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "truemoney")) {
                        return R.drawable.withdraw_icon_truemoney;
                    }
                    e eVar12 = f.f34135b;
                    if (Intrinsics.areEqual(lowerCase, "tng")) {
                        return R.drawable.withdraw_icon_tng;
                    }
                    return 0;
                }
            }
            return R.drawable.withdraw_icon_paypal;
        }

        private Companion() {
        }
    }

    public WithdrawModel(String platform, String txType, String showPlatformName, int i7, Object icon, String account, String name, String email, String phone, String address, String cpf, String type, boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(txType, "txType");
        Intrinsics.checkNotNullParameter(showPlatformName, "showPlatformName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(cpf, "cpf");
        Intrinsics.checkNotNullParameter(type, "type");
        this.platform = platform;
        this.txType = txType;
        this.showPlatformName = showPlatformName;
        this.id = i7;
        this.icon = icon;
        this.account = account;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.cpf = cpf;
        this.type = type;
        this.showAccount = z3;
        this.showPhone = z7;
        this.showName = z10;
        this.showEmail = z11;
        this.showCpf = z12;
        this.showType = z13;
        this.typeMap = F.C(new j("email", "E: email"), new j("phone", "P: phone"), new j("CPF/CNPJ", "C: CPF/CNPJ"), new j("EVP", "E: EVP"));
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>(this.type);
        this.typeData = mutableLiveData;
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        final int i9 = 0;
        mediatorLiveData.addSource(mutableLiveData, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i9) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData, this, str);
                }
            }
        }));
        this.typeValueData = mediatorLiveData;
        this.showTypeList = new MutableLiveData<>(Boolean.FALSE);
        MutableLiveData<String> mutableLiveData2 = new MutableLiveData<>(this.account);
        this.accountData = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>(this.phone);
        this.phoneData = mutableLiveData3;
        MutableLiveData<String> mutableLiveData4 = new MutableLiveData<>(this.name);
        this.nameData = mutableLiveData4;
        MutableLiveData<String> mutableLiveData5 = new MutableLiveData<>(this.email);
        this.emailData = mutableLiveData5;
        MutableLiveData<String> mutableLiveData6 = new MutableLiveData<>(this.cpf);
        this.cpfData = mutableLiveData6;
        final MediatorLiveData mediatorLiveData2 = new MediatorLiveData();
        final int i10 = 1;
        mediatorLiveData2.addSource(mutableLiveData2, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i10) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData2, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData2, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData2, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData2, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData2, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData2, this, str);
                }
            }
        }));
        final int i11 = 2;
        mediatorLiveData2.addSource(mutableLiveData3, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i11) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData2, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData2, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData2, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData2, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData2, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData2, this, str);
                }
            }
        }));
        final int i12 = 3;
        mediatorLiveData2.addSource(mutableLiveData4, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i12) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData2, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData2, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData2, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData2, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData2, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData2, this, str);
                }
            }
        }));
        final int i13 = 4;
        mediatorLiveData2.addSource(mutableLiveData5, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i13) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData2, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData2, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData2, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData2, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData2, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData2, this, str);
                }
            }
        }));
        final int i14 = 5;
        mediatorLiveData2.addSource(mutableLiveData6, new WithdrawModel$sam$androidx_lifecycle_Observer$0(new l() { // from class: com.example.shortsky.model.b
            @Override // W9.l
            public final Object invoke(Object obj) {
                String str = (String) obj;
                switch (i14) {
                    case 0:
                        return WithdrawModel.typeValueData$lambda$1$lambda$0(mediatorLiveData2, this, str);
                    case 1:
                        return WithdrawModel.isValid$lambda$7$lambda$2(mediatorLiveData2, this, str);
                    case 2:
                        return WithdrawModel.isValid$lambda$7$lambda$3(mediatorLiveData2, this, str);
                    case 3:
                        return WithdrawModel.isValid$lambda$7$lambda$4(mediatorLiveData2, this, str);
                    case 4:
                        return WithdrawModel.isValid$lambda$7$lambda$5(mediatorLiveData2, this, str);
                    default:
                        return WithdrawModel.isValid$lambda$7$lambda$6(mediatorLiveData2, this, str);
                }
            }
        }));
        this.isValid = mediatorLiveData2;
    }

    private final boolean checkState() {
        String value;
        String value2;
        String value3;
        String value4;
        String value5;
        boolean z3 = (this.showAccount && ((value5 = this.accountData.getValue()) == null || value5.length() == 0)) ? false : true;
        if (this.showPhone && ((value4 = this.phoneData.getValue()) == null || value4.length() == 0)) {
            z3 = false;
        }
        if (this.showName && ((value3 = this.nameData.getValue()) == null || value3.length() == 0)) {
            z3 = false;
        }
        if (this.showCpf && ((value2 = this.cpfData.getValue()) == null || value2.length() == 0)) {
            z3 = false;
        }
        if (this.showEmail && ((value = this.emailData.getValue()) == null || value.length() == 0)) {
            return false;
        }
        return z3;
    }

    public static /* synthetic */ WithdrawModel copy$default(WithdrawModel withdrawModel, String str, String str2, String str3, int i7, Object obj, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, int i9, Object obj2) {
        return withdrawModel.copy((i9 & 1) != 0 ? withdrawModel.platform : str, (i9 & 2) != 0 ? withdrawModel.txType : str2, (i9 & 4) != 0 ? withdrawModel.showPlatformName : str3, (i9 & 8) != 0 ? withdrawModel.id : i7, (i9 & 16) != 0 ? withdrawModel.icon : obj, (i9 & 32) != 0 ? withdrawModel.account : str4, (i9 & 64) != 0 ? withdrawModel.name : str5, (i9 & 128) != 0 ? withdrawModel.email : str6, (i9 & 256) != 0 ? withdrawModel.phone : str7, (i9 & 512) != 0 ? withdrawModel.address : str8, (i9 & 1024) != 0 ? withdrawModel.cpf : str9, (i9 & 2048) != 0 ? withdrawModel.type : str10, (i9 & 4096) != 0 ? withdrawModel.showAccount : z3, (i9 & 8192) != 0 ? withdrawModel.showPhone : z7, (i9 & 16384) != 0 ? withdrawModel.showName : z10, (i9 & 32768) != 0 ? withdrawModel.showEmail : z11, (i9 & 65536) != 0 ? withdrawModel.showCpf : z12, (i9 & 131072) != 0 ? withdrawModel.showType : z13);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A isValid$lambda$7$lambda$2(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(Boolean.valueOf(this$0.checkState()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A isValid$lambda$7$lambda$3(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(Boolean.valueOf(this$0.checkState()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A isValid$lambda$7$lambda$4(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(Boolean.valueOf(this$0.checkState()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A isValid$lambda$7$lambda$5(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(Boolean.valueOf(this$0.checkState()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A isValid$lambda$7$lambda$6(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(Boolean.valueOf(this$0.checkState()));
        return A.f4453a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final A typeValueData$lambda$1$lambda$0(MediatorLiveData this_apply, WithdrawModel this$0, String str) {
        Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this_apply.setValue(this$0.typeMap.get(str));
        return A.f4453a;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPlatform() {
        return this.platform;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getAddress() {
        return this.address;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getCpf() {
        return this.cpf;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final boolean getShowAccount() {
        return this.showAccount;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final boolean getShowPhone() {
        return this.showPhone;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final boolean getShowName() {
        return this.showName;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getShowEmail() {
        return this.showEmail;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final boolean getShowCpf() {
        return this.showCpf;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final boolean getShowType() {
        return this.showType;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getTxType() {
        return this.txType;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getShowPlatformName() {
        return this.showPlatformName;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Object getIcon() {
        return this.icon;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getAccount() {
        return this.account;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getEmail() {
        return this.email;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getPhone() {
        return this.phone;
    }

    public final WithdrawModel copy(String platform, String txType, String showPlatformName, int id, Object icon, String account, String name, String email, String phone, String address, String cpf, String type, boolean showAccount, boolean showPhone, boolean showName, boolean showEmail, boolean showCpf, boolean showType) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        Intrinsics.checkNotNullParameter(txType, "txType");
        Intrinsics.checkNotNullParameter(showPlatformName, "showPlatformName");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(account, "account");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(phone, "phone");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(cpf, "cpf");
        Intrinsics.checkNotNullParameter(type, "type");
        return new WithdrawModel(platform, txType, showPlatformName, id, icon, account, name, email, phone, address, cpf, type, showAccount, showPhone, showName, showEmail, showCpf, showType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WithdrawModel)) {
            return false;
        }
        WithdrawModel withdrawModel = (WithdrawModel) other;
        return Intrinsics.areEqual(this.platform, withdrawModel.platform) && Intrinsics.areEqual(this.txType, withdrawModel.txType) && Intrinsics.areEqual(this.showPlatformName, withdrawModel.showPlatformName) && this.id == withdrawModel.id && Intrinsics.areEqual(this.icon, withdrawModel.icon) && Intrinsics.areEqual(this.account, withdrawModel.account) && Intrinsics.areEqual(this.name, withdrawModel.name) && Intrinsics.areEqual(this.email, withdrawModel.email) && Intrinsics.areEqual(this.phone, withdrawModel.phone) && Intrinsics.areEqual(this.address, withdrawModel.address) && Intrinsics.areEqual(this.cpf, withdrawModel.cpf) && Intrinsics.areEqual(this.type, withdrawModel.type) && this.showAccount == withdrawModel.showAccount && this.showPhone == withdrawModel.showPhone && this.showName == withdrawModel.showName && this.showEmail == withdrawModel.showEmail && this.showCpf == withdrawModel.showCpf && this.showType == withdrawModel.showType;
    }

    public final String getAccount() {
        return this.account;
    }

    public final MutableLiveData<String> getAccountData() {
        return this.accountData;
    }

    public final String getAccountHint() {
        return com.example.shortsky.common.language.e.b("account_name", this.showPlatformName);
    }

    public final String getAddress() {
        return this.address;
    }

    public final String getConfirmCpf() {
        return com.mbridge.msdk.video.bt.component.e.g(this.cpfData.getValue(), "CPF/CNPJ:");
    }

    public final String getConfirmName() {
        return com.example.shortsky.common.language.e.a("name") + ":" + ((Object) this.nameData.getValue());
    }

    public final String getConfirmType() {
        return com.example.shortsky.common.language.e.a("account_binding_type") + ":" + ((Object) this.typeMap.get(this.typeData.getValue()));
    }

    public final String getCpf() {
        return this.cpf;
    }

    public final MutableLiveData<String> getCpfData() {
        return this.cpfData;
    }

    public final String getEmail() {
        return this.email;
    }

    public final MutableLiveData<String> getEmailData() {
        return this.emailData;
    }

    public final Object getIcon() {
        return this.icon;
    }

    public final int getId() {
        return this.id;
    }

    public final String getName() {
        return this.name;
    }

    public final MutableLiveData<String> getNameData() {
        return this.nameData;
    }

    public final String getPhone() {
        return this.phone;
    }

    public final MutableLiveData<String> getPhoneData() {
        return this.phoneData;
    }

    public final String getPlatform() {
        return this.platform;
    }

    public final boolean getShowAccount() {
        return this.showAccount;
    }

    public final boolean getShowCpf() {
        return this.showCpf;
    }

    public final boolean getShowEmail() {
        return this.showEmail;
    }

    public final boolean getShowName() {
        return this.showName;
    }

    public final boolean getShowPhone() {
        return this.showPhone;
    }

    public final String getShowPlatformName() {
        return this.showPlatformName;
    }

    public final boolean getShowType() {
        return this.showType;
    }

    public final MutableLiveData<Boolean> getShowTypeList() {
        return this.showTypeList;
    }

    public final String getTips() {
        return com.example.shortsky.common.language.e.b("card_confirm2", this.showPlatformName);
    }

    public final String getTitle() {
        return com.example.shortsky.common.language.e.b("card_name2", this.showPlatformName);
    }

    public final String getTxType() {
        return this.txType;
    }

    public final String getType() {
        return this.type;
    }

    public final MutableLiveData<String> getTypeData() {
        return this.typeData;
    }

    public final Map<String, String> getTypeMap() {
        return this.typeMap;
    }

    public final LiveData<String> getTypeValueData() {
        return this.typeValueData;
    }

    public int hashCode() {
        return Boolean.hashCode(this.showType) + com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(com.mbridge.msdk.video.bt.component.e.b(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f(AbstractC3879d.f((this.icon.hashCode() + com.mbridge.msdk.video.bt.component.e.a(this.id, AbstractC3879d.f(AbstractC3879d.f(this.platform.hashCode() * 31, 31, this.txType), 31, this.showPlatformName), 31)) * 31, 31, this.account), 31, this.name), 31, this.email), 31, this.phone), 31, this.address), 31, this.cpf), 31, this.type), 31, this.showAccount), 31, this.showPhone), 31, this.showName), 31, this.showEmail), 31, this.showCpf);
    }

    public final LiveData<Boolean> isValid() {
        return this.isValid;
    }

    public final void setAccount(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.account = str;
    }

    public final void setAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.address = str;
    }

    public final void setCpf(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cpf = str;
    }

    public final void setEmail(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.email = str;
    }

    public final void setIcon(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<set-?>");
        this.icon = obj;
    }

    public final void setId(int i7) {
        this.id = i7;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setPhone(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.phone = str;
    }

    public final void setPlatform(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.platform = str;
    }

    public final void setShowAccount(boolean z3) {
        this.showAccount = z3;
    }

    public final void setShowCpf(boolean z3) {
        this.showCpf = z3;
    }

    public final void setShowEmail(boolean z3) {
        this.showEmail = z3;
    }

    public final void setShowName(boolean z3) {
        this.showName = z3;
    }

    public final void setShowPhone(boolean z3) {
        this.showPhone = z3;
    }

    public final void setShowPlatformName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.showPlatformName = str;
    }

    public final void setShowType(boolean z3) {
        this.showType = z3;
    }

    public final void setTxType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.txType = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public String toString() {
        String str = this.platform;
        String str2 = this.txType;
        String str3 = this.showPlatformName;
        int i7 = this.id;
        Object obj = this.icon;
        String str4 = this.account;
        String str5 = this.name;
        String str6 = this.email;
        String str7 = this.phone;
        String str8 = this.address;
        String str9 = this.cpf;
        String str10 = this.type;
        boolean z3 = this.showAccount;
        boolean z7 = this.showPhone;
        boolean z10 = this.showName;
        boolean z11 = this.showEmail;
        boolean z12 = this.showCpf;
        boolean z13 = this.showType;
        StringBuilder sbQ = Z1.a.q("WithdrawModel(platform=", str, ", txType=", str2, ", showPlatformName=");
        AbstractC3879d.u(i7, str3, ", id=", ", icon=", sbQ);
        sbQ.append(obj);
        sbQ.append(", account=");
        sbQ.append(str4);
        sbQ.append(", name=");
        AbstractC3879d.w(sbQ, str5, ", email=", str6, ", phone=");
        AbstractC3879d.w(sbQ, str7, ", address=", str8, ", cpf=");
        AbstractC3879d.w(sbQ, str9, ", type=", str10, ", showAccount=");
        sbQ.append(z3);
        sbQ.append(", showPhone=");
        sbQ.append(z7);
        sbQ.append(", showName=");
        sbQ.append(z10);
        sbQ.append(", showEmail=");
        sbQ.append(z11);
        sbQ.append(", showCpf=");
        sbQ.append(z12);
        sbQ.append(", showType=");
        sbQ.append(z13);
        sbQ.append(")");
        return sbQ.toString();
    }

    public /* synthetic */ WithdrawModel(String str, String str2, String str3, int i7, Object obj, String str4, String str5, String str6, String str7, String str8, String str9, String str10, boolean z3, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i9 & 8) != 0 ? 0 : i7, (i9 & 16) != 0 ? "" : obj, (i9 & 32) != 0 ? "" : str4, (i9 & 64) != 0 ? "" : str5, (i9 & 128) != 0 ? "" : str6, (i9 & 256) != 0 ? "" : str7, (i9 & 512) != 0 ? "" : str8, (i9 & 1024) != 0 ? "" : str9, (i9 & 2048) != 0 ? "email" : str10, (i9 & 4096) != 0 ? false : z3, (i9 & 8192) != 0 ? false : z7, (i9 & 16384) != 0 ? false : z10, (32768 & i9) != 0 ? false : z11, (65536 & i9) != 0 ? false : z12, (i9 & 131072) != 0 ? false : z13);
    }
}
