package defpackage;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.AnimatedImageDrawable;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.appcompat.app.AlertController;
import androidx.appcompat.app.AlertDialog;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.navigation.fragment.FragmentKt;
import androidx.room.DatabaseConfiguration;
import androidx.room.RoomConnectionManager;
import androidx.room.RoomDatabase;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.sqlite.db.SupportSQLiteDatabase;
import androidx.work.ListenableWorker;
import app.cash.sqldelight.db.SqlCursor;
import coil3.Image;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.motorola.buds.core.firmware.MotoBudsFirmwareService;
import com.motorola.metrics.dao.InstantMetricDao_Impl;
import com.motorola.metrics.dao.MetricsDao_Impl;
import com.motorola.metrics.entity.InstantMetricEntity;
import com.motorola.metrics.entity.MetricsEntity;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.data.SupportedBud;
import com.motorola.motobuds.databinding.FragmentGestureTutorialBinding;
import com.motorola.motobuds.databinding.FragmentNodGestureTutorialBinding;
import com.motorola.motobuds.databinding.FragmentOboeTutorialMainBinding;
import com.motorola.motobuds.layouts.WebpAnimationView;
import com.motorola.motobuds.moto.ai.MotoAICheckService;
import com.motorola.motobuds.moto.ai.MotoAiSdkManager;
import com.motorola.motobuds.moto.ai.MotoAiTriggerWorker;
import com.motorola.motobuds.ui.activity.LandingPageActivity;
import com.motorola.motobuds.ui.activity.PairingActivity;
import com.motorola.motobuds.ui.fragment.PairDevicePageFragment;
import com.motorola.motobuds.ui.fragment.QiraOobeFragment;
import com.motorola.motobuds.ui.fragment.SupportedBudsBottomSheetFragment;
import com.motorola.motobuds.ui.fragment.SupportedBudsFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.NodGestureTutorialFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.OwsGestureTutorialFragment;
import com.motorola.motobuds.ui.fragment.gesturetutorial.TwsGestureTutorialFragment;
import com.motorola.motobuds.viewmodel.LandingPageViewModel;
import com.motorola.motobuds.viewmodel.TutorialState;
import io.ktor.client.engine.okhttp.OkHttpEngine;
import io.ktor.client.plugins.HttpTimeoutKt;
import io.ktor.http.ContentType;
import io.ktor.http.MimesKt;
import io.ktor.http.cio.HttpHeadersMap;
import io.ktor.http.cio.MultipartEvent;
import io.ktor.util.TextKt;
import io.ktor.utils.io.CloseToken;
import io.ktor.utils.io.jvm.javaio.RawSourceChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.MatcherMatchResult$groups$1;
import kotlin.text.StringsKt;
import kotlin.text.UStringsKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.sync.MutexImpl;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.internal.TripleSerializer;
import kotlinx.serialization.json.JsonObject;
import okhttp3.ResponseBody;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class d8 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ d8(MutexImpl mutexImpl, MutexImpl.CancellableContinuationWithOwner cancellableContinuationWithOwner) {
        this.f = 28;
        this.g = mutexImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) throws Exception {
        AlertDialog alertDialog;
        int i = this.f;
        int i2 = 2;
        final int i3 = 0;
        Unit unit = Unit.a;
        Object obj2 = this.g;
        switch (i) {
            case 0:
                Logger logger = HttpTimeoutKt.a;
                ((JobSupport) ((Job) obj2)).i(null);
                return unit;
            case 1:
                return (Image) obj2;
            case 2:
                InstantMetricDao_Impl instantMetricDao_Impl = (InstantMetricDao_Impl) obj2;
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("SELECT * FROM instant_metrics ORDER BY id ASC");
                try {
                    int iC = SQLiteStatementUtil.c(sQLiteStatementS1, "tag");
                    int iC2 = SQLiteStatementUtil.c(sQLiteStatementS1, "event");
                    int iC3 = SQLiteStatementUtil.c(sQLiteStatementS1, "id");
                    int iC4 = SQLiteStatementUtil.c(sQLiteStatementS1, "timestamp");
                    int iC5 = SQLiteStatementUtil.c(sQLiteStatementS1, "metricTimestamp");
                    int iC6 = SQLiteStatementUtil.c(sQLiteStatementS1, "metricTimezone");
                    int iC7 = SQLiteStatementUtil.c(sQLiteStatementS1, "metricsVersion");
                    ArrayList arrayList = new ArrayList();
                    while (sQLiteStatementS1.J1()) {
                        String strA1 = sQLiteStatementS1.a1(iC);
                        JsonObject jSONObject = instantMetricDao_Impl.c.toJSONObject(sQLiteStatementS1.isNull(iC2) ? null : sQLiteStatementS1.a1(iC2));
                        if (jSONObject == null) {
                            throw new IllegalStateException("Expected NON-NULL 'kotlinx.serialization.json.JsonObject', but it was NULL.");
                        }
                        arrayList.add(new InstantMetricEntity(strA1, jSONObject, sQLiteStatementS1.getLong(iC3), sQLiteStatementS1.getLong(iC4), sQLiteStatementS1.getLong(iC5), sQLiteStatementS1.getLong(iC6), sQLiteStatementS1.a1(iC7)));
                    }
                    sQLiteStatementS1.close();
                    return arrayList;
                } catch (Throwable th) {
                    sQLiteStatementS1.close();
                    throw th;
                }
            case 3:
                final LandingPageActivity landingPageActivity = (LandingPageActivity) obj2;
                LandingPageViewModel.DialogType dialogType = (LandingPageViewModel.DialogType) obj;
                AlertDialog alertDialog2 = landingPageActivity.W;
                if (alertDialog2 != null) {
                    alertDialog2.dismiss();
                }
                landingPageActivity.W = null;
                int i4 = dialogType == null ? -1 : LandingPageActivity.WhenMappings.a[dialogType.ordinal()];
                if (i4 == 1) {
                    AlertDialog alertDialog3 = landingPageActivity.W;
                    if (alertDialog3 == null || !alertDialog3.isShowing()) {
                        MaterialAlertDialogBuilder materialAlertDialogBuilder = new MaterialAlertDialogBuilder(landingPageActivity, 0);
                        AlertController.AlertParams alertParams = materialAlertDialogBuilder.a;
                        alertParams.d = alertParams.a.getText(R.string.permission_request);
                        alertParams.f = alertParams.a.getText(R.string.nearby_permission_dialog_title);
                        o8 o8Var = new o8(i2, landingPageActivity);
                        alertParams.g = alertParams.a.getText(R.string.permission_settings_button);
                        alertParams.h = o8Var;
                        alertParams.l = new t8(i3, landingPageActivity);
                        final int i5 = 1;
                        alertParams.m = new DialogInterface.OnDismissListener() { // from class: q8
                            @Override // android.content.DialogInterface.OnDismissListener
                            public final void onDismiss(DialogInterface dialogInterface) {
                                int i6 = i5;
                                LandingPageActivity landingPageActivity2 = landingPageActivity;
                                switch (i6) {
                                    case 0:
                                        String str = LandingPageActivity.c0;
                                        landingPageActivity2.Q().g.k(LandingPageViewModel.DialogType.f);
                                        break;
                                    default:
                                        String str2 = LandingPageActivity.c0;
                                        landingPageActivity2.Q().g.k(LandingPageViewModel.DialogType.f);
                                        break;
                                }
                            }
                        };
                        AlertDialog alertDialogA = materialAlertDialogBuilder.a();
                        alertDialogA.show();
                        landingPageActivity.W = alertDialogA;
                    }
                } else if (i4 == 2 && ((alertDialog = landingPageActivity.W) == null || !alertDialog.isShowing())) {
                    Object systemService = landingPageActivity.getSystemService("layout_inflater");
                    systemService.getClass();
                    View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.dialog_user_notice, (ViewGroup) null);
                    viewInflate.getClass();
                    MaterialAlertDialogBuilder materialAlertDialogBuilder2 = new MaterialAlertDialogBuilder(landingPageActivity, 0);
                    materialAlertDialogBuilder2.e(viewInflate);
                    AlertController.AlertParams alertParams2 = materialAlertDialogBuilder2.a;
                    alertParams2.k = false;
                    alertParams2.m = new DialogInterface.OnDismissListener() { // from class: q8
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            int i6 = i3;
                            LandingPageActivity landingPageActivity2 = landingPageActivity;
                            switch (i6) {
                                case 0:
                                    String str = LandingPageActivity.c0;
                                    landingPageActivity2.Q().g.k(LandingPageViewModel.DialogType.f);
                                    break;
                                default:
                                    String str2 = LandingPageActivity.c0;
                                    landingPageActivity2.Q().g.k(LandingPageViewModel.DialogType.f);
                                    break;
                            }
                        }
                    };
                    AlertDialog alertDialogA2 = materialAlertDialogBuilder2.a();
                    ((Button) viewInflate.findViewById(R.id.gotItBtn)).setOnClickListener(new p2(alertDialogA2, 3, landingPageActivity));
                    landingPageActivity.W = alertDialogA2;
                    alertDialogA2.show();
                }
                return unit;
            case 4:
                return ((MatcherMatchResult$groups$1) obj2).c(((Integer) obj).intValue());
            case 5:
                MetricsDao_Impl metricsDao_Impl = (MetricsDao_Impl) obj2;
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                SQLiteStatement sQLiteStatementS2 = sQLiteConnection2.S1("SELECT * FROM metrics ORDER BY id ASC");
                try {
                    int iC8 = SQLiteStatementUtil.c(sQLiteStatementS2, "tag");
                    int iC9 = SQLiteStatementUtil.c(sQLiteStatementS2, "event");
                    int iC10 = SQLiteStatementUtil.c(sQLiteStatementS2, "id");
                    int iC11 = SQLiteStatementUtil.c(sQLiteStatementS2, "timestamp");
                    int iC12 = SQLiteStatementUtil.c(sQLiteStatementS2, "metricTimestamp");
                    int iC13 = SQLiteStatementUtil.c(sQLiteStatementS2, "metricTimezone");
                    int iC14 = SQLiteStatementUtil.c(sQLiteStatementS2, "metricsVersion");
                    ArrayList arrayList2 = new ArrayList();
                    while (sQLiteStatementS2.J1()) {
                        String strA2 = sQLiteStatementS2.a1(iC8);
                        JsonObject jSONObject2 = metricsDao_Impl.c.toJSONObject(sQLiteStatementS2.isNull(iC9) ? null : sQLiteStatementS2.a1(iC9));
                        if (jSONObject2 == null) {
                            throw new IllegalStateException("Expected NON-NULL 'kotlinx.serialization.json.JsonObject', but it was NULL.");
                        }
                        arrayList2.add(new MetricsEntity(strA2, jSONObject2, sQLiteStatementS2.getLong(iC10), sQLiteStatementS2.getLong(iC11), sQLiteStatementS2.getLong(iC12), sQLiteStatementS2.getLong(iC13), sQLiteStatementS2.a1(iC14)));
                    }
                    sQLiteStatementS2.close();
                    return arrayList2;
                } catch (Throwable th2) {
                    sQLiteStatementS2.close();
                    throw th2;
                }
            case 6:
                String str = (String) obj;
                Lazy lazy = MimesKt.a;
                str.getClass();
                return new Pair(TextKt.a(str), (ContentType) obj2);
            case 7:
                ((Boolean) obj).getClass();
                Log.i(MotoAICheckService.m, "unregisterMotoAi");
                MotoAiSdkManager motoAiSdkManager = ((MotoAICheckService) obj2).j;
                if (motoAiSdkManager != null) {
                    motoAiSdkManager.c();
                    return unit;
                }
                Intrinsics.f("motoAiSdkManager");
                throw null;
            case 8:
                MotoAiTriggerWorker motoAiTriggerWorker = (MotoAiTriggerWorker) obj2;
                ((Boolean) obj).getClass();
                boolean z = com.motorola.motobuds.common.Logger.a;
                e3.z("In Result of sendQueryToMotoAI Running on thread: ", Thread.currentThread().getName(), com.motorola.motobuds.common.Logger.Companion.a());
                motoAiTriggerWorker.g.c();
                CancellableContinuationImpl cancellableContinuationImpl = motoAiTriggerWorker.h;
                if (cancellableContinuationImpl == null) {
                    Intrinsics.f("continuation");
                    throw null;
                }
                if (cancellableContinuationImpl.v()) {
                    try {
                        Log.d(com.motorola.motobuds.common.Logger.Companion.a(), "Resuming continuation with result: success");
                        CancellableContinuationImpl cancellableContinuationImpl2 = motoAiTriggerWorker.h;
                        if (cancellableContinuationImpl2 == null) {
                            Intrinsics.f("continuation");
                            throw null;
                        }
                        cancellableContinuationImpl2.resumeWith(ListenableWorker.Result.a());
                    } catch (IllegalStateException e) {
                        boolean z2 = com.motorola.motobuds.common.Logger.a;
                        Log.e(com.motorola.motobuds.common.Logger.Companion.a(), "Error: Continuation already resumed. Message: " + e.getMessage());
                    }
                } else {
                    Log.w(com.motorola.motobuds.common.Logger.Companion.a(), "Skipping resume: Continuation is already completed or cancelled.");
                }
                return unit;
            case 9:
                CoroutineScopeKt.b(((MotoBudsFirmwareService) obj2).g, null);
                return unit;
            case 10:
                MultipartEvent.MultipartPart multipartPart = (MultipartEvent.MultipartPart) obj2;
                if (((Throwable) obj) == null) {
                    ((HttpHeadersMap) multipartPart.a.s()).d();
                }
                return unit;
            case 11:
                NodGestureTutorialFragment nodGestureTutorialFragment = (NodGestureTutorialFragment) obj2;
                Integer num = (Integer) obj;
                if (nodGestureTutorialFragment.o0) {
                    if (num != null && num.intValue() == 4) {
                        nodGestureTutorialFragment.o0 = false;
                        ViewDataBinding viewDataBinding = nodGestureTutorialFragment.l0;
                        viewDataBinding.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding).D.setText(nodGestureTutorialFragment.d0().getResources().getString(R.string.nod_gesture_tutorial_accept_incoming_calls_subtitle));
                        ViewDataBinding viewDataBinding2 = nodGestureTutorialFragment.l0;
                        viewDataBinding2.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding2).A.setEnabled(true);
                        ViewDataBinding viewDataBinding3 = nodGestureTutorialFragment.l0;
                        viewDataBinding3.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding3).H.setVisibility(8);
                        ViewDataBinding viewDataBinding4 = nodGestureTutorialFragment.l0;
                        viewDataBinding4.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding4).J.setVisibility(0);
                        ViewDataBinding viewDataBinding5 = nodGestureTutorialFragment.l0;
                        viewDataBinding5.getClass();
                        WebpAnimationView webpAnimationView = ((FragmentNodGestureTutorialBinding) viewDataBinding5).J;
                        Resources resourcesW = nodGestureTutorialFragment.w();
                        resourcesW.getClass();
                        webpAnimationView.c(resourcesW);
                        ViewDataBinding viewDataBinding6 = nodGestureTutorialFragment.l0;
                        viewDataBinding6.getClass();
                        AnimatedImageDrawable animatedImageDrawable = ((FragmentNodGestureTutorialBinding) viewDataBinding6).J.i;
                        if (animatedImageDrawable != null) {
                            animatedImageDrawable.start();
                        }
                        ViewDataBinding viewDataBinding7 = nodGestureTutorialFragment.l0;
                        viewDataBinding7.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding7).J.setLoop(false);
                    } else if (num != null && num.intValue() == 5) {
                        ViewDataBinding viewDataBinding8 = nodGestureTutorialFragment.l0;
                        viewDataBinding8.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding8).B.setImageDrawable(nodGestureTutorialFragment.d0().getDrawable(R.drawable.ic_call_reject_background));
                        ViewDataBinding viewDataBinding9 = nodGestureTutorialFragment.l0;
                        viewDataBinding9.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding9).E.setEnabled(true);
                        ViewDataBinding viewDataBinding10 = nodGestureTutorialFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding10).D.setText(nodGestureTutorialFragment.d0().getResources().getString(R.string.nod_gesture_tutorial_dismiss_incoming_calls_subtitle));
                        nodGestureTutorialFragment.o0 = false;
                        ViewDataBinding viewDataBinding11 = nodGestureTutorialFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding11).H.setVisibility(8);
                        ViewDataBinding viewDataBinding12 = nodGestureTutorialFragment.l0;
                        viewDataBinding12.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding12).J.setVisibility(0);
                        ViewDataBinding viewDataBinding13 = nodGestureTutorialFragment.l0;
                        viewDataBinding13.getClass();
                        WebpAnimationView webpAnimationView2 = ((FragmentNodGestureTutorialBinding) viewDataBinding13).J;
                        Resources resourcesW2 = nodGestureTutorialFragment.w();
                        resourcesW2.getClass();
                        webpAnimationView2.c(resourcesW2);
                        ViewDataBinding viewDataBinding14 = nodGestureTutorialFragment.l0;
                        viewDataBinding14.getClass();
                        AnimatedImageDrawable animatedImageDrawable2 = ((FragmentNodGestureTutorialBinding) viewDataBinding14).J.i;
                        if (animatedImageDrawable2 != null) {
                            animatedImageDrawable2.start();
                        }
                        ViewDataBinding viewDataBinding15 = nodGestureTutorialFragment.l0;
                        viewDataBinding15.getClass();
                        ((FragmentNodGestureTutorialBinding) viewDataBinding15).J.setLoop(false);
                    }
                }
                return unit;
            case 12:
                ua uaVar = (ua) obj2;
                SqlCursor sqlCursor = (SqlCursor) obj;
                sqlCursor.getClass();
                Long l = sqlCursor.getLong(0);
                l.getClass();
                Long l2 = sqlCursor.getLong(1);
                String string = sqlCursor.getString(2);
                string.getClass();
                String string2 = sqlCursor.getString(3);
                String string3 = sqlCursor.getString(4);
                String string4 = sqlCursor.getString(5);
                string4.getClass();
                String string5 = sqlCursor.getString(6);
                String string6 = sqlCursor.getString(7);
                String string7 = sqlCursor.getString(8);
                String string8 = sqlCursor.getString(9);
                String string9 = sqlCursor.getString(10);
                String string10 = sqlCursor.getString(11);
                string10.getClass();
                String string11 = sqlCursor.getString(12);
                string11.getClass();
                Long l3 = sqlCursor.getLong(13);
                l3.getClass();
                return uaVar.r(l, l2, string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, l3);
            case 13:
                va vaVar = (va) obj2;
                SqlCursor sqlCursor2 = (SqlCursor) obj;
                sqlCursor2.getClass();
                Long l4 = sqlCursor2.getLong(0);
                String string12 = sqlCursor2.getString(1);
                string12.getClass();
                String string13 = sqlCursor2.getString(2);
                string13.getClass();
                String string14 = sqlCursor2.getString(3);
                byte[] bArrA = sqlCursor2.a();
                String string15 = sqlCursor2.getString(5);
                String string16 = sqlCursor2.getString(6);
                Boolean boolR = sqlCursor2.r();
                Long l5 = sqlCursor2.getLong(8);
                l5.getClass();
                return vaVar.q(l4, string12, string13, string14, bArrA, string15, string16, boolR, l5);
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                Lazy lazy2 = OkHttpEngine.o;
                ((ResponseBody) obj2).close();
                return unit;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                OwsGestureTutorialFragment owsGestureTutorialFragment = (OwsGestureTutorialFragment) obj2;
                TutorialState tutorialState = (TutorialState) obj;
                if (tutorialState instanceof TutorialState.SingleTapStep) {
                    boolean z3 = ((TutorialState.SingleTapStep) tutorialState).a;
                    ViewDataBinding viewDataBinding16 = owsGestureTutorialFragment.l0;
                    if (z3) {
                        viewDataBinding16.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding16).H.setImageResource(R.drawable.ic_play_tut);
                        ViewDataBinding viewDataBinding17 = owsGestureTutorialFragment.l0;
                        viewDataBinding17.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding17).z.e();
                        ViewDataBinding viewDataBinding18 = owsGestureTutorialFragment.l0;
                        viewDataBinding18.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding18).M.setText(owsGestureTutorialFragment.w().getString(R.string.tap_once_to_stop_music));
                    } else {
                        viewDataBinding16.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding16).H.setImageResource(R.drawable.ic_play);
                        ViewDataBinding viewDataBinding19 = owsGestureTutorialFragment.l0;
                        viewDataBinding19.getClass();
                        LottieAnimationView lottieAnimationView = ((FragmentOboeTutorialMainBinding) viewDataBinding19).z;
                        lottieAnimationView.q = false;
                        lottieAnimationView.m.h();
                        ViewDataBinding viewDataBinding20 = owsGestureTutorialFragment.l0;
                        viewDataBinding20.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding20).M.setText(owsGestureTutorialFragment.w().getString(R.string.tap_once_to_play_music));
                    }
                } else if (tutorialState instanceof TutorialState.TutorialComplete) {
                    ViewDataBinding viewDataBinding21 = owsGestureTutorialFragment.l0;
                    viewDataBinding21.getClass();
                    ((FragmentOboeTutorialMainBinding) viewDataBinding21).L.setText(owsGestureTutorialFragment.w().getString(R.string.tutorial_main_sub_title));
                    ViewDataBinding viewDataBinding22 = owsGestureTutorialFragment.l0;
                    viewDataBinding22.getClass();
                    ((FragmentOboeTutorialMainBinding) viewDataBinding22).K.setVisibility(8);
                    ViewDataBinding viewDataBinding23 = owsGestureTutorialFragment.l0;
                    viewDataBinding23.getClass();
                    ((FragmentOboeTutorialMainBinding) viewDataBinding23).E.setVisibility(8);
                    ViewDataBinding viewDataBinding24 = owsGestureTutorialFragment.l0;
                    viewDataBinding24.getClass();
                    ((FragmentOboeTutorialMainBinding) viewDataBinding24).D.setVisibility(0);
                    MotoBudsPreferencesManager motoBudsPreferencesManager = owsGestureTutorialFragment.t0;
                    if (motoBudsPreferencesManager == null) {
                        Intrinsics.f("mMotoBudsPreferencesManager");
                        throw null;
                    }
                    String address = owsGestureTutorialFragment.u0().B().getAddress();
                    address.getClass();
                    boolean zJ = motoBudsPreferencesManager.j(address);
                    ViewDataBinding viewDataBinding25 = owsGestureTutorialFragment.l0;
                    if (zJ) {
                        viewDataBinding25.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding25).C.setVisibility(8);
                        ViewDataBinding viewDataBinding26 = owsGestureTutorialFragment.l0;
                        viewDataBinding26.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding26).A.setVisibility(8);
                        ViewDataBinding viewDataBinding27 = owsGestureTutorialFragment.l0;
                        viewDataBinding27.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding27).B.setVisibility(0);
                    } else {
                        viewDataBinding25.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding25).C.setVisibility(0);
                        ViewDataBinding viewDataBinding28 = owsGestureTutorialFragment.l0;
                        viewDataBinding28.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding28).A.setVisibility(0);
                        ViewDataBinding viewDataBinding29 = owsGestureTutorialFragment.l0;
                        viewDataBinding29.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding29).B.setVisibility(8);
                        ViewDataBinding viewDataBinding30 = owsGestureTutorialFragment.l0;
                        viewDataBinding30.getClass();
                        ((FragmentOboeTutorialMainBinding) viewDataBinding30).C.setOnClickListener(new ab(owsGestureTutorialFragment, 3));
                    }
                    owsGestureTutorialFragment.v0();
                }
                return unit;
            case 16:
                String upperCase = StringsKt.F(2, UStringsKt.a(((byte[]) obj2)[((Integer) obj).intValue()])).toUpperCase(Locale.ROOT);
                upperCase.getClass();
                return upperCase;
            case 17:
                SerialDescriptor serialDescriptor = (SerialDescriptor) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return serialDescriptor.g(iIntValue) + ": " + serialDescriptor.j(iIntValue).getA();
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
                classSerialDescriptorBuilder.getClass();
                classSerialDescriptorBuilder.a("type", StringSerializer.b, false);
                classSerialDescriptorBuilder.a("value", SerialDescriptorsKt.e("kotlinx.serialization.Polymorphic<" + ((PolymorphicSerializer) obj2).a.j() + '>', SerialKind.CONTEXTUAL.a, new SerialDescriptor[0]), false);
                return unit;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                QiraOobeFragment.QiraOobeStep qiraOobeStep = (QiraOobeFragment.QiraOobeStep) obj;
                qiraOobeStep.getClass();
                ((QiraOobeFragment) obj2).t0.setValue(qiraOobeStep);
                return unit;
            case 20:
                RawSourceChannel rawSourceChannel = (RawSourceChannel) obj2;
                Throwable th3 = (Throwable) obj;
                if (th3 != null) {
                    CancellationException cancellationExceptionA = th3 instanceof CancellationException ? (CancellationException) th3 : null;
                    if (cancellationExceptionA == null) {
                        String message = th3.getMessage();
                        if (message == null) {
                            message = "Channel was cancelled";
                        }
                        cancellationExceptionA = ExceptionsKt.a(message, th3);
                    }
                    if (rawSourceChannel.c == null) {
                        rawSourceChannel.c = new CloseToken(cancellationExceptionA);
                        rawSourceChannel.b.close();
                    }
                }
                return unit;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                SupportSQLiteDatabase supportSQLiteDatabase = (SupportSQLiteDatabase) obj;
                supportSQLiteDatabase.getClass();
                ((RoomConnectionManager) obj2).h = supportSQLiteDatabase;
                return unit;
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                DatabaseConfiguration databaseConfiguration = (DatabaseConfiguration) obj;
                databaseConfiguration.getClass();
                return ((RoomDatabase) obj2).g(databaseConfiguration);
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                KSerializer kSerializer = (KSerializer) obj2;
                ((List) obj).getClass();
                return kSerializer;
            case 24:
                SupportedBudsBottomSheetFragment supportedBudsBottomSheetFragment = (SupportedBudsBottomSheetFragment) obj2;
                SupportedBud supportedBud = (SupportedBud) obj;
                int i6 = SupportedBudsBottomSheetFragment.F0;
                supportedBud.getClass();
                String str2 = supportedBud.b;
                String str3 = supportedBud.c;
                Bundle bundle = new Bundle();
                PairDevicePageFragment.PAGE page = PairDevicePageFragment.PAGE.f;
                bundle.putInt("page_number", 2);
                bundle.putString("extra_model", str2);
                bundle.putString("extra_color", str3);
                try {
                    FragmentKt.a(supportedBudsBottomSheetFragment).c(R.id.fragment_pair_device, bundle, null);
                    break;
                } catch (Exception unused) {
                    Intent intent = new Intent(supportedBudsBottomSheetFragment.d0(), (Class<?>) PairingActivity.class);
                    intent.putExtras(bundle);
                    supportedBudsBottomSheetFragment.l0(intent);
                }
                supportedBudsBottomSheetFragment.m0();
                return unit;
            case 25:
                SupportedBud supportedBud2 = (SupportedBud) obj;
                supportedBud2.getClass();
                String str4 = supportedBud2.b;
                String str5 = supportedBud2.c;
                Bundle bundle2 = new Bundle();
                PairDevicePageFragment.PAGE page2 = PairDevicePageFragment.PAGE.f;
                bundle2.putInt("page_number", 2);
                bundle2.putString("extra_model", str4);
                bundle2.putString("extra_color", str5);
                FragmentKt.a((SupportedBudsFragment) obj2).c(R.id.fragment_pair_device, bundle2, null);
                return unit;
            case 26:
                TripleSerializer tripleSerializer = (TripleSerializer) obj2;
                ClassSerialDescriptorBuilder classSerialDescriptorBuilder2 = (ClassSerialDescriptorBuilder) obj;
                classSerialDescriptorBuilder2.getClass();
                classSerialDescriptorBuilder2.a("first", tripleSerializer.a.getB(), false);
                classSerialDescriptorBuilder2.a("second", tripleSerializer.b.getB(), false);
                classSerialDescriptorBuilder2.a("third", tripleSerializer.c.getB(), false);
                return unit;
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                TwsGestureTutorialFragment twsGestureTutorialFragment = (TwsGestureTutorialFragment) obj2;
                Integer num2 = (Integer) obj;
                String str6 = TwsGestureTutorialFragment.v0;
                ViewDataBinding viewDataBinding31 = twsGestureTutorialFragment.l0;
                viewDataBinding31.getClass();
                ((FragmentGestureTutorialBinding) viewDataBinding31).H.setVisibility(num2 != null ? 0 : 8);
                if (num2 != null) {
                    int iIntValue2 = num2.intValue();
                    ViewDataBinding viewDataBinding32 = twsGestureTutorialFragment.l0;
                    viewDataBinding32.getClass();
                    ((FragmentGestureTutorialBinding) viewDataBinding32).H.setText(iIntValue2);
                }
                return unit;
            default:
                ((MutexImpl) obj2).d(null);
                return unit;
        }
    }

    public /* synthetic */ d8(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }
}
