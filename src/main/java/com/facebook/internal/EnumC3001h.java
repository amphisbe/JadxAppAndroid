package com.facebook.internal;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.internal.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public enum EnumC3001h {
    Login(0),
    /* JADX INFO: Fake field, exist only in values array */
    Share(1),
    /* JADX INFO: Fake field, exist only in values array */
    Message(2),
    /* JADX INFO: Fake field, exist only in values array */
    Like(3),
    /* JADX INFO: Fake field, exist only in values array */
    GameRequest(4),
    /* JADX INFO: Fake field, exist only in values array */
    AppGroupCreate(5),
    /* JADX INFO: Fake field, exist only in values array */
    AppGroupJoin(6),
    /* JADX INFO: Fake field, exist only in values array */
    AppInvite(7),
    /* JADX INFO: Fake field, exist only in values array */
    DeviceShare(8),
    /* JADX INFO: Fake field, exist only in values array */
    GamingFriendFinder(9),
    /* JADX INFO: Fake field, exist only in values array */
    GamingGroupIntegration(10),
    /* JADX INFO: Fake field, exist only in values array */
    Referral(11),
    /* JADX INFO: Fake field, exist only in values array */
    GamingContextCreate(12),
    /* JADX INFO: Fake field, exist only in values array */
    GamingContextSwitch(13),
    /* JADX INFO: Fake field, exist only in values array */
    GamingContextChoose(14),
    /* JADX INFO: Fake field, exist only in values array */
    TournamentShareDialog(15),
    /* JADX INFO: Fake field, exist only in values array */
    TournamentJoinDialog(16);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f19687a;

    EnumC3001h(int i7) {
        this.f19687a = i7;
    }

    /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
    public static EnumC3001h[] valuesCustom() {
        return (EnumC3001h[]) Arrays.copyOf(values(), 17);
    }

    public final int a() {
        com.facebook.v vVar = com.facebook.v.f19952a;
        AbstractC3003j.l();
        return com.facebook.v.f19960i + this.f19687a;
    }
}
