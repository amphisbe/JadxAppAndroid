package com.example.shortsky;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import b4.A0;
import b4.A1;
import b4.A2;
import b4.A3;
import b4.B0;
import b4.B1;
import b4.C0849A;
import b4.C0850B;
import b4.C0852D;
import b4.C0854F;
import b4.C0855G;
import b4.C0857I;
import b4.C0859K;
import b4.C0861M;
import b4.C0862a;
import b4.C0863a0;
import b4.C0864a1;
import b4.C0866a3;
import b4.C0870b2;
import b4.C0872c;
import b4.C0873c0;
import b4.C0874c1;
import b4.C0876c3;
import b4.C0880d2;
import b4.C0882e;
import b4.C0883e0;
import b4.C0884e1;
import b4.C0886e3;
import b4.C0889f1;
import b4.C0890f2;
import b4.C0892g;
import b4.C0893g0;
import b4.C0896g3;
import b4.C0899h1;
import b4.C0900h2;
import b4.C0901i;
import b4.C0902i0;
import b4.C0905j;
import b4.C0907j1;
import b4.C0908j2;
import b4.C0910k0;
import b4.C0913l;
import b4.C0915l1;
import b4.C0916l2;
import b4.C0917m;
import b4.C0918m0;
import b4.C0919m1;
import b4.C0920m2;
import b4.C0922n0;
import b4.C0923n1;
import b4.C0925o;
import b4.C0927o1;
import b4.C0928o2;
import b4.C0929p;
import b4.C0930p0;
import b4.C0935q1;
import b4.C0936q2;
import b4.C0937r0;
import b4.C0941s0;
import b4.C0942s1;
import b4.C0943s2;
import b4.C0944t;
import b4.C0949u0;
import b4.C0950u1;
import b4.C0951u2;
import b4.C0952v;
import b4.C0957w0;
import b4.C0958w1;
import b4.C0959w2;
import b4.C0960x;
import b4.C0965y0;
import b4.C0966y1;
import b4.C0967y2;
import b4.C0968z;
import b4.C2;
import b4.D0;
import b4.D1;
import b4.E1;
import b4.E2;
import b4.E3;
import b4.F0;
import b4.G1;
import b4.G2;
import b4.G3;
import b4.H0;
import b4.I1;
import b4.I2;
import b4.J0;
import b4.J1;
import b4.K2;
import b4.L0;
import b4.L1;
import b4.L2;
import b4.N0;
import b4.N1;
import b4.N2;
import b4.O;
import b4.P0;
import b4.P1;
import b4.P2;
import b4.Q;
import b4.Q0;
import b4.R1;
import b4.R2;
import b4.S0;
import b4.S2;
import b4.T;
import b4.T0;
import b4.T1;
import b4.U2;
import b4.V;
import b4.V0;
import b4.V1;
import b4.W0;
import b4.W2;
import b4.X;
import b4.X1;
import b4.Y0;
import b4.Y2;
import b4.Z;
import b4.Z1;
import b4.Z2;
import b4.i3;
import b4.k3;
import b4.l3;
import b4.m3;
import b4.o3;
import b4.q3;
import b4.r;
import b4.s3;
import b4.u3;
import b4.w3;
import b4.y3;
import com.drake.brv.PageRefreshLayout;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import com.hjq.shape.layout.ShapeRecyclerView;
import com.hjq.shape.view.ShapeTextView;
import com.maggie.stroketextviewlibrary.StrokeTextView;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import h0.AbstractC3564c;
import h0.AbstractC3574m;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.MagicIndicator;

