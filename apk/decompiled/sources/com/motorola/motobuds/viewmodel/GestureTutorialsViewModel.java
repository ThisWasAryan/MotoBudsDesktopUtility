package com.motorola.motobuds.viewmodel;

import android.media.MediaPlayer;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.api.AndroidBudsClient;
import com.motorola.budslib.kmp.models.BudsState;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudType;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.player.AppMediaPlayer;
import dagger.hilt.android.lifecycle.HiltViewModel;
import defpackage.e3;
import defpackage.y5;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltViewModel
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/viewmodel/GestureTutorialsViewModel;", "Landroidx/lifecycle/ViewModel;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureTutorialsViewModel extends ViewModel {
    public final AppMediaPlayer g;
    public final BudsFeatureManager h;
    public DeviceClientImpl i;
    public String j;
    public final MutableLiveData k;
    public final MutableLiveData l;
    public final MutableLiveData m;
    public final MutableLiveData n;
    public final MutableLiveData o;

    public GestureTutorialsViewModel(AppMediaPlayer appMediaPlayer, BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.g = appMediaPlayer;
        this.h = budsFeatureManager;
        this.j = "";
        MutableLiveData mutableLiveData = new MutableLiveData(TutorialState.Initial.a);
        this.k = mutableLiveData;
        this.l = mutableLiveData;
        this.m = new MutableLiveData(0);
        this.n = new MutableLiveData();
        this.o = new MutableLiveData(Boolean.FALSE);
        appMediaPlayer.d = MediaPlayer.create(appMediaPlayer.a, R.raw.gesture_tutorial_music);
    }

    public static final boolean o(GestureTutorialsViewModel gestureTutorialsViewModel, String str) {
        BudsFeatureManager budsFeatureManager = gestureTutorialsViewModel.h;
        if (str.length() == 0) {
            str = gestureTutorialsViewModel.j;
        }
        if (str.length() == 0 || budsFeatureManager.b(str) == BudType.OWS) {
            return false;
        }
        return budsFeatureManager.h(str, GestureType.LongPress.b) && budsFeatureManager.f(str, BudsFeature.ACTIVE_NOISE_CANCELLATION, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void n() {
        this.g.b();
    }

    public final void p(UserAction userAction, String str, String str2) {
        Integer numValueOf = Integer.valueOf(R.string.successful);
        MutableLiveData mutableLiveData = this.k;
        TutorialState tutorialState = (TutorialState) mutableLiveData.d();
        boolean z = userAction instanceof UserAction.SingleTapGesture;
        AppMediaPlayer appMediaPlayer = this.g;
        MutableLiveData mutableLiveData2 = this.n;
        if (z) {
            if (tutorialState instanceof TutorialState.SingleTapStep) {
                if (!((TutorialState.SingleTapStep) tutorialState).a) {
                    mutableLiveData.k(new TutorialState.SingleTapStep(true));
                    mutableLiveData2.k(numValueOf);
                    appMediaPlayer.a();
                    return;
                } else {
                    mutableLiveData2.k(null);
                    MediaPlayer mediaPlayer = appMediaPlayer.d;
                    if (mediaPlayer != null) {
                        mediaPlayer.pause();
                    }
                    mutableLiveData.k(new TutorialState.SingleTapStep(false));
                    BuildersKt.c(ViewModelKt.a(this), null, null, new GestureTutorialsViewModel$processUserAction$1(this, str2, str, null), 3);
                    return;
                }
            }
            return;
        }
        if (userAction instanceof UserAction.DoubleTapGesture) {
            if (tutorialState instanceof TutorialState.DoubleTapStep) {
                if (!((TutorialState.DoubleTapStep) tutorialState).a) {
                    mutableLiveData.k(new TutorialState.DoubleTapStep(true));
                    mutableLiveData2.k(numValueOf);
                    appMediaPlayer.a();
                    return;
                } else {
                    mutableLiveData2.k(null);
                    MediaPlayer mediaPlayer2 = appMediaPlayer.d;
                    if (mediaPlayer2 != null) {
                        mediaPlayer2.pause();
                    }
                    mutableLiveData.k(new TutorialState.DoubleTapStep(false));
                    BuildersKt.c(ViewModelKt.a(this), null, null, new GestureTutorialsViewModel$processUserAction$2(this, str2, str, null), 3);
                    return;
                }
            }
            return;
        }
        if (!(userAction instanceof UserAction.LongPressGesture)) {
            if (userAction instanceof UserAction.GestureFailed) {
                mutableLiveData2.k(Integer.valueOf(R.string.try_again));
                return;
            } else {
                y5.d();
                return;
            }
        }
        if (tutorialState instanceof TutorialState.LongPressStep) {
            TutorialState.LongPressStep longPressStep = (TutorialState.LongPressStep) tutorialState;
            boolean z2 = longPressStep.b;
            if (!longPressStep.a && !z2) {
                mutableLiveData.k(new TutorialState.LongPressStep(true, false));
            } else if (z2) {
                mutableLiveData.k(TutorialState.TutorialComplete.a);
                this.o.i(Boolean.TRUE);
            } else {
                mutableLiveData.k(new TutorialState.LongPressStep(false, true));
            }
            mutableLiveData2.k(numValueOf);
        }
    }

    public final void q(TutorialState tutorialState) {
        MutableLiveData mutableLiveData = this.k;
        if (mutableLiveData.d() instanceof TutorialState.Initial) {
            mutableLiveData.k(tutorialState);
        }
    }

    public final void r(String str, int i, int i2) {
        boolean z = Logger.a;
        e3.s(i, i2, "toggleIndex : ", " ", Logger.Companion.a());
        DeviceClientImpl deviceClientImpl = this.i;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        if (i == 2) {
            Log.e("DeviceClientImpl", "not support this toggle " + i);
        } else {
            if (i2 == 1 || i2 == 7 || i2 == 5 || i2 == 6 || i2 == 18) {
                AndroidBudsClient.c.a(deviceClientImpl.a).d(str, 255, i, i2);
                return;
            }
            Log.e("DeviceClientImpl", "not support this toggle config " + i2);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s(int i, String str) throws Throwable {
        Object obj;
        str.getClass();
        DeviceClientImpl deviceClientImpl = this.i;
        if (deviceClientImpl == null) {
            Intrinsics.f("mTwsBudsManager");
            throw null;
        }
        boolean z = i == 1;
        AndroidBudsClient androidBudsClientA = AndroidBudsClient.c.a(deviceClientImpl.a);
        Log.i("AndroidBudsClient", "setConfigState proxy called for device: " + str + ", enabled: " + z);
        Object obj2 = androidBudsClientA.b;
        synchronized (obj2) {
            try {
                BudsSession budsSessionB = androidBudsClientA.a.b(str);
                if (budsSessionB != null) {
                    BudsLogger.a(budsSessionB.b, "setDemoMode requested: " + z);
                    budsSessionB.d.s(0, z ? 1 : 0);
                    MutableStateFlow mutableStateFlow = budsSessionB.h;
                    while (true) {
                        Object value = mutableStateFlow.getValue();
                        Object obj3 = obj2;
                        try {
                            boolean z2 = z;
                            obj = obj3;
                            try {
                                if (mutableStateFlow.c(value, BudsState.a((BudsState) value, null, null, null, null, false, null, null, null, null, null, null, 0, false, false, false, false, false, false, false, false, false, false, false, false, false, 0, 0, false, false, false, false, null, null, false, z2, 0, null, null, null, null, null, 0, null, 0, false, null, -1, 131063))) {
                                    break;
                                }
                                obj2 = obj;
                                z = z2 ? 1 : 0;
                            } catch (Throwable th) {
                                th = th;
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            obj = obj3;
                        }
                    }
                } else {
                    obj = obj2;
                }
                boolean z3 = Logger.a;
                Log.d(Logger.Companion.a(), "startStopDemoMode : " + ((Object) 0) + ", 0 for success and 1 for failure");
            } catch (Throwable th3) {
                th = th3;
                obj = obj2;
            }
        }
    }
}