/* JADX INFO: loaded from: classes2.dex */
public class DataBinderMapperImpl extends AbstractC3564c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f19203a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(175);
        f19203a = sparseIntArray;
        sparseIntArray.put(R.layout.account_cancel_activity, 1);
        sparseIntArray.put(R.layout.account_login_dialog, 2);
        sparseIntArray.put(R.layout.account_manage_activity, 3);
        sparseIntArray.put(R.layout.ad_tip_dialog, 4);
        sparseIntArray.put(R.layout.ali_drama_fragment, 5);
        sparseIntArray.put(R.layout.ali_drama_list_fragment, 6);
        sparseIntArray.put(R.layout.anthology_dialog, 7);
        sparseIntArray.put(R.layout.anthology_index_item, 8);
        sparseIntArray.put(R.layout.anthology_page, 9);
        sparseIntArray.put(R.layout.anthology_section_item, 10);
        sparseIntArray.put(R.layout.app_activity_dialog, 11);
        sparseIntArray.put(R.layout.app_upgrade_dialog, 12);
        sparseIntArray.put(R.layout.bottom_tab_item, 13);
        sparseIntArray.put(R.layout.buy_vip_activity, 14);
        sparseIntArray.put(R.layout.buy_vip_dialog, 15);
        sparseIntArray.put(R.layout.buy_vip_dialog_item, 16);
        sparseIntArray.put(R.layout.buy_vip_item, 17);
        sparseIntArray.put(R.layout.classify_activity, 18);
        sparseIntArray.put(R.layout.classify_select_dialog, 19);
        sparseIntArray.put(R.layout.classify_tab_item, 20);
        sparseIntArray.put(R.layout.classify_video_item, 21);
        sparseIntArray.put(R.layout.coin_detail_activity, 22);
        sparseIntArray.put(R.layout.coin_record_fragment, 23);
        sparseIntArray.put(R.layout.coin_record_item, 24);
        sparseIntArray.put(R.layout.coins_unlock_dialog, 25);
        sparseIntArray.put(R.layout.common_loading_dialog, 26);
        sparseIntArray.put(R.layout.custom_coins_rewards_view, 27);
        sparseIntArray.put(R.layout.dialog_state_page_error, 28);
        sparseIntArray.put(R.layout.download_ad_dialog, 29);
        sparseIntArray.put(R.layout.drama_play_activity, 30);
        sparseIntArray.put(R.layout.drama_play_fragment, 31);
        sparseIntArray.put(R.layout.dy_loading_dialog, 32);
        sparseIntArray.put(R.layout.email_bind_dialog, 33);
        sparseIntArray.put(R.layout.evaluation_dialog, 34);
        sparseIntArray.put(R.layout.evaluation_star_item, 35);
        sparseIntArray.put(R.layout.exchange_record_fragment, 36);
        sparseIntArray.put(R.layout.feedback_details_activity, 37);
        sparseIntArray.put(R.layout.feedback_details_image_item, 38);
        sparseIntArray.put(R.layout.feedback_details_item, 39);
        sparseIntArray.put(R.layout.feedback_history_activity, 40);
        sparseIntArray.put(R.layout.feedback_history_item, 41);
        sparseIntArray.put(R.layout.fire_fly_h5_activity, 42);
        sparseIntArray.put(R.layout.gift_card_activity, 43);
        sparseIntArray.put(R.layout.gift_card_banner_item, 44);
        sparseIntArray.put(R.layout.gift_card_detail_activity, 45);
        sparseIntArray.put(R.layout.gift_card_email_dialog, 46);
        sparseIntArray.put(R.layout.gift_card_rv_item, 47);
        sparseIntArray.put(R.layout.gift_my_item, 48);
        sparseIntArray.put(R.layout.gift_my_item1, 49);
        sparseIntArray.put(R.layout.gift_my_item2, 50);
        sparseIntArray.put(R.layout.h5_activity, 51);
        sparseIntArray.put(R.layout.hd_activity, 52);
        sparseIntArray.put(R.layout.hd_no_finish_dialog, 53);
        sparseIntArray.put(R.layout.help_center_activity, 54);
        sparseIntArray.put(R.layout.help_content_activity, 55);
        sparseIntArray.put(R.layout.help_content_item, 56);
        sparseIntArray.put(R.layout.help_title_item, 57);
        sparseIntArray.put(R.layout.home_banner_item, 58);
        sparseIntArray.put(R.layout.home_fragment, 59);
        sparseIntArray.put(R.layout.home_list_module_title, 60);
        sparseIntArray.put(R.layout.home_new_item, 61);
        sparseIntArray.put(R.layout.home_right_banner, 62);
        sparseIntArray.put(R.layout.home_right_item, 63);
        sparseIntArray.put(R.layout.home_style1_module, 64);
        sparseIntArray.put(R.layout.home_video_item, 65);
        sparseIntArray.put(R.layout.invitation_code_dialog, 66);
        sparseIntArray.put(R.layout.invitation_record_dialog, 67);
        sparseIntArray.put(R.layout.invitation_record_item, 68);
        sparseIntArray.put(R.layout.invite_extra_rewards_dialog, 69);
        sparseIntArray.put(R.layout.invite_extra_rewards_item, 70);
        sparseIntArray.put(R.layout.invite_friends_activity, 71);
        sparseIntArray.put(R.layout.invite_friends_fragment, 72);
        sparseIntArray.put(R.layout.invite_friends_kol_fragment, 73);
        sparseIntArray.put(R.layout.invite_friends_or_kol_fragment, 74);
        sparseIntArray.put(R.layout.invite_kol_subsidies_item, 75);
        sparseIntArray.put(R.layout.invite_rule_item, 76);
        sparseIntArray.put(R.layout.invite_rule_tips_dialog, 77);
        sparseIntArray.put(R.layout.invite_rule_tips_kol_dialog, 78);
        sparseIntArray.put(R.layout.kol_subsidies_active_dialog, 79);
        sparseIntArray.put(R.layout.kol_subsidies_no_active_dialog, 80);
        sparseIntArray.put(R.layout.language_activity, 81);
        sparseIntArray.put(R.layout.launch_activity, 82);
        sparseIntArray.put(R.layout.linear_my_item, 83);
        sparseIntArray.put(R.layout.linear_my_item2, 84);
        sparseIntArray.put(R.layout.login_activity, 85);
        sparseIntArray.put(R.layout.main_activity, 86);
        sparseIntArray.put(R.layout.mine_fragment, 87);
        sparseIntArray.put(R.layout.mine_gift_card_item, 88);
        sparseIntArray.put(R.layout.mine_history_item, 89);
        sparseIntArray.put(R.layout.newcomer_reward_dialog, 90);
        sparseIntArray.put(R.layout.newcomer_reward_get_dialog, 91);
        sparseIntArray.put(R.layout.play_list_activity, 92);
        sparseIntArray.put(R.layout.play_list_fragment, 93);
        sparseIntArray.put(R.layout.play_options_item, 94);
        sparseIntArray.put(R.layout.play_setting_dialog, 95);
        sparseIntArray.put(R.layout.play_share_dialog, 96);
        sparseIntArray.put(R.layout.player_overlay, 97);
        sparseIntArray.put(R.layout.player_overlay_2, 98);
        sparseIntArray.put(R.layout.point_info_activity, 99);
        sparseIntArray.put(R.layout.point_info_dialog, 100);
        sparseIntArray.put(R.layout.point_info_item, 101);
        sparseIntArray.put(R.layout.point_info_plus_dialog, 102);
        sparseIntArray.put(R.layout.point_race_activity, 103);
        sparseIntArray.put(R.layout.point_race_rank_item, 104);
        sparseIntArray.put(R.layout.point_race_reward_dialog, 105);
        sparseIntArray.put(R.layout.point_race_task_item, 106);
        sparseIntArray.put(R.layout.point_reward_append_dialog, 107);
        sparseIntArray.put(R.layout.point_reward_dialog, 108);
        sparseIntArray.put(R.layout.point_rule_activity, 109);
        sparseIntArray.put(R.layout.point_rule_item, 110);
        sparseIntArray.put(R.layout.point_task_activity, 111);
        sparseIntArray.put(R.layout.point_task_item, 112);
        sparseIntArray.put(R.layout.point_task_reward_dialog, 113);
        sparseIntArray.put(R.layout.recommended_fragment, 114);
        sparseIntArray.put(R.layout.redeem_record_item, 115);
        sparseIntArray.put(R.layout.reward_activity, 116);
        sparseIntArray.put(R.layout.reward_banner_item, 117);
        sparseIntArray.put(R.layout.reward_box_dialog, 118);
        sparseIntArray.put(R.layout.reward_box_opened_dialog, 119);
        sparseIntArray.put(R.layout.reward_box_task_item, 120);
        sparseIntArray.put(R.layout.reward_dialog, 121);
        sparseIntArray.put(R.layout.reward_task_watch_item_sub, 122);
        sparseIntArray.put(R.layout.reward_task_watch_item_sub_finish, 123);
        sparseIntArray.put(R.layout.reward_task_watch_item_sub_get, 124);
        sparseIntArray.put(R.layout.reward_task_watch_item_sub_start, 125);
        sparseIntArray.put(R.layout.rewards_fragment, 126);
        sparseIntArray.put(R.layout.rewards_invite_activity, 127);
        sparseIntArray.put(R.layout.rewards_invite_fragment, 128);
        sparseIntArray.put(R.layout.rewards_sign_item, 129);
        sparseIntArray.put(R.layout.rewards_task_item, 130);
        sparseIntArray.put(R.layout.rewards_task_type_item, 131);
        sparseIntArray.put(R.layout.rewards_task_watch_item, 132);
        sparseIntArray.put(R.layout.search_activity, 133);
        sparseIntArray.put(R.layout.search_history_item, 134);
        sparseIntArray.put(R.layout.search_recommended_item, 135);
        sparseIntArray.put(R.layout.search_video_item, 136);
        sparseIntArray.put(R.layout.setting_language_item, 137);
        sparseIntArray.put(R.layout.settings_activity, 138);
        sparseIntArray.put(R.layout.share_dialog, 139);
        sparseIntArray.put(R.layout.sign_dialog, 140);
        sparseIntArray.put(R.layout.sign_dialog_rv_item_1, 141);
        sparseIntArray.put(R.layout.sign_dialog_rv_item_2, 142);
        sparseIntArray.put(R.layout.sign_view, 143);
        sparseIntArray.put(R.layout.state_page_empty_1, 144);
        sparseIntArray.put(R.layout.state_page_error, 145);
        sparseIntArray.put(R.layout.state_page_error_1, 146);
        sparseIntArray.put(R.layout.submit_feedback_activity, 147);
        sparseIntArray.put(R.layout.submit_feedback_img_item, 148);
        sparseIntArray.put(R.layout.subtitle_textview, 149);
        sparseIntArray.put(R.layout.task_click_dialog, 150);
        sparseIntArray.put(R.layout.test_activity, 151);
        sparseIntArray.put(R.layout.test_item, 152);
        sparseIntArray.put(R.layout.tips_dialog, 153);
        sparseIntArray.put(R.layout.tips_dialog2, 154);
        sparseIntArray.put(R.layout.tips_dialog3, 155);
        sparseIntArray.put(R.layout.tips_no_title_dialog, 156);
        sparseIntArray.put(R.layout.top_tab_item, 157);
        sparseIntArray.put(R.layout.update_pangle_dialog, 158);
        sparseIntArray.put(R.layout.video_collect_ad_item, 159);
        sparseIntArray.put(R.layout.video_collect_add_item, 160);
        sparseIntArray.put(R.layout.video_collect_fragment, 161);
        sparseIntArray.put(R.layout.video_collect_item, 162);
        sparseIntArray.put(R.layout.video_collect_recommend, 163);
        sparseIntArray.put(R.layout.video_collect_recommend_item, 164);
        sparseIntArray.put(R.layout.video_history_fragment, 165);
        sparseIntArray.put(R.layout.video_history_item, 166);
        sparseIntArray.put(R.layout.vip_state_activity, 167);
        sparseIntArray.put(R.layout.winning_record_dialog, IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION);
        sparseIntArray.put(R.layout.winning_record_item, 169);
        sparseIntArray.put(R.layout.withdraw_activity, 170);
        sparseIntArray.put(R.layout.withdraw_dialog, 171);
        sparseIntArray.put(R.layout.withdraw_double_confirm_dialog, 172);
        sparseIntArray.put(R.layout.withdraw_item, 173);
        sparseIntArray.put(R.layout.withdraw_type_item, 174);
        sparseIntArray.put(R.layout.withdraw_type_item_2, 175);
    }

    public static AbstractC3574m e(View view, int i7, Object obj) {
        switch (i7) {
            case 1:
                if ("layout/account_cancel_activity_0".equals(obj)) {
                    return new C0862a(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for account_cancel_activity is invalid. Received: "));
            case 2:
                if ("layout/account_login_dialog_0".equals(obj)) {
                    return new C0872c(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for account_login_dialog is invalid. Received: "));
            case 3:
                if ("layout/account_manage_activity_0".equals(obj)) {
                    return new C0882e(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for account_manage_activity is invalid. Received: "));
            case 4:
                if ("layout/ad_tip_dialog_0".equals(obj)) {
                    return new C0892g(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for ad_tip_dialog is invalid. Received: "));
            case 5:
                if ("layout/ali_drama_fragment_0".equals(obj)) {
                    return new C0901i(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for ali_drama_fragment is invalid. Received: "));
            case 6:
                if ("layout/ali_drama_list_fragment_0".equals(obj)) {
                    return new C0905j(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for ali_drama_list_fragment is invalid. Received: "));
            case 7:
                if ("layout/anthology_dialog_0".equals(obj)) {
                    return new C0913l(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for anthology_dialog is invalid. Received: "));
            case 8:
                if ("layout/anthology_index_item_0".equals(obj)) {
                    return new C0917m(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for anthology_index_item is invalid. Received: "));
            case 9:
                if ("layout/anthology_page_0".equals(obj)) {
                    return new C0925o(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for anthology_page is invalid. Received: "));
            case 10:
                if ("layout/anthology_section_item_0".equals(obj)) {
                    return new C0929p(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for anthology_section_item is invalid. Received: "));
            case 11:
                if ("layout/app_activity_dialog_0".equals(obj)) {
                    return new r(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for app_activity_dialog is invalid. Received: "));
            case 12:
                if ("layout/app_upgrade_dialog_0".equals(obj)) {
                    return new C0944t(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for app_upgrade_dialog is invalid. Received: "));
            case 13:
                if ("layout/bottom_tab_item_0".equals(obj)) {
                    return new C0952v(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for bottom_tab_item is invalid. Received: "));
            case 14:
                if ("layout/buy_vip_activity_0".equals(obj)) {
                    return new C0960x(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for buy_vip_activity is invalid. Received: "));
            case 15:
                if ("layout/buy_vip_dialog_0".equals(obj)) {
                    return new C0968z(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for buy_vip_dialog is invalid. Received: "));
            case 16:
                if ("layout/buy_vip_dialog_item_0".equals(obj)) {
                    return new C0849A(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for buy_vip_dialog_item is invalid. Received: "));
            case 17:
                if ("layout/buy_vip_item_0".equals(obj)) {
                    return new C0850B(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for buy_vip_item is invalid. Received: "));
            case 18:
                if ("layout/classify_activity_0".equals(obj)) {
                    return new C0852D(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for classify_activity is invalid. Received: "));
            case 19:
                if ("layout/classify_select_dialog_0".equals(obj)) {
                    return new C0854F(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for classify_select_dialog is invalid. Received: "));
            case 20:
                if ("layout/classify_tab_item_0".equals(obj)) {
                    return new C0917m(1, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for classify_tab_item is invalid. Received: "));
            case 21:
                if ("layout/classify_video_item_0".equals(obj)) {
                    return new C0855G(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for classify_video_item is invalid. Received: "));
            case 22:
                if ("layout/coin_detail_activity_0".equals(obj)) {
                    return new C0857I(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for coin_detail_activity is invalid. Received: "));
            case 23:
                if ("layout/coin_record_fragment_0".equals(obj)) {
                    return new C0859K(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for coin_record_fragment is invalid. Received: "));
            case 24:
                if ("layout/coin_record_item_0".equals(obj)) {
                    return new C0917m(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for coin_record_item is invalid. Received: "));
            case 25:
                if ("layout/coins_unlock_dialog_0".equals(obj)) {
                    return new C0861M(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for coins_unlock_dialog is invalid. Received: "));
            case 26:
                if ("layout/common_loading_dialog_0".equals(obj)) {
                    return new O(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for common_loading_dialog is invalid. Received: "));
            case 27:
                if ("layout/custom_coins_rewards_view_0".equals(obj)) {
                    return new Q(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for custom_coins_rewards_view is invalid. Received: "));
            case 28:
                if ("layout/dialog_state_page_error_0".equals(obj)) {
                    return new T(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for dialog_state_page_error is invalid. Received: "));
            case 29:
                if ("layout/download_ad_dialog_0".equals(obj)) {
                    return new V(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for download_ad_dialog is invalid. Received: "));
            case 30:
                if ("layout/drama_play_activity_0".equals(obj)) {
                    return new X(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for drama_play_activity is invalid. Received: "));
            case 31:
                if ("layout/drama_play_fragment_0".equals(obj)) {
                    return new Z(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for drama_play_fragment is invalid. Received: "));
            case 32:
                if ("layout/dy_loading_dialog_0".equals(obj)) {
                    return new C0863a0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for dy_loading_dialog is invalid. Received: "));
            case 33:
                if ("layout/email_bind_dialog_0".equals(obj)) {
                    return new C0873c0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for email_bind_dialog is invalid. Received: "));
            case 34:
                if ("layout/evaluation_dialog_0".equals(obj)) {
                    return new C0883e0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for evaluation_dialog is invalid. Received: "));
            case 35:
                if (!"layout/evaluation_star_item_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for evaluation_star_item is invalid. Received: "));
                }
                C0929p c0929p = new C0929p(view, (View) AbstractC3574m.f(view, 1, null)[0], 1);
                c0929p.f11465s = -1L;
                ((View) c0929p.f11466t).setTag(null);
                c0929p.v(view);
                synchronized (c0929p) {
                    c0929p.f11465s = 2L;
                    break;
                }
                c0929p.i();
                return c0929p;
            case 36:
                if (!"layout/exchange_record_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for exchange_record_fragment is invalid. Received: "));
                }
                Object[] objArrF = AbstractC3574m.f(view, 2, C0893g0.f11238v);
                C0893g0 c0893g0 = new C0893g0(view, (PageRefreshLayout) objArrF[0], (RecyclerView) objArrF[1]);
                c0893g0.f11239u = -1L;
                c0893g0.f11221r.setTag(null);
                c0893g0.v(view);
                synchronized (c0893g0) {
                    c0893g0.f11239u = 4L;
                    break;
                }
                c0893g0.i();
                return c0893g0;
            case 37:
                if ("layout/feedback_details_activity_0".equals(obj)) {
                    return new C0902i0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for feedback_details_activity is invalid. Received: "));
            case 38:
                if ("layout/feedback_details_image_item_0".equals(obj)) {
                    return new C0929p(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for feedback_details_image_item is invalid. Received: "));
            case 39:
                if ("layout/feedback_details_item_0".equals(obj)) {
                    return new C0910k0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for feedback_details_item is invalid. Received: "));
            case 40:
                if ("layout/feedback_history_activity_0".equals(obj)) {
                    return new C0918m0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for feedback_history_activity is invalid. Received: "));
            case 41:
                if ("layout/feedback_history_item_0".equals(obj)) {
                    return new C0922n0(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for feedback_history_item is invalid. Received: "));
            case 42:
                if ("layout/fire_fly_h5_activity_0".equals(obj)) {
                    return new C0930p0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for fire_fly_h5_activity is invalid. Received: "));
            case 43:
                if ("layout/gift_card_activity_0".equals(obj)) {
                    return new C0937r0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_card_activity is invalid. Received: "));
            case 44:
                if ("layout/gift_card_banner_item_0".equals(obj)) {
                    return new C0941s0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_card_banner_item is invalid. Received: "));
            case 45:
                if ("layout/gift_card_detail_activity_0".equals(obj)) {
                    return new C0949u0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_card_detail_activity is invalid. Received: "));
            case 46:
                if ("layout/gift_card_email_dialog_0".equals(obj)) {
                    return new C0957w0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_card_email_dialog is invalid. Received: "));
            case 47:
                if ("layout/gift_card_rv_item_0".equals(obj)) {
                    return new C0850B(1, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_card_rv_item is invalid. Received: "));
            case 48:
                if (!"layout/gift_my_item_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_my_item is invalid. Received: "));
                }
                Object[] objArrF2 = AbstractC3574m.f(view, 4, B0.f10595w);
                ImageView imageView = (ImageView) objArrF2[1];
                B0 b02 = new B0(view, imageView, (LinearLayout) objArrF2[0], (TextView) objArrF2[2]);
                b02.f10596v = -1L;
                ((ImageView) b02.f11670r).setTag(null);
                ((LinearLayout) b02.f11671s).setTag(null);
                b02.f11672t.setTag(null);
                b02.v(view);
                synchronized (b02) {
                    b02.f10596v = 2L;
                    break;
                }
                b02.i();
                return b02;
            case 49:
                if (!"layout/gift_my_item1_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_my_item1 is invalid. Received: "));
                }
                Object[] objArrF3 = AbstractC3574m.f(view, 4, C0965y0.f11695w);
                ImageView imageView2 = (ImageView) objArrF3[1];
                C0965y0 c0965y0 = new C0965y0(view, imageView2, (LinearLayout) objArrF3[0], (TextView) objArrF3[2]);
                c0965y0.f11696v = -1L;
                ((ImageView) c0965y0.f11670r).setTag(null);
                ((LinearLayout) c0965y0.f11671s).setTag(null);
                c0965y0.f11672t.setTag(null);
                c0965y0.v(view);
                synchronized (c0965y0) {
                    c0965y0.f11696v = 2L;
                    break;
                }
                c0965y0.i();
                return c0965y0;
            case 50:
                if ("layout/gift_my_item2_0".equals(obj)) {
                    return new A0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for gift_my_item2 is invalid. Received: "));
            default:
                return null;
        }
    }

    public static AbstractC3574m f(View view, int i7, Object obj) {
        switch (i7) {
            case 51:
                if ("layout/h5_activity_0".equals(obj)) {
                    return new D0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for h5_activity is invalid. Received: "));
            case 52:
                if ("layout/hd_activity_0".equals(obj)) {
                    return new F0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for hd_activity is invalid. Received: "));
            case 53:
                if ("layout/hd_no_finish_dialog_0".equals(obj)) {
                    return new H0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for hd_no_finish_dialog is invalid. Received: "));
            case 54:
                if ("layout/help_center_activity_0".equals(obj)) {
                    return new J0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for help_center_activity is invalid. Received: "));
            case 55:
                if ("layout/help_content_activity_0".equals(obj)) {
                    return new L0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for help_content_activity is invalid. Received: "));
            case 56:
                if ("layout/help_content_item_0".equals(obj)) {
                    return new N0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for help_content_item is invalid. Received: "));
            case 57:
                if ("layout/help_title_item_0".equals(obj)) {
                    return new P0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for help_title_item is invalid. Received: "));
            case 58:
                if ("layout/home_banner_item_0".equals(obj)) {
                    return new Q0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_banner_item is invalid. Received: "));
            case 59:
                if ("layout/home_fragment_0".equals(obj)) {
                    return new S0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_fragment is invalid. Received: "));
            case 60:
                if ("layout/home_list_module_title_0".equals(obj)) {
                    return new C0929p(3, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_list_module_title is invalid. Received: "));
            case 61:
                if ("layout/home_new_item_0".equals(obj)) {
                    return new T0(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_new_item is invalid. Received: "));
            case 62:
                if ("layout/home_right_banner_0".equals(obj)) {
                    return new V0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_right_banner is invalid. Received: "));
            case 63:
                if ("layout/home_right_item_0".equals(obj)) {
                    return new W0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_right_item is invalid. Received: "));
            case 64:
                if ("layout/home_style1_module_0".equals(obj)) {
                    return new Y0(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_style1_module is invalid. Received: "));
            case 65:
                if ("layout/home_video_item_0".equals(obj)) {
                    return new T0(1, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for home_video_item is invalid. Received: "));
            case 66:
                if ("layout/invitation_code_dialog_0".equals(obj)) {
                    return new C0864a1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invitation_code_dialog is invalid. Received: "));
            case 67:
                if ("layout/invitation_record_dialog_0".equals(obj)) {
                    return new C0874c1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invitation_record_dialog is invalid. Received: "));
            case 68:
                if ("layout/invitation_record_item_0".equals(obj)) {
                    return new C0855G(1, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invitation_record_item is invalid. Received: "));
            case 69:
                if ("layout/invite_extra_rewards_dialog_0".equals(obj)) {
                    return new C0884e1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_extra_rewards_dialog is invalid. Received: "));
            case 70:
                if ("layout/invite_extra_rewards_item_0".equals(obj)) {
                    return new C0850B(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_extra_rewards_item is invalid. Received: "));
            case 71:
                if ("layout/invite_friends_activity_0".equals(obj)) {
                    return new C0889f1(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_friends_activity is invalid. Received: "));
            case 72:
                if ("layout/invite_friends_fragment_0".equals(obj)) {
                    return new C0899h1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_friends_fragment is invalid. Received: "));
            case 73:
                if ("layout/invite_friends_kol_fragment_0".equals(obj)) {
                    return new C0907j1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_friends_kol_fragment is invalid. Received: "));
            case 74:
                if (!"layout/invite_friends_or_kol_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_friends_or_kol_fragment is invalid. Received: "));
                }
                Object[] objArrF = AbstractC3574m.f(view, 3, C0915l1.f11396v);
                C0915l1 c0915l1 = new C0915l1(view, (FrameLayout) objArrF[1], (LinearLayout) objArrF[2], (StateLayout) objArrF[0]);
                c0915l1.f11397u = -1L;
                c0915l1.f11383t.setTag(null);
                c0915l1.v(view);
                synchronized (c0915l1) {
                    c0915l1.f11397u = 1L;
                    break;
                }
                c0915l1.i();
                return c0915l1;
            case 75:
                if ("layout/invite_kol_subsidies_item_0".equals(obj)) {
                    return new C0850B(3, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_kol_subsidies_item is invalid. Received: "));
            case 76:
                if ("layout/invite_rule_item_0".equals(obj)) {
                    return new C0919m1(0, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_rule_item is invalid. Received: "));
            case 77:
                if ("layout/invite_rule_tips_dialog_0".equals(obj)) {
                    return new C0923n1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_rule_tips_dialog is invalid. Received: "));
            case 78:
                if ("layout/invite_rule_tips_kol_dialog_0".equals(obj)) {
                    return new C0927o1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for invite_rule_tips_kol_dialog is invalid. Received: "));
            case 79:
                if ("layout/kol_subsidies_active_dialog_0".equals(obj)) {
                    return new C0935q1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for kol_subsidies_active_dialog is invalid. Received: "));
            case 80:
                if ("layout/kol_subsidies_no_active_dialog_0".equals(obj)) {
                    return new C0942s1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for kol_subsidies_no_active_dialog is invalid. Received: "));
            case 81:
                if ("layout/language_activity_0".equals(obj)) {
                    return new C0950u1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for language_activity is invalid. Received: "));
            case 82:
                if ("layout/launch_activity_0".equals(obj)) {
                    return new C0929p(4, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for launch_activity is invalid. Received: "));
            case 83:
                if (!"layout/linear_my_item_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for linear_my_item is invalid. Received: "));
                }
                Object[] objArrF2 = AbstractC3574m.f(view, 4, null);
                C0922n0 c0922n0 = new C0922n0(view, (ImageView) objArrF2[3], (ImageView) objArrF2[1], (LinearLayout) objArrF2[0], (TextView) objArrF2[2]);
                c0922n0.f11428u = -1L;
                ((ImageView) c0922n0.f11429v).setTag(null);
                ((ImageView) c0922n0.f11430w).setTag(null);
                c0922n0.f11426s.setTag(null);
                c0922n0.f11427t.setTag(null);
                c0922n0.v(view);
                synchronized (c0922n0) {
                    c0922n0.f11428u = 2L;
                    break;
                }
                c0922n0.i();
                return c0922n0;
            case 84:
                if ("layout/linear_my_item2_0".equals(obj)) {
                    return new C0855G(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for linear_my_item2 is invalid. Received: "));
            case 85:
                if ("layout/login_activity_0".equals(obj)) {
                    return new C0958w1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for login_activity is invalid. Received: "));
            case 86:
                if (!"layout/main_activity_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for main_activity is invalid. Received: "));
                }
                Object[] objArrF3 = AbstractC3574m.f(view, 4, C0966y1.f11697w);
                C0966y1 c0966y1 = new C0966y1(view, (MagicIndicator) objArrF3[3], (View) objArrF3[2], (LinearLayout) objArrF3[0], (ViewPager2) objArrF3[1]);
                c0966y1.f11698v = -1L;
                c0966y1.f11676t.setTag(null);
                c0966y1.v(view);
                synchronized (c0966y1) {
                    c0966y1.f11698v = 1L;
                    break;
                }
                c0966y1.i();
                return c0966y1;
            case 87:
                if ("layout/mine_fragment_0".equals(obj)) {
                    return new A1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for mine_fragment is invalid. Received: "));
            case 88:
                if ("layout/mine_gift_card_item_0".equals(obj)) {
                    return new B1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for mine_gift_card_item is invalid. Received: "));
            case 89:
                if ("layout/mine_history_item_0".equals(obj)) {
                    return new C0917m(3, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for mine_history_item is invalid. Received: "));
            case 90:
                if ("layout/newcomer_reward_dialog_0".equals(obj)) {
                    return new D1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for newcomer_reward_dialog is invalid. Received: "));
            case 91:
                if ("layout/newcomer_reward_get_dialog_0".equals(obj)) {
                    return new E1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for newcomer_reward_get_dialog is invalid. Received: "));
            case 92:
                if (!"layout/play_list_activity_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for play_list_activity is invalid. Received: "));
                }
                C0889f1 c0889f1 = new C0889f1(view, (FrameLayout) AbstractC3574m.f(view, 1, null)[0], 1);
                c0889f1.f11226t = -1L;
                c0889f1.f11225s.setTag(null);
                c0889f1.v(view);
                synchronized (c0889f1) {
                    c0889f1.f11226t = 1L;
                    break;
                }
                c0889f1.i();
                return c0889f1;
            case 93:
                if ("layout/play_list_fragment_0".equals(obj)) {
                    return new G1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for play_list_fragment is invalid. Received: "));
            case 94:
                if ("layout/play_options_item_0".equals(obj)) {
                    return new C0917m(4, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for play_options_item is invalid. Received: "));
            case 95:
                if ("layout/play_setting_dialog_0".equals(obj)) {
                    return new I1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for play_setting_dialog is invalid. Received: "));
            case 96:
                if ("layout/play_share_dialog_0".equals(obj)) {
                    return new J1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for play_share_dialog is invalid. Received: "));
            case 97:
                if ("layout/player_overlay_0".equals(obj)) {
                    return new N1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for player_overlay is invalid. Received: "));
            case 98:
                if ("layout/player_overlay_2_0".equals(obj)) {
                    return new L1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for player_overlay_2 is invalid. Received: "));
            case 99:
                if ("layout/point_info_activity_0".equals(obj)) {
                    return new P1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_info_activity is invalid. Received: "));
            case 100:
                if ("layout/point_info_dialog_0".equals(obj)) {
                    return new R1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_info_dialog is invalid. Received: "));
            default:
                return null;
        }
    }

    public static AbstractC3574m g(View view, int i7, Object obj) {
        switch (i7) {
            case 101:
                if ("layout/point_info_item_0".equals(obj)) {
                    return new C0917m(5, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_info_item is invalid. Received: "));
            case 102:
                if ("layout/point_info_plus_dialog_0".equals(obj)) {
                    return new T1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_info_plus_dialog is invalid. Received: "));
            case 103:
                if ("layout/point_race_activity_0".equals(obj)) {
                    return new V1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_race_activity is invalid. Received: "));
            case 104:
                if ("layout/point_race_rank_item_0".equals(obj)) {
                    return new C0850B(4, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_race_rank_item is invalid. Received: "));
            case 105:
                if ("layout/point_race_reward_dialog_0".equals(obj)) {
                    return new X1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_race_reward_dialog is invalid. Received: "));
            case 106:
                if ("layout/point_race_task_item_0".equals(obj)) {
                    return new C0855G(3, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_race_task_item is invalid. Received: "));
            case 107:
                if ("layout/point_reward_append_dialog_0".equals(obj)) {
                    return new Z1(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_reward_append_dialog is invalid. Received: "));
            case 108:
                if ("layout/point_reward_dialog_0".equals(obj)) {
                    return new C0870b2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_reward_dialog is invalid. Received: "));
            case 109:
                if ("layout/point_rule_activity_0".equals(obj)) {
                    return new C0880d2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_rule_activity is invalid. Received: "));
            case 110:
                if ("layout/point_rule_item_0".equals(obj)) {
                    return new C0919m1(1, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_rule_item is invalid. Received: "));
            case 111:
                if ("layout/point_task_activity_0".equals(obj)) {
                    return new C0890f2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_task_activity is invalid. Received: "));
            case 112:
                if ("layout/point_task_item_0".equals(obj)) {
                    return new C0855G(4, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_task_item is invalid. Received: "));
            case 113:
                if ("layout/point_task_reward_dialog_0".equals(obj)) {
                    return new C0900h2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for point_task_reward_dialog is invalid. Received: "));
            case 114:
                if ("layout/recommended_fragment_0".equals(obj)) {
                    return new C0908j2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for recommended_fragment is invalid. Received: "));
            case 115:
                if ("layout/redeem_record_item_0".equals(obj)) {
                    return new C0855G(5, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for redeem_record_item is invalid. Received: "));
            case 116:
                if ("layout/reward_activity_0".equals(obj)) {
                    return new C0916l2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_activity is invalid. Received: "));
            case 117:
                if ("layout/reward_banner_item_0".equals(obj)) {
                    return new C0920m2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_banner_item is invalid. Received: "));
            case 118:
                if ("layout/reward_box_dialog_0".equals(obj)) {
                    return new C0928o2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_box_dialog is invalid. Received: "));
            case 119:
                if ("layout/reward_box_opened_dialog_0".equals(obj)) {
                    return new C0936q2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_box_opened_dialog is invalid. Received: "));
            case 120:
                if ("layout/reward_box_task_item_0".equals(obj)) {
                    return new C0855G(6, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_box_task_item is invalid. Received: "));
            case 121:
                if ("layout/reward_dialog_0".equals(obj)) {
                    return new C0943s2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_dialog is invalid. Received: "));
            case 122:
                if ("layout/reward_task_watch_item_sub_0".equals(obj)) {
                    return new C0929p(5, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_task_watch_item_sub is invalid. Received: "));
            case 123:
                if ("layout/reward_task_watch_item_sub_finish_0".equals(obj)) {
                    return new C0919m1(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_task_watch_item_sub_finish is invalid. Received: "));
            case 124:
                if ("layout/reward_task_watch_item_sub_get_0".equals(obj)) {
                    return new C0951u2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_task_watch_item_sub_get is invalid. Received: "));
            case 125:
                if ("layout/reward_task_watch_item_sub_start_0".equals(obj)) {
                    return new C0919m1(3, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for reward_task_watch_item_sub_start is invalid. Received: "));
            case 126:
                if ("layout/rewards_fragment_0".equals(obj)) {
                    return new C0959w2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_fragment is invalid. Received: "));
            case 127:
                if ("layout/rewards_invite_activity_0".equals(obj)) {
                    return new C0889f1(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_invite_activity is invalid. Received: "));
            case 128:
                if (!"layout/rewards_invite_fragment_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_invite_fragment is invalid. Received: "));
                }
                Object[] objArrF = AbstractC3574m.f(view, 4, C0967y2.f11699w);
                C0967y2 c0967y2 = new C0967y2(view, (ImageView) objArrF[1], (LinearLayout) objArrF[0], (MagicIndicator) objArrF[2], (ViewPager2) objArrF[3]);
                c0967y2.f11700v = -1L;
                c0967y2.f11679s.setTag(null);
                c0967y2.v(view);
                synchronized (c0967y2) {
                    c0967y2.f11700v = 1L;
                    break;
                }
                c0967y2.i();
                return c0967y2;
            case 129:
                if ("layout/rewards_sign_item_0".equals(obj)) {
                    return new A2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_sign_item is invalid. Received: "));
            case 130:
                if ("layout/rewards_task_item_0".equals(obj)) {
                    return new C0917m(6, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_task_item is invalid. Received: "));
            case 131:
                if ("layout/rewards_task_type_item_0".equals(obj)) {
                    return new C2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_task_type_item is invalid. Received: "));
            case 132:
                if ("layout/rewards_task_watch_item_0".equals(obj)) {
                    return new E2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for rewards_task_watch_item is invalid. Received: "));
            case 133:
                if ("layout/search_activity_0".equals(obj)) {
                    return new G2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for search_activity is invalid. Received: "));
            case 134:
                if (!"layout/search_history_item_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for search_history_item is invalid. Received: "));
                }
                C0929p c0929p = new C0929p(view, (ShapeTextView) AbstractC3574m.f(view, 1, null)[0], 6, false);
                c0929p.f11465s = -1L;
                ((ShapeTextView) c0929p.f11466t).setTag(null);
                c0929p.v(view);
                synchronized (c0929p) {
                    c0929p.f11465s = 2L;
                    break;
                }
                c0929p.i();
                return c0929p;
            case 135:
                if ("layout/search_recommended_item_0".equals(obj)) {
                    return new T0(2, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for search_recommended_item is invalid. Received: "));
            case 136:
                if ("layout/search_video_item_0".equals(obj)) {
                    return new C0850B(5, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for search_video_item is invalid. Received: "));
            case 137:
                if ("layout/setting_language_item_0".equals(obj)) {
                    return new C0917m(7, view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for setting_language_item is invalid. Received: "));
            case 138:
                if ("layout/settings_activity_0".equals(obj)) {
                    return new I2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for settings_activity is invalid. Received: "));
            case 139:
                if ("layout/share_dialog_0".equals(obj)) {
                    return new K2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for share_dialog is invalid. Received: "));
            case 140:
                if ("layout/sign_dialog_0".equals(obj)) {
                    return new L2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for sign_dialog is invalid. Received: "));
            case 141:
                if ("layout/sign_dialog_rv_item_1_0".equals(obj)) {
                    return new N2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for sign_dialog_rv_item_1 is invalid. Received: "));
            case 142:
                if ("layout/sign_dialog_rv_item_2_0".equals(obj)) {
                    return new P2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for sign_dialog_rv_item_2 is invalid. Received: "));
            case 143:
                if ("layout/sign_view_0".equals(obj)) {
                    return new R2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for sign_view is invalid. Received: "));
            case 144:
                if ("layout/state_page_empty_1_0".equals(obj)) {
                    return new S2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for state_page_empty_1 is invalid. Received: "));
            case 145:
                if (!"layout/state_page_error_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for state_page_error is invalid. Received: "));
                }
                Object[] objArrF2 = AbstractC3574m.f(view, 4, W2.f11046w);
                TextView textView = (TextView) objArrF2[2];
                W2 w22 = new W2(view, textView, (ShapeTextView) objArrF2[3], (LinearLayout) objArrF2[0]);
                w22.f11047v = -1L;
                w22.f11024t.setTag(null);
                w22.v(view);
                synchronized (w22) {
                    w22.f11047v = 1L;
                    break;
                }
                w22.i();
                return w22;
            case 146:
                if ("layout/state_page_error_1_0".equals(obj)) {
                    return new U2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for state_page_error_1 is invalid. Received: "));
            case 147:
                if ("layout/submit_feedback_activity_0".equals(obj)) {
                    return new Y2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for submit_feedback_activity is invalid. Received: "));
            case 148:
                if ("layout/submit_feedback_img_item_0".equals(obj)) {
                    return new Z2(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for submit_feedback_img_item is invalid. Received: "));
            case 149:
                if (!"layout/subtitle_textview_0".equals(obj)) {
                    throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for subtitle_textview is invalid. Received: "));
                }
                S2 s22 = new S2(view, (StrokeTextView) AbstractC3574m.f(view, 1, null)[0], 1);
                s22.f10972s = -1L;
                ((StrokeTextView) s22.f10973t).setTag(null);
                s22.v(view);
                synchronized (s22) {
                    s22.f10972s = 1L;
                    break;
                }
                s22.i();
                return s22;
            case 150:
                if ("layout/task_click_dialog_0".equals(obj)) {
                    return new C0866a3(view);
                }
                throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(obj, "The tag for task_click_dialog is invalid. Received: "));
            default:
                return null;
        }
    }

    @Override // h0.AbstractC3564c
    public final List a() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(new androidx.databinding.library.baseAdapters.DataBinderMapperImpl());
        arrayList.add(new com.drake.brv.DataBinderMapperImpl());
        return arrayList;
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m b(int i7, View view) {
        AbstractC3574m abstractC3574m;
        int i9 = f19203a.get(i7);
        if (i9 > 0) {
            Object tag = view.getTag();
            if (tag == null) {
                throw new RuntimeException("view must have a tag");
            }
            int i10 = (i9 - 1) / 50;
            if (i10 == 0) {
                return e(view, i9, tag);
            }
            if (i10 == 1) {
                return f(view, i9, tag);
            }
            if (i10 == 2) {
                return g(view, i9, tag);
            }
            if (i10 == 3) {
                switch (i9) {
                    case 151:
                        if ("layout/test_activity_0".equals(tag)) {
                            return new C0876c3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for test_activity is invalid. Received: "));
                    case 152:
                        if ("layout/test_item_0".equals(tag)) {
                            return new C0929p(7, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for test_item is invalid. Received: "));
                    case 153:
                        if ("layout/tips_dialog_0".equals(tag)) {
                            return new i3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for tips_dialog is invalid. Received: "));
                    case 154:
                        if ("layout/tips_dialog2_0".equals(tag)) {
                            return new C0886e3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for tips_dialog2 is invalid. Received: "));
                    case 155:
                        if ("layout/tips_dialog3_0".equals(tag)) {
                            return new C0896g3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for tips_dialog3 is invalid. Received: "));
                    case 156:
                        if ("layout/tips_no_title_dialog_0".equals(tag)) {
                            return new k3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for tips_no_title_dialog is invalid. Received: "));
                    case 157:
                        if ("layout/top_tab_item_0".equals(tag)) {
                            return new l3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for top_tab_item is invalid. Received: "));
                    case 158:
                        if ("layout/update_pangle_dialog_0".equals(tag)) {
                            return new m3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for update_pangle_dialog is invalid. Received: "));
                    case 159:
                        if (!"layout/video_collect_ad_item_0".equals(tag)) {
                            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_ad_item is invalid. Received: "));
                        }
                        o3 o3Var = new o3(view, (FrameLayout) AbstractC3574m.f(view, 1, null)[0]);
                        o3Var.f11463s = -1L;
                        o3Var.f11448r.setTag(null);
                        view.setTag(R.id.dataBinding, o3Var);
                        synchronized (o3Var) {
                            o3Var.f11463s = 1L;
                            break;
                        }
                        o3Var.i();
                        abstractC3574m = o3Var;
                        break;
                        break;
                    case 160:
                        if ("layout/video_collect_add_item_0".equals(tag)) {
                            return new C0919m1(4, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_add_item is invalid. Received: "));
                    case 161:
                        if (!"layout/video_collect_fragment_0".equals(tag)) {
                            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_fragment is invalid. Received: "));
                        }
                        Object[] objArrF = AbstractC3574m.f(view, 2, q3.f11506u);
                        q3 q3Var = new q3(view, (PageRefreshLayout) objArrF[0], (ShapeRecyclerView) objArrF[1]);
                        q3Var.f11507t = -1L;
                        q3Var.f11477r.setTag(null);
                        view.setTag(R.id.dataBinding, q3Var);
                        synchronized (q3Var) {
                            q3Var.f11507t = 1L;
                            break;
                        }
                        q3Var.i();
                        abstractC3574m = q3Var;
                        break;
                        break;
                    case 162:
                        if ("layout/video_collect_item_0".equals(tag)) {
                            return new C0855G(7, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_item is invalid. Received: "));
                    case 163:
                        if ("layout/video_collect_recommend_0".equals(tag)) {
                            return new s3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_recommend is invalid. Received: "));
                    case 164:
                        if ("layout/video_collect_recommend_item_0".equals(tag)) {
                            return new T0(3, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_collect_recommend_item is invalid. Received: "));
                    case 165:
                        if (!"layout/video_history_fragment_0".equals(tag)) {
                            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_history_fragment is invalid. Received: "));
                        }
                        Object[] objArrF2 = AbstractC3574m.f(view, 2, u3.f11592u);
                        u3 u3Var = new u3(view, (PageRefreshLayout) objArrF2[0], (ShapeRecyclerView) objArrF2[1]);
                        u3Var.f11593t = -1L;
                        u3Var.f11575r.setTag(null);
                        view.setTag(R.id.dataBinding, u3Var);
                        synchronized (u3Var) {
                            u3Var.f11593t = 1L;
                            break;
                        }
                        u3Var.i();
                        abstractC3574m = u3Var;
                        break;
                        break;
                    case 166:
                        if ("layout/video_history_item_0".equals(tag)) {
                            return new C0850B(6, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for video_history_item is invalid. Received: "));
                    case 167:
                        if ("layout/vip_state_activity_0".equals(tag)) {
                            return new w3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for vip_state_activity is invalid. Received: "));
                    case IVideoEventLogger.LOGGER_OPTION_ENGINE_CODE_OPTIMIZATION /* 168 */:
                        if ("layout/winning_record_dialog_0".equals(tag)) {
                            return new y3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for winning_record_dialog is invalid. Received: "));
                    case 169:
                        if ("layout/winning_record_item_0".equals(tag)) {
                            return new C0919m1(5, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for winning_record_item is invalid. Received: "));
                    case 170:
                        if ("layout/withdraw_activity_0".equals(tag)) {
                            return new A3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_activity is invalid. Received: "));
                    case 171:
                        if ("layout/withdraw_dialog_0".equals(tag)) {
                            return new E3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_dialog is invalid. Received: "));
                    case 172:
                        if ("layout/withdraw_double_confirm_dialog_0".equals(tag)) {
                            return new G3(view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_double_confirm_dialog is invalid. Received: "));
                    case 173:
                        if ("layout/withdraw_item_0".equals(tag)) {
                            return new C0855G(8, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_item is invalid. Received: "));
                    case 174:
                        if (!"layout/withdraw_type_item_0".equals(tag)) {
                            throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_type_item is invalid. Received: "));
                        }
                        C0929p c0929p = new C0929p(view, (TextView) AbstractC3574m.f(view, 1, null)[0], 8, false);
                        c0929p.f11465s = -1L;
                        ((TextView) c0929p.f11466t).setTag(null);
                        view.setTag(R.id.dataBinding, c0929p);
                        synchronized (c0929p) {
                            c0929p.f11465s = 2L;
                            break;
                        }
                        c0929p.i();
                        abstractC3574m = c0929p;
                        break;
                        break;
                    case 175:
                        if ("layout/withdraw_type_item_2_0".equals(tag)) {
                            return new C0922n0(2, view);
                        }
                        throw new IllegalArgumentException(com.mbridge.msdk.video.bt.component.e.g(tag, "The tag for withdraw_type_item_2 is invalid. Received: "));
                    default:
                        return null;
                }
                return abstractC3574m;
            }
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final AbstractC3574m c(View[] viewArr, int i7) {
        if (viewArr.length != 0 && f19203a.get(i7) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }

    @Override // h0.AbstractC3564c
    public final int d(String str) {
        Integer num;
        if (str == null || (num = (Integer) i.f19249a.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }
}
