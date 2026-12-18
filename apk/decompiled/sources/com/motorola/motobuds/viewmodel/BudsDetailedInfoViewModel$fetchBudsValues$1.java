package com.motorola.motobuds.viewmodel;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.google.gson.Gson;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BatteryDetails;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.EqualizerCustomSettings;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.HardwareDetails;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.budslib.kmp.sdk.constant.EqualiserBandUnit;
import com.motorola.budslib.kmp.sdk.constant.UserSetEqualiserUnit;
import com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CaseRecordingConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.ConversationAwarenessConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CrystalTalkConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DangerDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.DualConnectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.EqualiserConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.GameModeConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.HiResConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InCaseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.NoiseConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig;
import com.motorola.budslib.kmp.sdk.constant.infos.BudsInfo;
import com.motorola.budslib.kmp.sdk.constant.infos.ChargeStatus;
import com.motorola.budslib.kmp.sdk.constant.infos.PrimaryEarbud;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.common.BLEAddressUtils;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.metrics.BudsStats;
import defpackage.e3;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.SharedFlowImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1", f = "BudsDetailedInfoViewModel.kt", l = {1001, 1245, 1253, 1259, 1288, 1290, 1315}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class BudsDetailedInfoViewModel$fetchBudsValues$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public BudsEntity j;
    public BatteryDetails k;
    public String l;
    public HardwareDetails m;
    public AdaptationStatusConfig n;
    public InEarStatusConfig o;
    public InEarDetectionConfig p;
    public BudsEntity q;
    public BudsEntity r;
    public String s;
    public FirmwareEntity t;
    public int u;
    public final /* synthetic */ BudsDetailedInfoViewModel v;

    /* JADX INFO: renamed from: com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1$1", f = "BudsDetailedInfoViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ BudsDetailedInfoViewModel j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
            super(2, continuation);
            this.j = budsDetailedInfoViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.j, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            this.j.S(0);
            return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$fetchBudsValues$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
        super(2, continuation);
        this.v = budsDetailedInfoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$fetchBudsValues$1(this.v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BudsDetailedInfoViewModel$fetchBudsValues$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:129:0x0510  */
    /* JADX WARN: Code duplicated, block: B:135:0x0525  */
    /* JADX WARN: Code duplicated, block: B:140:0x0574  */
    /* JADX WARN: Code duplicated, block: B:142:0x0595  */
    /* JADX WARN: Code duplicated, block: B:145:0x059b  */
    /* JADX WARN: Code duplicated, block: B:147:0x05a5  */
    /* JADX WARN: Code duplicated, block: B:150:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:152:0x05f1  */
    /* JADX WARN: Code duplicated, block: B:153:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:155:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:158:0x061f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0622  */
    /* JADX WARN: Code duplicated, block: B:162:0x0628  */
    /* JADX WARN: Code duplicated, block: B:164:0x0640  */
    /* JADX WARN: Code duplicated, block: B:165:0x0642  */
    /* JADX WARN: Code duplicated, block: B:167:0x0655  */
    /* JADX WARN: Code duplicated, block: B:170:0x067b  */
    /* JADX WARN: Code duplicated, block: B:171:0x067e  */
    /* JADX WARN: Code duplicated, block: B:173:0x0682  */
    /* JADX WARN: Code duplicated, block: B:175:0x06a4  */
    /* JADX WARN: Code duplicated, block: B:176:0x06a6  */
    /* JADX WARN: Code duplicated, block: B:178:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:181:0x06da  */
    /* JADX WARN: Code duplicated, block: B:182:0x06dd  */
    /* JADX WARN: Code duplicated, block: B:185:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:187:0x0707  */
    /* JADX WARN: Code duplicated, block: B:188:0x070a  */
    /* JADX WARN: Code duplicated, block: B:191:0x0719  */
    /* JADX WARN: Code duplicated, block: B:192:0x071b  */
    /* JADX WARN: Code duplicated, block: B:194:0x0729  */
    /* JADX WARN: Code duplicated, block: B:197:0x0765  */
    /* JADX WARN: Code duplicated, block: B:198:0x0767  */
    /* JADX WARN: Code duplicated, block: B:201:0x078c  */
    /* JADX WARN: Code duplicated, block: B:202:0x07a3  */
    /* JADX WARN: Code duplicated, block: B:205:0x07cb  */
    /* JADX WARN: Code duplicated, block: B:206:0x07ce  */
    /* JADX WARN: Code duplicated, block: B:209:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:211:0x07ec  */
    /* JADX WARN: Code duplicated, block: B:212:0x07ef  */
    /* JADX WARN: Code duplicated, block: B:215:0x07fe  */
    /* JADX WARN: Code duplicated, block: B:216:0x0800  */
    /* JADX WARN: Code duplicated, block: B:218:0x080e  */
    /* JADX WARN: Code duplicated, block: B:221:0x0830  */
    /* JADX WARN: Code duplicated, block: B:223:0x0848  */
    /* JADX WARN: Code duplicated, block: B:224:0x084b  */
    /* JADX WARN: Code duplicated, block: B:227:0x085a  */
    /* JADX WARN: Code duplicated, block: B:228:0x085c  */
    /* JADX WARN: Code duplicated, block: B:230:0x086a  */
    /* JADX WARN: Code duplicated, block: B:233:0x0890  */
    /* JADX WARN: Code duplicated, block: B:234:0x0893  */
    /* JADX WARN: Code duplicated, block: B:236:0x0897  */
    /* JADX WARN: Code duplicated, block: B:238:0x08b9  */
    /* JADX WARN: Code duplicated, block: B:239:0x08bc  */
    /* JADX WARN: Code duplicated, block: B:242:0x08cb  */
    /* JADX WARN: Code duplicated, block: B:243:0x08cd  */
    /* JADX WARN: Code duplicated, block: B:245:0x08db  */
    /* JADX WARN: Code duplicated, block: B:248:0x08ff  */
    /* JADX WARN: Code duplicated, block: B:249:0x0902  */
    /* JADX WARN: Code duplicated, block: B:251:0x0906  */
    /* JADX WARN: Code duplicated, block: B:253:0x0928  */
    /* JADX WARN: Code duplicated, block: B:254:0x092b  */
    /* JADX WARN: Code duplicated, block: B:257:0x093a  */
    /* JADX WARN: Code duplicated, block: B:258:0x093c  */
    /* JADX WARN: Code duplicated, block: B:260:0x094a  */
    /* JADX WARN: Code duplicated, block: B:263:0x096e  */
    /* JADX WARN: Code duplicated, block: B:264:0x0971  */
    /* JADX WARN: Code duplicated, block: B:266:0x0975  */
    /* JADX WARN: Code duplicated, block: B:268:0x0997  */
    /* JADX WARN: Code duplicated, block: B:269:0x0999  */
    /* JADX WARN: Code duplicated, block: B:271:0x09a7  */
    /* JADX WARN: Code duplicated, block: B:274:0x09cd  */
    /* JADX WARN: Code duplicated, block: B:275:0x09d0  */
    /* JADX WARN: Code duplicated, block: B:277:0x09d4  */
    /* JADX WARN: Code duplicated, block: B:279:0x09e8  */
    /* JADX WARN: Code duplicated, block: B:280:0x09eb  */
    /* JADX WARN: Code duplicated, block: B:283:0x09fa  */
    /* JADX WARN: Code duplicated, block: B:284:0x09fd  */
    /* JADX WARN: Code duplicated, block: B:287:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:288:0x0a10  */
    /* JADX WARN: Code duplicated, block: B:290:0x0a16  */
    /* JADX WARN: Code duplicated, block: B:293:0x0a46  */
    /* JADX WARN: Code duplicated, block: B:294:0x0a49  */
    /* JADX WARN: Code duplicated, block: B:296:0x0a4d  */
    /* JADX WARN: Code duplicated, block: B:298:0x0a61  */
    /* JADX WARN: Code duplicated, block: B:299:0x0a64  */
    /* JADX WARN: Code duplicated, block: B:302:0x0a73  */
    /* JADX WARN: Code duplicated, block: B:303:0x0a76  */
    /* JADX WARN: Code duplicated, block: B:306:0x0a87  */
    /* JADX WARN: Code duplicated, block: B:307:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:309:0x0a8f  */
    /* JADX WARN: Code duplicated, block: B:312:0x0abb  */
    /* JADX WARN: Code duplicated, block: B:314:0x0acf  */
    /* JADX WARN: Code duplicated, block: B:315:0x0ad2  */
    /* JADX WARN: Code duplicated, block: B:318:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:319:0x0ae3  */
    /* JADX WARN: Code duplicated, block: B:322:0x0af3  */
    /* JADX WARN: Code duplicated, block: B:326:0x0afa  */
    /* JADX WARN: Code duplicated, block: B:329:0x0b0b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:330:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:332:0x0b11  */
    /* JADX WARN: Code duplicated, block: B:335:0x0b16  */
    /* JADX WARN: Code duplicated, block: B:336:0x0b18  */
    /* JADX WARN: Code duplicated, block: B:337:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:338:0x0b1c  */
    /* JADX WARN: Code duplicated, block: B:341:0x0b2e  */
    /* JADX WARN: Code duplicated, block: B:342:0x0b30  */
    /* JADX WARN: Code duplicated, block: B:344:0x0b36  */
    /* JADX WARN: Code duplicated, block: B:347:0x0b66  */
    /* JADX WARN: Code duplicated, block: B:348:0x0b69  */
    /* JADX WARN: Code duplicated, block: B:350:0x0b6d  */
    /* JADX WARN: Code duplicated, block: B:352:0x0b81  */
    /* JADX WARN: Code duplicated, block: B:353:0x0b84  */
    /* JADX WARN: Code duplicated, block: B:356:0x0b95  */
    /* JADX WARN: Code duplicated, block: B:357:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:360:0x0bab  */
    /* JADX WARN: Code duplicated, block: B:361:0x0bad  */
    /* JADX WARN: Code duplicated, block: B:363:0x0bb3  */
    /* JADX WARN: Code duplicated, block: B:366:0x0bf6  */
    /* JADX WARN: Code duplicated, block: B:368:0x0c2a  */
    /* JADX WARN: Code duplicated, block: B:371:0x0c32  */
    /* JADX WARN: Code duplicated, block: B:372:0x0c35  */
    /* JADX WARN: Code duplicated, block: B:376:0x0c45  */
    /* JADX WARN: Code duplicated, block: B:377:0x0c47  */
    /* JADX WARN: Code duplicated, block: B:379:0x0c62  */
    /* JADX WARN: Code duplicated, block: B:383:0x0ca0  */
    /* JADX WARN: Code duplicated, block: B:386:0x0ca6  */
    /* JADX WARN: Code duplicated, block: B:390:0x0cec  */
    /* JADX WARN: Code duplicated, block: B:393:0x0d0f  */
    /* JADX WARN: Code duplicated, block: B:397:0x0d3e A[PHI: r0 r1 r2 r4 r5 r6 r7 r8 r14 r15 r16
  0x0d3e: PHI (r0v150 java.lang.String) = (r0v147 java.lang.String), (r0v151 java.lang.String) binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r1v108 java.lang.Object) = (r1v107 java.lang.Object), (r1v113 java.lang.Object) binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r2v101 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1) = 
  (r2v96 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1)
  (r2v103 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r4v64 com.motorola.buds.core.database.entities.BudsEntity) = 
  (r4v63 com.motorola.buds.core.database.entities.BudsEntity)
  (r4v67 com.motorola.buds.core.database.entities.BudsEntity)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r5v87 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig) = 
  (r5v84 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig)
  (r5v91 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r6v32 kotlin.coroutines.intrinsics.CoroutineSingletons) = (r6v30 kotlin.coroutines.intrinsics.CoroutineSingletons), (r6v34 kotlin.coroutines.intrinsics.CoroutineSingletons) binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r7v37 com.motorola.buds.core.database.entities.HardwareDetails) = 
  (r7v34 com.motorola.buds.core.database.entities.HardwareDetails)
  (r7v38 com.motorola.buds.core.database.entities.HardwareDetails)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r8v30 java.lang.String) = (r8v28 java.lang.String), (r8v37 java.lang.String) binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r14v60 com.motorola.buds.core.database.entities.BatteryDetails) = 
  (r14v58 com.motorola.buds.core.database.entities.BatteryDetails)
  (r14v61 com.motorola.buds.core.database.entities.BatteryDetails)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r15v34 com.motorola.buds.core.database.entities.BudsEntity) = 
  (r15v32 com.motorola.buds.core.database.entities.BudsEntity)
  (r15v35 com.motorola.buds.core.database.entities.BudsEntity)
 binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]
  0x0d3e: PHI (r16v8 boolean) = (r16v6 boolean), (r16v9 boolean) binds: [B:395:0x0d3a, B:10:0x0052] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:399:0x0d42  */
    /* JADX WARN: Code duplicated, block: B:402:0x0d6a  */
    /* JADX WARN: Code duplicated, block: B:405:0x0d82  */
    /* JADX WARN: Code duplicated, block: B:408:0x0d9b  */
    /* JADX WARN: Code duplicated, block: B:411:0x0dae  */
    /* JADX WARN: Code duplicated, block: B:413:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:414:0x0dbc  */
    /* JADX WARN: Code duplicated, block: B:417:0x0dc3  */
    /* JADX WARN: Code duplicated, block: B:422:0x0ddf  */
    /* JADX WARN: Code duplicated, block: B:424:0x0de6  */
    /* JADX WARN: Code duplicated, block: B:425:0x0deb  */
    /* JADX WARN: Code duplicated, block: B:430:0x0e16  */
    /* JADX WARN: Code duplicated, block: B:433:0x0e24  */
    /* JADX WARN: Code duplicated, block: B:436:0x0e4a A[PHI: r0 r2 r3 r4 r5 r6
  0x0e4a: PHI (r0v154 java.lang.String) = (r0v152 java.lang.String), (r0v152 java.lang.String), (r0v173 java.lang.String) binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0e4a: PHI (r2v107 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1) = 
  (r2v104 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1)
  (r2v104 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1)
  (r2v109 com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$fetchBudsValues$1)
 binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0e4a: PHI (r3v136 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig) = 
  (r3v134 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig)
  (r3v134 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig)
  (r3v139 com.motorola.budslib.kmp.sdk.constant.configs.AdaptationStatusConfig)
 binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0e4a: PHI (r4v70 com.motorola.buds.core.database.entities.HardwareDetails) = 
  (r4v68 com.motorola.buds.core.database.entities.HardwareDetails)
  (r4v68 com.motorola.buds.core.database.entities.HardwareDetails)
  (r4v74 com.motorola.buds.core.database.entities.HardwareDetails)
 binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0e4a: PHI (r5v97 com.motorola.buds.core.database.entities.BatteryDetails) = 
  (r5v92 com.motorola.buds.core.database.entities.BatteryDetails)
  (r5v92 com.motorola.buds.core.database.entities.BatteryDetails)
  (r5v98 com.motorola.buds.core.database.entities.BatteryDetails)
 binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]
  0x0e4a: PHI (r6v38 kotlin.coroutines.intrinsics.CoroutineSingletons) = 
  (r6v35 kotlin.coroutines.intrinsics.CoroutineSingletons)
  (r6v35 kotlin.coroutines.intrinsics.CoroutineSingletons)
  (r6v40 kotlin.coroutines.intrinsics.CoroutineSingletons)
 binds: [B:432:0x0e22, B:434:0x0e46, B:7:0x0023] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:443:0x0e56  */
    /* JADX WARN: Code duplicated, block: B:445:0x0e74  */
    /* JADX WARN: Code duplicated, block: B:446:0x0e7b  */
    /* JADX WARN: Code duplicated, block: B:449:0x0eb0 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:456:0x0eec  */
    /* JADX WARN: Code duplicated, block: B:459:0x0f11  */
    /* JADX WARN: Code duplicated, block: B:463:0x0f29 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:469:0x0f47  */
    /* JADX WARN: Code duplicated, block: B:46:0x021e  */
    /* JADX WARN: Code duplicated, block: B:51:0x022f  */
    /* JADX WARN: Code duplicated, block: B:53:0x0233  */
    /* JADX WARN: Instruction removed from duplicated block: B:150:0x05d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:173:0x0682, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:185:0x06e3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:236:0x0897, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:251:0x0906, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:266:0x0975, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:366:0x0bf6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:446:0x0e7b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [int] */
    /* JADX WARN: Type inference failed for: r0v101 */
    /* JADX WARN: Type inference failed for: r0v104 */
    /* JADX WARN: Type inference failed for: r0v105, types: [int] */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v109, types: [int] */
    /* JADX WARN: Type inference failed for: r0v110 */
    /* JADX WARN: Type inference failed for: r0v113 */
    /* JADX WARN: Type inference failed for: r0v114, types: [int] */
    /* JADX WARN: Type inference failed for: r0v115 */
    /* JADX WARN: Type inference failed for: r0v181 */
    /* JADX WARN: Type inference failed for: r0v182 */
    /* JADX WARN: Type inference failed for: r0v183 */
    /* JADX WARN: Type inference failed for: r0v184 */
    /* JADX WARN: Type inference failed for: r0v185 */
    /* JADX WARN: Type inference failed for: r0v186 */
    /* JADX WARN: Type inference failed for: r0v187 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25, types: [com.motorola.budslib.kmp.sdk.constant.configs.VolumeBoostConfig] */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v37, types: [com.motorola.budslib.kmp.sdk.constant.configs.LeAudioConfig] */
    /* JADX WARN: Type inference failed for: r0v48 */
    /* JADX WARN: Type inference failed for: r0v49, types: [com.motorola.budslib.kmp.sdk.constant.configs.AutoVolumeConfig] */
    /* JADX WARN: Type inference failed for: r0v55 */
    /* JADX WARN: Type inference failed for: r0v56, types: [com.motorola.budslib.kmp.sdk.constant.configs.BassEnhancementConfig] */
    /* JADX WARN: Type inference failed for: r0v69 */
    /* JADX WARN: Type inference failed for: r0v70, types: [com.motorola.budslib.kmp.sdk.constant.configs.MaxVolumeProtectionConfig] */
    /* JADX WARN: Type inference failed for: r0v76 */
    /* JADX WARN: Type inference failed for: r0v77, types: [com.motorola.budslib.kmp.sdk.constant.configs.BoostVoiceStronglyConfig] */
    /* JADX WARN: Type inference failed for: r0v88 */
    /* JADX WARN: Type inference failed for: r0v89, types: [com.motorola.budslib.kmp.sdk.constant.configs.LeakageCompensationConfig] */
    /* JADX WARN: Type inference failed for: r0v99 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [int] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r12v0, types: [androidx.lifecycle.ViewModel, com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel] */
    /* JADX WARN: Type inference failed for: r1v110, types: [com.motorola.buds.core.database.entities.FirmwareEntity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v114, types: [com.motorola.buds.core.database.entities.FirmwareEntity, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v116 */
    /* JADX WARN: Type inference failed for: r1v136 */
    /* JADX WARN: Type inference failed for: r1v137 */
    /* JADX WARN: Type inference failed for: r1v138 */
    /* JADX WARN: Type inference failed for: r3v142 */
    /* JADX WARN: Type inference failed for: r3v62 */
    /* JADX WARN: Type inference failed for: r3v63, types: [int] */
    /* JADX WARN: Type inference failed for: r3v66 */
    /* JADX WARN: Type inference failed for: r3v67, types: [int] */
    /* JADX WARN: Type inference failed for: r3v69 */
    /* JADX WARN: Type inference failed for: r3v70 */
    /* JADX WARN: Type inference failed for: r3v71 */
    /* JADX WARN: Type inference failed for: r4v31, types: [com.motorola.buds.core.database.entities.BudsEntity, com.motorola.budslib.kmp.sdk.constant.configs.InEarDetectionConfig, com.motorola.budslib.kmp.sdk.constant.configs.InEarStatusConfig] */
    /* JADX WARN: Type inference failed for: r7v42, types: [com.motorola.buds.core.database.BudsDatabaseManager] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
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
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        HiResConfig hiResConfig;
        boolean z;
        BudsEntity budsEntityA;
        BatteryDetails batteryDetailsH;
        HardwareDetails hardwareDetailsU;
        String str;
        AdaptationStatusConfig adaptationStatusConfig;
        InEarStatusConfig inEarStatusConfigW;
        InEarDetectionConfig inEarDetectionConfigV;
        CoroutineSingletons coroutineSingletons;
        BudsEntity budsEntity;
        BatteryDetails batteryDetails;
        int c;
        String str2;
        boolean z2;
        BudsEntity budsEntity2;
        String str3;
        HardwareDetails hardwareDetails;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        MutableLiveData mutableLiveData7;
        MutableLiveData mutableLiveData8;
        InCaseConfig inCaseConfigJ;
        BudsConfig budsConfigM;
        HiResConfig hiResConfig2;
        int c2;
        BudsConfig budsConfigM2;
        BudsConfig budsConfig;
        int c3;
        BudsConfig budsConfigM3;
        ?? r0;
        int c4;
        DualConnectionConfig dualConnectionConfigS;
        boolean z3;
        DangerDetectionConfig dangerDetectionConfigR;
        BudsConfig budsConfigM4;
        ?? r1;
        int c5;
        CrystalTalkConfig crystalTalkConfigP;
        int c6;
        BudsConfig budsConfigM5;
        ?? r2;
        int c7;
        BudsConfig budsConfigM6;
        ?? r3;
        int c8;
        BudsConfig budsConfigM7;
        BudsConfig budsConfig2;
        int c9;
        BudsConfig budsConfigM8;
        ?? r4;
        BudsConfig budsConfigM9;
        ?? r5;
        ConversationAwarenessConfig conversationAwarenessConfigO;
        BudsConfig budsConfigM10;
        ?? r6;
        AudioSharingConfig audioSharingConfigF;
        Integer numG;
        int c10;
        BudsDetailedInfoViewModel$fetchBudsValues$1 budsDetailedInfoViewModel$fetchBudsValues$1;
        BatteryDetails batteryDetails2;
        String str4;
        HardwareDetails hardwareDetails2;
        AdaptationStatusConfig adaptationStatusConfig2;
        Object objC;
        BatteryDetails batteryDetails3;
        String str5;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        ?? r7;
        boolean z9;
        boolean z10;
        int i;
        ?? r8;
        int i2;
        ?? r9;
        ?? r10;
        boolean z11;
        boolean z12;
        ?? r11;
        boolean z13;
        boolean z14;
        ?? r12;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        boolean z30;
        boolean z31;
        ScanBudsEntity scanBudsEntity;
        Object objA;
        HardwareDetails hardwareDetails3;
        String personalizedName;
        AdaptationStatusConfig adaptationStatusConfig3;
        BatteryDetails batteryDetails4;
        BudsEntity budsEntity3;
        BudsEntity budsEntity4;
        String fwVersion;
        Object objB;
        FirmwareEntity firmwareEntity;
        ?? A;
        int i3;
        int ancMode;
        BudsDatabaseManager budsDatabaseManagerC;
        AdaptationStatusConfig adaptationStatusConfig4;
        BatteryDetails batteryDetails5;
        Integer numD0;
        ?? IntValue;
        ?? r13;
        HardwareDetails hardwareDetails4;
        ?? C;
        float f;
        BudsStats budsStats;
        BluetoothDevice bluetoothDeviceB;
        AdaptationStatusConfig adaptationStatusConfig5;
        MotoBudsModel motoBudsModelD;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.f;
        int i4 = this.u;
        ?? r14 = this.v;
        switch (i4) {
            case 0:
                hiResConfig = null;
                z = false;
                ResultKt.b(obj);
                DeviceClientImpl deviceClientImplE = r14.E();
                MutableLiveData mutableLiveData9 = r14.x;
                MutableLiveData mutableLiveData10 = r14.z;
                MutableLiveData mutableLiveData11 = r14.A;
                MutableLiveData mutableLiveData12 = r14.k;
                Gson gson = r14.h1;
                String address = r14.B().getAddress();
                address.getClass();
                BudsInfo budsInfoK = deviceClientImplE.k(10, address);
                HashMap map = (HashMap) r14.i1.d();
                if (map != null) {
                    map.put(r14.B().getAddress(), budsInfoK);
                }
                BudsEntity.INSTANCE.getClass();
                budsEntityA = BudsEntity.Companion.a();
                DeviceClientImpl deviceClientImplE2 = r14.E();
                String address2 = r14.B().getAddress();
                address2.getClass();
                PrimaryEarbud primaryEarbudY = deviceClientImplE2.y(address2);
                budsEntityA.setPrimaryBud(primaryEarbudY != null ? primaryEarbudY.a : -1);
                String address3 = r14.B().getAddress();
                address3.getClass();
                budsEntityA.setBrEdrAddress(address3);
                String strA = BLEAddressUtils.a(r14.B().getAddress());
                strA.getClass();
                budsEntityA.setBleAddress(strA);
                DeviceClientImpl deviceClientImplE3 = r14.E();
                String address4 = r14.B().getAddress();
                address4.getClass();
                batteryDetailsH = deviceClientImplE3.h(address4);
                Log.d(BudsDetailedInfoViewModel.D1, "batteryInfo: " + batteryDetailsH);
                BudsDetailedInfoViewModel.s(r14, batteryDetailsH);
                String strG = gson.g(batteryDetailsH);
                strG.getClass();
                budsEntityA.setBatteryInfo(strG);
                DeviceClientImpl deviceClientImplE4 = r14.E();
                String address5 = r14.B().getAddress();
                address5.getClass();
                BudsInfo budsInfoK2 = deviceClientImplE4.k(4, address5);
                ChargeStatus chargeStatus = budsInfoK2 instanceof ChargeStatus ? (ChargeStatus) budsInfoK2 : null;
                if (chargeStatus != null) {
                    e3.y("chargeInfo : ", chargeStatus.a, BudsDetailedInfoViewModel.D1);
                    int i5 = chargeStatus.a;
                    MutableLiveData mutableLiveData13 = r14.C;
                    if (i5 == 1) {
                        mutableLiveData13.i(Boxing.a(true));
                    } else {
                        mutableLiveData13.i(Boxing.a(false));
                    }
                    e3.y("left bud chargeInfo : ", chargeStatus.b, BudsDetailedInfoViewModel.D1);
                    int i6 = chargeStatus.b;
                    MutableLiveData mutableLiveData14 = r14.D;
                    if (i6 == 1) {
                        mutableLiveData14.i(Boxing.a(true));
                    } else {
                        mutableLiveData14.i(Boxing.a(false));
                    }
                    e3.y("right bud chargeInfo : ", chargeStatus.c, BudsDetailedInfoViewModel.D1);
                    int i7 = chargeStatus.c;
                    MutableLiveData mutableLiveData15 = r14.E;
                    if (i7 == 1) {
                        mutableLiveData15.i(Boxing.a(true));
                    } else {
                        mutableLiveData15.i(Boxing.a(false));
                    }
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to get charging status");
                }
                String alias = r14.B().getAlias();
                if (alias == null) {
                    alias = r14.B().getName();
                    if (alias != null || StringsKt.B(alias)) {
                        alias = null;
                    }
                    if (alias == null) {
                        alias = "";
                    }
                } else {
                    if (StringsKt.B(alias)) {
                        alias = null;
                    }
                    if (alias == null) {
                        alias = r14.B().getName();
                        if (alias != null) {
                            alias = null;
                        } else {
                            alias = null;
                        }
                        if (alias == null) {
                            alias = "";
                        }
                    }
                }
                DeviceClientImpl deviceClientImplE5 = r14.E();
                String address6 = r14.B().getAddress();
                address6.getClass();
                hardwareDetailsU = deviceClientImplE5.u(address6);
                r14.e1 = hardwareDetailsU;
                str = "";
                Log.d(BudsDetailedInfoViewModel.D1, "hardware info: " + r14.e1);
                String strG2 = gson.g(hardwareDetailsU);
                strG2.getClass();
                budsEntityA.setHardwareInfo(strG2);
                DeviceClientImpl deviceClientImplE6 = r14.E();
                String address7 = r14.B().getAddress();
                address7.getClass();
                NoiseConfig noiseConfigE = deviceClientImplE6.e(address7);
                if (noiseConfigE != null) {
                    e3.s(noiseConfigE.c, noiseConfigE.b, "noiseConfig : type = ", ", mode = ", BudsDetailedInfoViewModel.D1);
                    budsEntityA.setAncType(noiseConfigE.c);
                    budsEntityA.setAncMode(noiseConfigE.b);
                    int i8 = noiseConfigE.c;
                    if (i8 != 0) {
                        MotoBudsPreferencesManager motoBudsPreferencesManager = r14.m;
                        if (motoBudsPreferencesManager == null) {
                            Intrinsics.f("mMotoBudsPreferencesManager");
                            throw null;
                        }
                        motoBudsPreferencesManager.f().edit().putInt("last_used_anc_type", i8).apply();
                    }
                    mutableLiveData12.i(new BudsDetailedInfoViewModel.AncState(noiseConfigE.b, i8));
                    mutableLiveData11.i(Boxing.a(r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null) && noiseConfigE.b == 1 && noiseConfigE.c == 3));
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch noise config values");
                    budsEntityA.setAncType(-1);
                    budsEntityA.setAncMode(-1);
                    mutableLiveData12.i(new BudsDetailedInfoViewModel.AncState(-1, -1));
                    mutableLiveData11.i(Boxing.a(false));
                }
                DeviceClientImpl deviceClientImplE7 = r14.E();
                String address8 = r14.B().getAddress();
                address8.getClass();
                BudsConfig budsConfigM11 = deviceClientImplE7.m(2, address8);
                if (budsConfigM11 != null) {
                    AdaptationStatusConfig adaptationStatusConfig6 = new AdaptationStatusConfig();
                    adaptationStatusConfig6.b(budsConfigM11.g());
                    adaptationStatusConfig = adaptationStatusConfig6;
                } else {
                    adaptationStatusConfig = null;
                }
                if (adaptationStatusConfig != null) {
                    Log.d(BudsDetailedInfoViewModel.D1, "adaptiveConfig : " + adaptationStatusConfig.getC());
                    e3.y("adaptiveConfig schemePresent: ", adaptationStatusConfig.b, BudsDetailedInfoViewModel.D1);
                    mutableLiveData10.i(Boxing.a(adaptationStatusConfig.b == 1));
                    mutableLiveData9.i(Boxing.a(adaptationStatusConfig.getC() == 1));
                    if (adaptationStatusConfig.b == 1) {
                        r14.y.i(Boxing.b(2));
                    }
                    budsEntityA.setAdaptionStatus(adaptationStatusConfig.getC());
                    budsEntityA.setAdaptionSchemeStatus(adaptationStatusConfig.b);
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch adaptation config values");
                    budsEntityA.setAdaptionStatus(-1);
                    budsEntityA.setAdaptionSchemeStatus(-1);
                    mutableLiveData10.i(Boxing.a(false));
                    mutableLiveData9.i(Boxing.a(false));
                }
                DeviceClientImpl deviceClientImplE8 = r14.E();
                String address9 = r14.B().getAddress();
                address9.getClass();
                EqualiserConfig equaliserConfigQ = deviceClientImplE8.q(address9);
                String strValueOf = String.valueOf(equaliserConfigQ != null ? Boxing.b(equaliserConfigQ.e) : null);
                Log.d(BudsDetailedInfoViewModel.D1, "equaliserConfigString ".concat(strValueOf));
                budsEntityA.setEqualiserConfig(strValueOf);
                String str6 = BudsDetailedInfoViewModel.D1;
                DeviceClientImpl deviceClientImplE9 = r14.E();
                String address10 = r14.B().getAddress();
                address10.getClass();
                EqualiserConfig equaliserConfigQ2 = deviceClientImplE9.q(address10);
                List list = equaliserConfigQ2 != null ? equaliserConfigQ2.g : null;
                ArrayList arrayList = list != null ? new ArrayList(list.size()) : null;
                if (list != null) {
                    arrayList = new ArrayList(list.size());
                    Log.d(str6, "User set equaliser unit list size " + list.size());
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        ArrayList arrayList2 = ((UserSetEqualiserUnit) it.next()).e;
                        int size = arrayList2.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Object obj2 = arrayList2.get(i9);
                            i9++;
                            EqualiserBandUnit equaliserBandUnit = (EqualiserBandUnit) obj2;
                            Log.d(str6, "User set equaliser unit Band gain " + equaliserBandUnit.b);
                            arrayList.add(Float.valueOf(equaliserBandUnit.b));
                            it = it;
                        }
                    }
                } else {
                    Log.e(str6, "User set equaliser unit list null");
                }
                String strG3 = (arrayList == null || arrayList.isEmpty()) ? null : r14.h1.g(new EqualizerCustomSettings(arrayList));
                if (strG3 == null) {
                    strG3 = str;
                }
                budsEntityA.setEqualiserCustom(strG3);
                DeviceClientImpl deviceClientImplE10 = r14.E();
                String address11 = r14.B().getAddress();
                address11.getClass();
                inEarStatusConfigW = deviceClientImplE10.w(address11);
                DeviceClientImpl deviceClientImplE11 = r14.E();
                String address12 = r14.B().getAddress();
                address12.getClass();
                inEarDetectionConfigV = deviceClientImplE11.v(address12);
                if (inEarStatusConfigW != null) {
                    Log.d(BudsDetailedInfoViewModel.D1, "in-ear config : " + inEarStatusConfigW.getC());
                    SharedFlowImpl sharedFlowImpl = r14.j0;
                    this.j = budsEntityA;
                    this.k = batteryDetailsH;
                    this.l = alias;
                    this.m = hardwareDetailsU;
                    this.n = adaptationStatusConfig;
                    this.o = inEarStatusConfigW;
                    this.p = inEarDetectionConfigV;
                    this.q = budsEntityA;
                    z2 = true;
                    this.u = 1;
                    coroutineSingletons = coroutineSingletons2;
                    if (sharedFlowImpl.emit(inEarStatusConfigW, this) != coroutineSingletons) {
                        budsEntity2 = budsEntityA;
                        str3 = alias;
                        hardwareDetails = hardwareDetailsU;
                        MutableLiveData mutableLiveData16 = r14.B;
                        if (inEarDetectionConfigV == null && inEarDetectionConfigV.getC() == z2) {
                            z30 = z2;
                        } else {
                            z30 = z;
                        }
                        mutableLiveData16.i(Boxing.a(z30));
                        MutableLiveData mutableLiveData17 = r14.h0;
                        if (inEarStatusConfigW.b == z2 || inEarStatusConfigW.c != z2) {
                            z31 = z;
                        } else {
                            z31 = true;
                        }
                        mutableLiveData17.i(Boxing.a(z31));
                        String str7 = str3;
                        c = inEarStatusConfigW.getC();
                        batteryDetails = batteryDetailsH;
                        str2 = str7;
                        budsEntity = budsEntity2;
                        hardwareDetailsU = hardwareDetails;
                        budsEntityA.setInEarConfig(c);
                        DeviceClientImpl deviceClientImplE12 = r14.E();
                        mutableLiveData = r14.T;
                        mutableLiveData2 = r14.X;
                        mutableLiveData3 = r14.J0;
                        mutableLiveData4 = r14.W;
                        mutableLiveData5 = r14.I0;
                        mutableLiveData6 = r14.V;
                        mutableLiveData7 = r14.H0;
                        CoroutineSingletons coroutineSingletons3 = coroutineSingletons;
                        mutableLiveData8 = r14.U;
                        AdaptationStatusConfig adaptationStatusConfig7 = adaptationStatusConfig;
                        String address13 = r14.B().getAddress();
                        address13.getClass();
                        inCaseConfigJ = deviceClientImplE12.j(address13);
                        if (inCaseConfigJ != null) {
                            e3.s(inCaseConfigJ.b, inCaseConfigJ.c, "in-case info : ", ",", BudsDetailedInfoViewModel.D1);
                            r14.k0.i(inCaseConfigJ);
                            MutableLiveData mutableLiveData18 = r14.i0;
                            if (inCaseConfigJ.b == 1 || inCaseConfigJ.c != 1) {
                                z29 = z;
                            } else {
                                z29 = true;
                            }
                            mutableLiveData18.i(Boxing.a(z29));
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch in-case config values");
                        }
                        DeviceClientImpl deviceClientImplE13 = r14.E();
                        String address14 = r14.B().getAddress();
                        address14.getClass();
                        r14.f1 = deviceClientImplE13.l(address14);
                        budsEntity.setChannelId(r14.f1);
                        if (r14.f1 != -1) {
                            Log.d(BudsDetailedInfoViewModel.D1, "Is Indian Sku : " + r14.Z);
                            MutableLiveData mutableLiveData19 = r14.Z;
                            if (r14.f1 == 1) {
                                z28 = true;
                            } else {
                                z28 = z;
                            }
                            mutableLiveData19.i(Boxing.a(z28));
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch the channel ID");
                        }
                        DeviceClientImpl deviceClientImplE14 = r14.E();
                        String address15 = r14.B().getAddress();
                        address15.getClass();
                        budsConfigM = deviceClientImplE14.m(10, address15);
                        if (budsConfigM instanceof HiResConfig) {
                            hiResConfig2 = (HiResConfig) budsConfigM;
                        } else {
                            hiResConfig2 = hiResConfig;
                        }
                        if (hiResConfig2 != null) {
                            e3.s(hiResConfig2.b, hiResConfig2.getC(), "hi-res config : support ", " state ", BudsDetailedInfoViewModel.D1);
                            MutableLiveData mutableLiveData20 = r14.O;
                            if (hiResConfig2.getC() == 1) {
                                z27 = true;
                            } else {
                                z27 = z;
                            }
                            mutableLiveData20.i(Boxing.a(z27));
                            BudsDetailedInfoViewModel.p(r14, hiResConfig2.b);
                            c2 = hiResConfig2.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch hi-res config values");
                            c2 = -1;
                        }
                        budsEntity.setHiRes(c2);
                        DeviceClientImpl deviceClientImplE15 = r14.E();
                        String address16 = r14.B().getAddress();
                        address16.getClass();
                        budsConfigM2 = deviceClientImplE15.m(11, address16);
                        if (budsConfigM2 instanceof GameModeConfig) {
                            budsConfig = (GameModeConfig) budsConfigM2;
                        } else {
                            budsConfig = hiResConfig;
                        }
                        if (budsConfig != null) {
                            Log.d(BudsDetailedInfoViewModel.D1, "low latency config : " + budsConfig.getC());
                            MutableLiveData mutableLiveData21 = r14.P;
                            if (budsConfig.getC() == 1) {
                                z26 = true;
                            } else {
                                z26 = z;
                            }
                            mutableLiveData21.i(Boxing.a(z26));
                            c3 = budsConfig.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch low latency config values");
                            c3 = -1;
                        }
                        budsEntity.setGamingMode(c3);
                        DeviceClientImpl deviceClientImplE16 = r14.E();
                        String address17 = r14.B().getAddress();
                        address17.getClass();
                        budsConfigM3 = deviceClientImplE16.m(21, address17);
                        if (budsConfigM3 instanceof VolumeBoostConfig) {
                            r0 = (VolumeBoostConfig) budsConfigM3;
                        } else {
                            r0 = hiResConfig;
                        }
                        if (r0 != 0) {
                            Log.d(BudsDetailedInfoViewModel.D1, "volume boost config : " + r0.getC());
                            MutableLiveData mutableLiveData22 = r14.a0;
                            if (r0.getC() == 1) {
                                z24 = true;
                            } else {
                                z24 = z;
                            }
                            mutableLiveData22.i(Boxing.a(z24));
                            MutableLiveData mutableLiveData23 = r14.b0;
                            if (r0.b == 1) {
                                z25 = true;
                            } else {
                                z25 = z;
                            }
                            mutableLiveData23.i(Boxing.a(z25));
                            c4 = r0.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                            c4 = -1;
                        }
                        budsEntity.setVolumeBoost(c4);
                        DeviceClientImpl deviceClientImplE17 = r14.E();
                        String address18 = r14.B().getAddress();
                        address18.getClass();
                        dualConnectionConfigS = deviceClientImplE17.s(address18);
                        e3.s(dualConnectionConfigS.getC(), dualConnectionConfigS.b, "dual connection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                        MutableLiveData mutableLiveData24 = r14.e0;
                        if (dualConnectionConfigS.getC() == 1) {
                            z3 = true;
                        } else {
                            z3 = z;
                        }
                        mutableLiveData24.i(Boxing.a(z3));
                        budsEntity.setDualConnection(dualConnectionConfigS.getC());
                        DeviceClientImpl deviceClientImplE18 = r14.E();
                        String address19 = r14.B().getAddress();
                        address19.getClass();
                        dangerDetectionConfigR = deviceClientImplE18.r(address19);
                        if (dangerDetectionConfigR != null) {
                            e3.s(dangerDetectionConfigR.getC(), dangerDetectionConfigR.b, "danger detection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                            r14.z0.i(dangerDetectionConfigR);
                        } else {
                            Boxing.b(Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dangerDetection config values"));
                        }
                        DeviceClientImpl deviceClientImplE19 = r14.E();
                        String address20 = r14.B().getAddress();
                        address20.getClass();
                        budsConfigM4 = deviceClientImplE19.m(9, address20);
                        if (budsConfigM4 instanceof LeAudioConfig) {
                            r1 = (LeAudioConfig) budsConfigM4;
                        } else {
                            r1 = hiResConfig;
                        }
                        if (r1 != 0) {
                            e3.s(r1.getC(), r1.b, "LeAudio config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                            MutableLiveData mutableLiveData25 = r14.c0;
                            if (r1.getC() == 1) {
                                z22 = true;
                            } else {
                                z22 = z;
                            }
                            mutableLiveData25.i(Boxing.a(z22));
                            MutableLiveData mutableLiveData26 = r14.d0;
                            if (r1.b == 1) {
                                z23 = true;
                            } else {
                                z23 = z;
                            }
                            mutableLiveData26.i(Boxing.a(z23));
                            c5 = r1.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dual connection config values");
                            c5 = -1;
                        }
                        budsEntity.setLeAudio(c5);
                        DeviceClientImpl deviceClientImplE20 = r14.E();
                        String address21 = r14.B().getAddress();
                        address21.getClass();
                        crystalTalkConfigP = deviceClientImplE20.p(address21);
                        if (crystalTalkConfigP != null) {
                            e3.s(crystalTalkConfigP.getC(), crystalTalkConfigP.b, "CrystalTalk config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                            MutableLiveData mutableLiveData27 = r14.w0;
                            if (crystalTalkConfigP.getC() == 1) {
                                z20 = true;
                            } else {
                                z20 = z;
                            }
                            mutableLiveData27.i(Boxing.a(z20));
                            MutableLiveData mutableLiveData28 = r14.x0;
                            if (crystalTalkConfigP.b == 1) {
                                z21 = true;
                            } else {
                                z21 = z;
                            }
                            mutableLiveData28.i(Boxing.a(z21));
                            c6 = crystalTalkConfigP.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch crystal talk config values");
                            c6 = -1;
                        }
                        budsEntity.setCrystalTalkConfig(c6);
                        DeviceClientImpl deviceClientImplE21 = r14.E();
                        String address22 = r14.B().getAddress();
                        address22.getClass();
                        budsConfigM5 = deviceClientImplE21.m(25, address22);
                        if (budsConfigM5 instanceof AutoVolumeConfig) {
                            r2 = (AutoVolumeConfig) budsConfigM5;
                        } else {
                            r2 = hiResConfig;
                        }
                        if (r2 != 0) {
                            Log.d(BudsDetailedInfoViewModel.D1, "auto volume config : " + r2.getC());
                            MutableLiveData mutableLiveData29 = r14.Q;
                            if (r2.getC() == 1) {
                                z18 = true;
                            } else {
                                z18 = z;
                            }
                            mutableLiveData29.i(Boxing.a(z18));
                            MutableLiveData mutableLiveData30 = r14.S;
                            if (r2.b == 1) {
                                z19 = true;
                            } else {
                                z19 = z;
                            }
                            mutableLiveData30.i(Boxing.a(z19));
                            c7 = r2.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                            c7 = -1;
                        }
                        budsEntity.setAutoVolume(c7);
                        DeviceClientImpl deviceClientImplE22 = r14.E();
                        String address23 = r14.B().getAddress();
                        address23.getClass();
                        budsConfigM6 = deviceClientImplE22.m(30, address23);
                        if (budsConfigM6 instanceof BassEnhancementConfig) {
                            r3 = (BassEnhancementConfig) budsConfigM6;
                        } else {
                            r3 = hiResConfig;
                        }
                        if (r3 != 0) {
                            Log.d(BudsDetailedInfoViewModel.D1, "bass enhancement config : " + r3.getC());
                            MutableLiveData mutableLiveData31 = r14.R;
                            if (r3.getC() == 1) {
                                z16 = true;
                            } else {
                                z16 = z;
                            }
                            mutableLiveData31.i(Boxing.a(z16));
                            MutableLiveData mutableLiveData32 = r14.Y;
                            if (r3.b == 1) {
                                z17 = true;
                            } else {
                                z17 = z;
                            }
                            mutableLiveData32.i(Boxing.a(z17));
                            c8 = r3.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                            c8 = -1;
                        }
                        budsEntity.setBassEnhancement(c8);
                        DeviceClientImpl deviceClientImplE23 = r14.E();
                        String address24 = r14.B().getAddress();
                        address24.getClass();
                        budsConfigM7 = deviceClientImplE23.m(27, address24);
                        if (budsConfigM7 instanceof CaseRecordingConfig) {
                            budsConfig2 = (CaseRecordingConfig) budsConfigM7;
                        } else {
                            budsConfig2 = hiResConfig;
                        }
                        if (budsConfig2 != null) {
                            Log.d(BudsDetailedInfoViewModel.D1, "case recording config : " + budsConfig2.getC());
                            MutableLiveData mutableLiveData33 = r14.y0;
                            if (budsConfig2.getC() == 1) {
                                z15 = true;
                            } else {
                                z15 = z;
                            }
                            mutableLiveData33.i(Boxing.a(z15));
                            c9 = budsConfig2.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch case recording config values");
                            c9 = -1;
                        }
                        budsEntity.setCaseRecording(c9);
                        DeviceClientImpl deviceClientImplE24 = r14.E();
                        String address25 = r14.B().getAddress();
                        address25.getClass();
                        budsConfigM8 = deviceClientImplE24.m(39, address25);
                        if (budsConfigM8 instanceof MaxVolumeProtectionConfig) {
                            r4 = (MaxVolumeProtectionConfig) budsConfigM8;
                        } else {
                            r4 = hiResConfig;
                        }
                        if (r4 != 0) {
                            e3.s(r4.b, r4.getC(), "max volume protection config : support ", " state ", BudsDetailedInfoViewModel.D1);
                            if (r4.b == 1) {
                                z13 = true;
                            } else {
                                z13 = z;
                            }
                            mutableLiveData8.i(Boxing.a(z13));
                            if (r4.getC() == 1) {
                                z14 = true;
                            } else {
                                z14 = z;
                            }
                            mutableLiveData7.i(Boxing.a(z14));
                            Attributes attributes = Attributes.N0;
                            if (r4.getC() == 1) {
                                r12 = 1;
                            } else {
                                r12 = z;
                            }
                            r14.R(attributes, r12);
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch max volume protection config values");
                            mutableLiveData8.i(Boxing.a(z));
                            mutableLiveData7.i(Boxing.a(z));
                        }
                        DeviceClientImpl deviceClientImplE25 = r14.E();
                        String address26 = r14.B().getAddress();
                        address26.getClass();
                        budsConfigM9 = deviceClientImplE25.m(40, address26);
                        if (budsConfigM9 instanceof BoostVoiceStronglyConfig) {
                            r5 = (BoostVoiceStronglyConfig) budsConfigM9;
                        } else {
                            r5 = hiResConfig;
                        }
                        if (r5 != 0) {
                            e3.s(r5.b, r5.getC(), "boost voice strongly config : support ", " state ", BudsDetailedInfoViewModel.D1);
                            if (r5.b == 1) {
                                z11 = true;
                            } else {
                                z11 = z;
                            }
                            mutableLiveData6.i(Boxing.a(z11));
                            if (r5.getC() == 1) {
                                z12 = true;
                            } else {
                                z12 = z;
                            }
                            mutableLiveData5.i(Boxing.a(z12));
                            Attributes attributes2 = Attributes.M0;
                            if (r5.getC() == 1) {
                                r11 = 1;
                            } else {
                                r11 = z;
                            }
                            r14.R(attributes2, r11);
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch boost voice strongly config values");
                            mutableLiveData6.i(Boxing.a(z));
                            mutableLiveData5.i(Boxing.a(z));
                        }
                        DeviceClientImpl deviceClientImplE26 = r14.E();
                        String address27 = r14.B().getAddress();
                        address27.getClass();
                        conversationAwarenessConfigO = deviceClientImplE26.o(address27);
                        if (conversationAwarenessConfigO != null) {
                            e3.s(conversationAwarenessConfigO.b, conversationAwarenessConfigO.getC(), "conversation awareness config : support ", " state ", BudsDetailedInfoViewModel.D1);
                            if (conversationAwarenessConfigO.b == 1) {
                                z9 = true;
                            } else {
                                z9 = z;
                            }
                            mutableLiveData4.i(Boxing.a(z9));
                            if (conversationAwarenessConfigO.getC() == 1) {
                                z10 = true;
                            } else {
                                z10 = z;
                            }
                            mutableLiveData3.i(Boxing.a(z10));
                            MutableLiveData mutableLiveData34 = r14.K0;
                            i = conversationAwarenessConfigO.d;
                            if (i >= 6 || i > 20) {
                                r8 = z;
                            } else {
                                r8 = i - 6;
                            }
                            mutableLiveData34.i(Boxing.b(r8));
                            MutableLiveData mutableLiveData35 = r14.L0;
                            i2 = conversationAwarenessConfigO.e;
                            if (i2 == 15) {
                                r9 = z;
                            } else if (i2 == 30) {
                                r9 = 1;
                            } else if (i2 == 45) {
                                r9 = 2;
                            } else if (i2 != 60) {
                                r9 = z;
                            } else {
                                r9 = 3;
                            }
                            mutableLiveData35.i(Boxing.b(r9));
                            Attributes attributes3 = Attributes.L0;
                            if (conversationAwarenessConfigO.getC() == 1) {
                                r10 = 1;
                            } else {
                                r10 = z;
                            }
                            r14.R(attributes3, r10);
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch conversation awareness config values");
                            mutableLiveData4.i(Boxing.a(z));
                            mutableLiveData3.i(Boxing.a(z));
                        }
                        DeviceClientImpl deviceClientImplE27 = r14.E();
                        String address28 = r14.B().getAddress();
                        address28.getClass();
                        budsConfigM10 = deviceClientImplE27.m(42, address28);
                        if (budsConfigM10 instanceof LeakageCompensationConfig) {
                            r6 = (LeakageCompensationConfig) budsConfigM10;
                        } else {
                            r6 = hiResConfig;
                        }
                        if (r6 != 0) {
                            e3.s(r6.b, r6.getC(), "leakage compensation config : support ", " state ", BudsDetailedInfoViewModel.D1);
                            if (r6.b == 1) {
                                z7 = true;
                            } else {
                                z7 = z;
                            }
                            mutableLiveData2.i(Boxing.a(z7));
                            if (r6.getC() == 1) {
                                z8 = true;
                            } else {
                                z8 = z;
                            }
                            mutableLiveData.i(Boxing.a(z8));
                            Attributes attributes4 = Attributes.O0;
                            if (r6.getC() == 1) {
                                r7 = 1;
                            } else {
                                r7 = z;
                            }
                            r14.R(attributes4, r7);
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch leakage compensation config values");
                            mutableLiveData2.i(Boxing.a(z));
                            mutableLiveData.i(Boxing.a(z));
                        }
                        DeviceClientImpl deviceClientImplE28 = r14.E();
                        String address29 = r14.B().getAddress();
                        address29.getClass();
                        audioSharingConfigF = deviceClientImplE28.f(address29);
                        DeviceClientImpl deviceClientImplE29 = r14.E();
                        String address30 = r14.B().getAddress();
                        address30.getClass();
                        numG = deviceClientImplE29.g(address30);
                        if (audioSharingConfigF != null) {
                            Log.d(BudsDetailedInfoViewModel.D1, "audio share config state: " + numG);
                            Log.d(BudsDetailedInfoViewModel.D1, "audio share config support: " + audioSharingConfigF.b);
                            MutableLiveData mutableLiveData36 = r14.v;
                            if (audioSharingConfigF.getC() != 0) {
                                z4 = true;
                                if (audioSharingConfigF.getC() != 1) {
                                    z5 = z;
                                }
                                mutableLiveData36.i(Boxing.a(z5));
                                MutableLiveData mutableLiveData37 = r14.w;
                                if (audioSharingConfigF.b == z4) {
                                    z6 = true;
                                } else {
                                    z6 = z;
                                }
                                mutableLiveData37.i(Boxing.a(z6));
                                r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                                c10 = audioSharingConfigF.getC();
                            } else {
                                z4 = true;
                            }
                            z5 = z4;
                            mutableLiveData36.i(Boxing.a(z5));
                            MutableLiveData mutableLiveData38 = r14.w;
                            if (audioSharingConfigF.b == z4) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            mutableLiveData38.i(Boxing.a(z6));
                            r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                            c10 = audioSharingConfigF.getC();
                        } else {
                            Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch audio sharing config values");
                            c10 = -1;
                        }
                        budsEntity.setAudioSharing(c10);
                        BudsDatabaseManager budsDatabaseManagerC2 = r14.C();
                        String strG4 = e3.g(r14);
                        budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                        batteryDetails2 = batteryDetails;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails2;
                        str4 = str2;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = str4;
                        hardwareDetails2 = hardwareDetailsU;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                        adaptationStatusConfig2 = adaptationStatusConfig7;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                        ?? r15 = hiResConfig;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = r15;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = r15;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = r15;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 2;
                        objC = budsDatabaseManagerC2.c(strG4, budsDetailedInfoViewModel$fetchBudsValues$1);
                        coroutineSingletons = coroutineSingletons3;
                        if (objC != coroutineSingletons) {
                            batteryDetails3 = batteryDetails2;
                            str5 = str4;
                            scanBudsEntity = (ScanBudsEntity) objC;
                            if (scanBudsEntity != null) {
                                budsEntity.setModelId(scanBudsEntity.getModelId());
                                budsEntity.setColourCode(scanBudsEntity.getColourCode());
                                r14.getN1().e(scanBudsEntity.getModelId());
                                r14.p1.e(scanBudsEntity.getColourCode());
                            }
                            BudsDatabaseManager budsDatabaseManagerC3 = r14.C();
                            String strG5 = e3.g(r14);
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = str5;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 3;
                            objA = budsDatabaseManagerC3.a(strG5, budsDetailedInfoViewModel$fetchBudsValues$1);
                            if (objA != coroutineSingletons) {
                                hardwareDetails3 = hardwareDetails2;
                                personalizedName = str5;
                                adaptationStatusConfig3 = adaptationStatusConfig2;
                                batteryDetails4 = batteryDetails3;
                                budsEntity3 = budsEntity;
                                budsEntity4 = (BudsEntity) objA;
                                Log.d(BudsDetailedInfoViewModel.D1, "savedEntity: " + budsEntity4);
                                fwVersion = hardwareDetails3.getFwVersion();
                                if (fwVersion == null) {
                                    fwVersion = str;
                                }
                                r14.g0.i(fwVersion);
                                BudsDatabaseManager budsDatabaseManagerC4 = r14.C();
                                String strG6 = e3.g(r14);
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = personalizedName;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = budsEntity4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 4;
                                objB = budsDatabaseManagerC4.b(strG6, budsDetailedInfoViewModel$fetchBudsValues$1);
                                if (objB != coroutineSingletons) {
                                    firmwareEntity = (FirmwareEntity) objB;
                                    A = firmwareEntity;
                                    if (firmwareEntity == null) {
                                        FirmwareEntity.INSTANCE.getClass();
                                        A = FirmwareEntity.Companion.a();
                                    }
                                    Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                                    if (StringsKt.B(A.getAddress())) {
                                        String address31 = r14.B().getAddress();
                                        address31.getClass();
                                        A.setAddress(address31);
                                    }
                                    if (StringsKt.B(A.getModelId())) {
                                        A.setModelId(String.valueOf(r14.getN1().d()));
                                    }
                                    if (StringsKt.B(A.getColorId())) {
                                        A.setColorId(String.valueOf(r14.p1.d()));
                                    }
                                    if (!StringsKt.B(fwVersion)) {
                                        A.setCurrentVersionCode(fwVersion);
                                        numD0 = StringsKt.d0(fwVersion);
                                        if (numD0 != null) {
                                            IntValue = numD0.intValue();
                                        } else {
                                            IntValue = z;
                                        }
                                        A.setCurrentVersion(IntValue);
                                    }
                                    if (budsEntity4 != null && !StringsKt.B(budsEntity4.getPersonalizedName())) {
                                        personalizedName = budsEntity4.getPersonalizedName();
                                    }
                                    budsEntity3.setPersonalizedName(personalizedName);
                                    r14.u.i(budsEntity3.getPersonalizedName());
                                    if (budsEntity4 != null) {
                                        i3 = -1;
                                        if (budsEntity4.getAncMode() != -1) {
                                            ancMode = budsEntity4.getAncMode();
                                        }
                                        budsEntity3.setAncMode(ancMode);
                                        budsDatabaseManagerC = r14.C();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                                        if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            adaptationStatusConfig4 = adaptationStatusConfig3;
                                            batteryDetails5 = batteryDetails4;
                                            r13 = A;
                                            hardwareDetails4 = hardwareDetails3;
                                            if (StringsKt.B(r13.getAddress())) {
                                                C = r14.C();
                                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                                if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                    try {
                                                        f = Float.parseFloat(fwVersion);
                                                    } catch (NumberFormatException unused) {
                                                        f = 0.0f;
                                                    }
                                                    if (f != 0.0f) {
                                                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                        if (motoBudsModelD != null) {
                                                            r14.S0 = r14.w(motoBudsModelD, f);
                                                        } else {
                                                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                        }
                                                    }
                                                    if (batteryDetails5.a() && (hardwareDetails4 == null || hardwareDetails4.f())) {
                                                        Boxing.b(Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: basic info not available"));
                                                    } else {
                                                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                                        r14.I.i(Boxing.a(true));
                                                        r14.t0.i(Boxing.a(true));
                                                        r14.R(Attributes.S0, 1);
                                                        budsStats = r14.r;
                                                        if (budsStats == null) {
                                                            Intrinsics.f("mBudsStats");
                                                            throw null;
                                                        }
                                                        bluetoothDeviceB = r14.B();
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                            adaptationStatusConfig5 = adaptationStatusConfig4;
                                                            adaptationStatusConfig4 = adaptationStatusConfig5;
                                                        }
                                                    }
                                                }
                                                break;
                                            } else {
                                                f = Float.parseFloat(fwVersion);
                                                if (f != 0.0f) {
                                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                    if (motoBudsModelD != null) {
                                                        r14.S0 = r14.w(motoBudsModelD, f);
                                                    } else {
                                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                    }
                                                }
                                                if (batteryDetails5.a()) {
                                                }
                                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                                r14.I.i(Boxing.a(true));
                                                r14.t0.i(Boxing.a(true));
                                                r14.R(Attributes.S0, 1);
                                                budsStats = r14.r;
                                                if (budsStats == null) {
                                                    Intrinsics.f("mBudsStats");
                                                    throw null;
                                                }
                                                bluetoothDeviceB = r14.B();
                                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                                }
                                            }
                                            if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null) && adaptationStatusConfig4 != null && adaptationStatusConfig4.getC() == 1) {
                                                BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                            }
                                            return Unit.a;
                                        }
                                    } else {
                                        i3 = -1;
                                    }
                                    ancMode = i3;
                                    budsEntity3.setAncMode(ancMode);
                                    budsDatabaseManagerC = r14.C();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                                    if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig4 = adaptationStatusConfig3;
                                        batteryDetails5 = batteryDetails4;
                                        r13 = A;
                                        hardwareDetails4 = hardwareDetails3;
                                        if (StringsKt.B(r13.getAddress())) {
                                            C = r14.C();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                            if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                f = Float.parseFloat(fwVersion);
                                                if (f != 0.0f) {
                                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                    if (motoBudsModelD != null) {
                                                        r14.S0 = r14.w(motoBudsModelD, f);
                                                    } else {
                                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                    }
                                                }
                                                if (batteryDetails5.a()) {
                                                }
                                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                                r14.I.i(Boxing.a(true));
                                                r14.t0.i(Boxing.a(true));
                                                r14.R(Attributes.S0, 1);
                                                budsStats = r14.r;
                                                if (budsStats == null) {
                                                    Intrinsics.f("mBudsStats");
                                                    throw null;
                                                }
                                                bluetoothDeviceB = r14.B();
                                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                                }
                                            }
                                        } else {
                                            f = Float.parseFloat(fwVersion);
                                            if (f != 0.0f) {
                                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                if (motoBudsModelD != null) {
                                                    r14.S0 = r14.w(motoBudsModelD, f);
                                                } else {
                                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                }
                                            }
                                            if (batteryDetails5.a()) {
                                            }
                                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                            r14.I.i(Boxing.a(true));
                                            r14.t0.i(Boxing.a(true));
                                            r14.R(Attributes.S0, 1);
                                            budsStats = r14.r;
                                            if (budsStats == null) {
                                                Intrinsics.f("mBudsStats");
                                                throw null;
                                            }
                                            bluetoothDeviceB = r14.B();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                                adaptationStatusConfig4 = adaptationStatusConfig5;
                                            }
                                        }
                                        if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                            BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                        }
                                        return Unit.a;
                                    }
                                }
                            }
                        }
                    }
                } else {
                    coroutineSingletons = coroutineSingletons2;
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch in-ear config values");
                    budsEntity = budsEntityA;
                    batteryDetails = batteryDetailsH;
                    c = -1;
                    str2 = alias;
                    budsEntityA.setInEarConfig(c);
                    DeviceClientImpl deviceClientImplE110 = r14.E();
                    mutableLiveData = r14.T;
                    mutableLiveData2 = r14.X;
                    mutableLiveData3 = r14.J0;
                    mutableLiveData4 = r14.W;
                    mutableLiveData5 = r14.I0;
                    mutableLiveData6 = r14.V;
                    mutableLiveData7 = r14.H0;
                    CoroutineSingletons coroutineSingletons4 = coroutineSingletons;
                    mutableLiveData8 = r14.U;
                    AdaptationStatusConfig adaptationStatusConfig8 = adaptationStatusConfig;
                    String address110 = r14.B().getAddress();
                    address110.getClass();
                    inCaseConfigJ = deviceClientImplE110.j(address110);
                    if (inCaseConfigJ != null) {
                        e3.s(inCaseConfigJ.b, inCaseConfigJ.c, "in-case info : ", ",", BudsDetailedInfoViewModel.D1);
                        r14.k0.i(inCaseConfigJ);
                        MutableLiveData mutableLiveData110 = r14.i0;
                        if (inCaseConfigJ.b == 1) {
                            z29 = z;
                        } else {
                            z29 = z;
                        }
                        mutableLiveData110.i(Boxing.a(z29));
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch in-case config values");
                    }
                    DeviceClientImpl deviceClientImplE111 = r14.E();
                    String address111 = r14.B().getAddress();
                    address111.getClass();
                    r14.f1 = deviceClientImplE111.l(address111);
                    budsEntity.setChannelId(r14.f1);
                    if (r14.f1 != -1) {
                        Log.d(BudsDetailedInfoViewModel.D1, "Is Indian Sku : " + r14.Z);
                        MutableLiveData mutableLiveData111 = r14.Z;
                        if (r14.f1 == 1) {
                            z28 = true;
                        } else {
                            z28 = z;
                        }
                        mutableLiveData111.i(Boxing.a(z28));
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch the channel ID");
                    }
                    DeviceClientImpl deviceClientImplE112 = r14.E();
                    String address112 = r14.B().getAddress();
                    address112.getClass();
                    budsConfigM = deviceClientImplE112.m(10, address112);
                    if (budsConfigM instanceof HiResConfig) {
                        hiResConfig2 = (HiResConfig) budsConfigM;
                    } else {
                        hiResConfig2 = hiResConfig;
                    }
                    if (hiResConfig2 != null) {
                        e3.s(hiResConfig2.b, hiResConfig2.getC(), "hi-res config : support ", " state ", BudsDetailedInfoViewModel.D1);
                        MutableLiveData mutableLiveData210 = r14.O;
                        if (hiResConfig2.getC() == 1) {
                            z27 = true;
                        } else {
                            z27 = z;
                        }
                        mutableLiveData210.i(Boxing.a(z27));
                        BudsDetailedInfoViewModel.p(r14, hiResConfig2.b);
                        c2 = hiResConfig2.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch hi-res config values");
                        c2 = -1;
                    }
                    budsEntity.setHiRes(c2);
                    DeviceClientImpl deviceClientImplE113 = r14.E();
                    String address113 = r14.B().getAddress();
                    address113.getClass();
                    budsConfigM2 = deviceClientImplE113.m(11, address113);
                    if (budsConfigM2 instanceof GameModeConfig) {
                        budsConfig = (GameModeConfig) budsConfigM2;
                    } else {
                        budsConfig = hiResConfig;
                    }
                    if (budsConfig != null) {
                        Log.d(BudsDetailedInfoViewModel.D1, "low latency config : " + budsConfig.getC());
                        MutableLiveData mutableLiveData211 = r14.P;
                        if (budsConfig.getC() == 1) {
                            z26 = true;
                        } else {
                            z26 = z;
                        }
                        mutableLiveData211.i(Boxing.a(z26));
                        c3 = budsConfig.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch low latency config values");
                        c3 = -1;
                    }
                    budsEntity.setGamingMode(c3);
                    DeviceClientImpl deviceClientImplE114 = r14.E();
                    String address114 = r14.B().getAddress();
                    address114.getClass();
                    budsConfigM3 = deviceClientImplE114.m(21, address114);
                    if (budsConfigM3 instanceof VolumeBoostConfig) {
                        r0 = (VolumeBoostConfig) budsConfigM3;
                    } else {
                        r0 = hiResConfig;
                    }
                    if (r0 != 0) {
                        Log.d(BudsDetailedInfoViewModel.D1, "volume boost config : " + r0.getC());
                        MutableLiveData mutableLiveData212 = r14.a0;
                        if (r0.getC() == 1) {
                            z24 = true;
                        } else {
                            z24 = z;
                        }
                        mutableLiveData212.i(Boxing.a(z24));
                        MutableLiveData mutableLiveData213 = r14.b0;
                        if (r0.b == 1) {
                            z25 = true;
                        } else {
                            z25 = z;
                        }
                        mutableLiveData213.i(Boxing.a(z25));
                        c4 = r0.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                        c4 = -1;
                    }
                    budsEntity.setVolumeBoost(c4);
                    DeviceClientImpl deviceClientImplE115 = r14.E();
                    String address115 = r14.B().getAddress();
                    address115.getClass();
                    dualConnectionConfigS = deviceClientImplE115.s(address115);
                    e3.s(dualConnectionConfigS.getC(), dualConnectionConfigS.b, "dual connection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                    MutableLiveData mutableLiveData214 = r14.e0;
                    if (dualConnectionConfigS.getC() == 1) {
                        z3 = true;
                    } else {
                        z3 = z;
                    }
                    mutableLiveData214.i(Boxing.a(z3));
                    budsEntity.setDualConnection(dualConnectionConfigS.getC());
                    DeviceClientImpl deviceClientImplE116 = r14.E();
                    String address116 = r14.B().getAddress();
                    address116.getClass();
                    dangerDetectionConfigR = deviceClientImplE116.r(address116);
                    if (dangerDetectionConfigR != null) {
                        e3.s(dangerDetectionConfigR.getC(), dangerDetectionConfigR.b, "danger detection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                        r14.z0.i(dangerDetectionConfigR);
                    } else {
                        Boxing.b(Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dangerDetection config values"));
                    }
                    DeviceClientImpl deviceClientImplE117 = r14.E();
                    String address210 = r14.B().getAddress();
                    address210.getClass();
                    budsConfigM4 = deviceClientImplE117.m(9, address210);
                    if (budsConfigM4 instanceof LeAudioConfig) {
                        r1 = (LeAudioConfig) budsConfigM4;
                    } else {
                        r1 = hiResConfig;
                    }
                    if (r1 != 0) {
                        e3.s(r1.getC(), r1.b, "LeAudio config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                        MutableLiveData mutableLiveData215 = r14.c0;
                        if (r1.getC() == 1) {
                            z22 = true;
                        } else {
                            z22 = z;
                        }
                        mutableLiveData215.i(Boxing.a(z22));
                        MutableLiveData mutableLiveData216 = r14.d0;
                        if (r1.b == 1) {
                            z23 = true;
                        } else {
                            z23 = z;
                        }
                        mutableLiveData216.i(Boxing.a(z23));
                        c5 = r1.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dual connection config values");
                        c5 = -1;
                    }
                    budsEntity.setLeAudio(c5);
                    DeviceClientImpl deviceClientImplE210 = r14.E();
                    String address211 = r14.B().getAddress();
                    address211.getClass();
                    crystalTalkConfigP = deviceClientImplE210.p(address211);
                    if (crystalTalkConfigP != null) {
                        e3.s(crystalTalkConfigP.getC(), crystalTalkConfigP.b, "CrystalTalk config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                        MutableLiveData mutableLiveData217 = r14.w0;
                        if (crystalTalkConfigP.getC() == 1) {
                            z20 = true;
                        } else {
                            z20 = z;
                        }
                        mutableLiveData217.i(Boxing.a(z20));
                        MutableLiveData mutableLiveData218 = r14.x0;
                        if (crystalTalkConfigP.b == 1) {
                            z21 = true;
                        } else {
                            z21 = z;
                        }
                        mutableLiveData218.i(Boxing.a(z21));
                        c6 = crystalTalkConfigP.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch crystal talk config values");
                        c6 = -1;
                    }
                    budsEntity.setCrystalTalkConfig(c6);
                    DeviceClientImpl deviceClientImplE211 = r14.E();
                    String address212 = r14.B().getAddress();
                    address212.getClass();
                    budsConfigM5 = deviceClientImplE211.m(25, address212);
                    if (budsConfigM5 instanceof AutoVolumeConfig) {
                        r2 = (AutoVolumeConfig) budsConfigM5;
                    } else {
                        r2 = hiResConfig;
                    }
                    if (r2 != 0) {
                        Log.d(BudsDetailedInfoViewModel.D1, "auto volume config : " + r2.getC());
                        MutableLiveData mutableLiveData219 = r14.Q;
                        if (r2.getC() == 1) {
                            z18 = true;
                        } else {
                            z18 = z;
                        }
                        mutableLiveData219.i(Boxing.a(z18));
                        MutableLiveData mutableLiveData39 = r14.S;
                        if (r2.b == 1) {
                            z19 = true;
                        } else {
                            z19 = z;
                        }
                        mutableLiveData39.i(Boxing.a(z19));
                        c7 = r2.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                        c7 = -1;
                    }
                    budsEntity.setAutoVolume(c7);
                    DeviceClientImpl deviceClientImplE212 = r14.E();
                    String address213 = r14.B().getAddress();
                    address213.getClass();
                    budsConfigM6 = deviceClientImplE212.m(30, address213);
                    if (budsConfigM6 instanceof BassEnhancementConfig) {
                        r3 = (BassEnhancementConfig) budsConfigM6;
                    } else {
                        r3 = hiResConfig;
                    }
                    if (r3 != 0) {
                        Log.d(BudsDetailedInfoViewModel.D1, "bass enhancement config : " + r3.getC());
                        MutableLiveData mutableLiveData310 = r14.R;
                        if (r3.getC() == 1) {
                            z16 = true;
                        } else {
                            z16 = z;
                        }
                        mutableLiveData310.i(Boxing.a(z16));
                        MutableLiveData mutableLiveData311 = r14.Y;
                        if (r3.b == 1) {
                            z17 = true;
                        } else {
                            z17 = z;
                        }
                        mutableLiveData311.i(Boxing.a(z17));
                        c8 = r3.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                        c8 = -1;
                    }
                    budsEntity.setBassEnhancement(c8);
                    DeviceClientImpl deviceClientImplE213 = r14.E();
                    String address214 = r14.B().getAddress();
                    address214.getClass();
                    budsConfigM7 = deviceClientImplE213.m(27, address214);
                    if (budsConfigM7 instanceof CaseRecordingConfig) {
                        budsConfig2 = (CaseRecordingConfig) budsConfigM7;
                    } else {
                        budsConfig2 = hiResConfig;
                    }
                    if (budsConfig2 != null) {
                        Log.d(BudsDetailedInfoViewModel.D1, "case recording config : " + budsConfig2.getC());
                        MutableLiveData mutableLiveData312 = r14.y0;
                        if (budsConfig2.getC() == 1) {
                            z15 = true;
                        } else {
                            z15 = z;
                        }
                        mutableLiveData312.i(Boxing.a(z15));
                        c9 = budsConfig2.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch case recording config values");
                        c9 = -1;
                    }
                    budsEntity.setCaseRecording(c9);
                    DeviceClientImpl deviceClientImplE214 = r14.E();
                    String address215 = r14.B().getAddress();
                    address215.getClass();
                    budsConfigM8 = deviceClientImplE214.m(39, address215);
                    if (budsConfigM8 instanceof MaxVolumeProtectionConfig) {
                        r4 = (MaxVolumeProtectionConfig) budsConfigM8;
                    } else {
                        r4 = hiResConfig;
                    }
                    if (r4 != 0) {
                        e3.s(r4.b, r4.getC(), "max volume protection config : support ", " state ", BudsDetailedInfoViewModel.D1);
                        if (r4.b == 1) {
                            z13 = true;
                        } else {
                            z13 = z;
                        }
                        mutableLiveData8.i(Boxing.a(z13));
                        if (r4.getC() == 1) {
                            z14 = true;
                        } else {
                            z14 = z;
                        }
                        mutableLiveData7.i(Boxing.a(z14));
                        Attributes attributes5 = Attributes.N0;
                        if (r4.getC() == 1) {
                            r12 = 1;
                        } else {
                            r12 = z;
                        }
                        r14.R(attributes5, r12);
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch max volume protection config values");
                        mutableLiveData8.i(Boxing.a(z));
                        mutableLiveData7.i(Boxing.a(z));
                    }
                    DeviceClientImpl deviceClientImplE215 = r14.E();
                    String address216 = r14.B().getAddress();
                    address216.getClass();
                    budsConfigM9 = deviceClientImplE215.m(40, address216);
                    if (budsConfigM9 instanceof BoostVoiceStronglyConfig) {
                        r5 = (BoostVoiceStronglyConfig) budsConfigM9;
                    } else {
                        r5 = hiResConfig;
                    }
                    if (r5 != 0) {
                        e3.s(r5.b, r5.getC(), "boost voice strongly config : support ", " state ", BudsDetailedInfoViewModel.D1);
                        if (r5.b == 1) {
                            z11 = true;
                        } else {
                            z11 = z;
                        }
                        mutableLiveData6.i(Boxing.a(z11));
                        if (r5.getC() == 1) {
                            z12 = true;
                        } else {
                            z12 = z;
                        }
                        mutableLiveData5.i(Boxing.a(z12));
                        Attributes attributes6 = Attributes.M0;
                        if (r5.getC() == 1) {
                            r11 = 1;
                        } else {
                            r11 = z;
                        }
                        r14.R(attributes6, r11);
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch boost voice strongly config values");
                        mutableLiveData6.i(Boxing.a(z));
                        mutableLiveData5.i(Boxing.a(z));
                    }
                    DeviceClientImpl deviceClientImplE216 = r14.E();
                    String address217 = r14.B().getAddress();
                    address217.getClass();
                    conversationAwarenessConfigO = deviceClientImplE216.o(address217);
                    if (conversationAwarenessConfigO != null) {
                        e3.s(conversationAwarenessConfigO.b, conversationAwarenessConfigO.getC(), "conversation awareness config : support ", " state ", BudsDetailedInfoViewModel.D1);
                        if (conversationAwarenessConfigO.b == 1) {
                            z9 = true;
                        } else {
                            z9 = z;
                        }
                        mutableLiveData4.i(Boxing.a(z9));
                        if (conversationAwarenessConfigO.getC() == 1) {
                            z10 = true;
                        } else {
                            z10 = z;
                        }
                        mutableLiveData3.i(Boxing.a(z10));
                        MutableLiveData mutableLiveData313 = r14.K0;
                        i = conversationAwarenessConfigO.d;
                        if (i >= 6) {
                            r8 = z;
                        } else {
                            r8 = z;
                        }
                        mutableLiveData313.i(Boxing.b(r8));
                        MutableLiveData mutableLiveData314 = r14.L0;
                        i2 = conversationAwarenessConfigO.e;
                        if (i2 == 15) {
                            r9 = z;
                        } else if (i2 == 30) {
                            r9 = 1;
                        } else if (i2 == 45) {
                            r9 = 2;
                        } else if (i2 != 60) {
                            r9 = z;
                        } else {
                            r9 = 3;
                        }
                        mutableLiveData314.i(Boxing.b(r9));
                        Attributes attributes7 = Attributes.L0;
                        if (conversationAwarenessConfigO.getC() == 1) {
                            r10 = 1;
                        } else {
                            r10 = z;
                        }
                        r14.R(attributes7, r10);
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch conversation awareness config values");
                        mutableLiveData4.i(Boxing.a(z));
                        mutableLiveData3.i(Boxing.a(z));
                    }
                    DeviceClientImpl deviceClientImplE217 = r14.E();
                    String address218 = r14.B().getAddress();
                    address218.getClass();
                    budsConfigM10 = deviceClientImplE217.m(42, address218);
                    if (budsConfigM10 instanceof LeakageCompensationConfig) {
                        r6 = (LeakageCompensationConfig) budsConfigM10;
                    } else {
                        r6 = hiResConfig;
                    }
                    if (r6 != 0) {
                        e3.s(r6.b, r6.getC(), "leakage compensation config : support ", " state ", BudsDetailedInfoViewModel.D1);
                        if (r6.b == 1) {
                            z7 = true;
                        } else {
                            z7 = z;
                        }
                        mutableLiveData2.i(Boxing.a(z7));
                        if (r6.getC() == 1) {
                            z8 = true;
                        } else {
                            z8 = z;
                        }
                        mutableLiveData.i(Boxing.a(z8));
                        Attributes attributes8 = Attributes.O0;
                        if (r6.getC() == 1) {
                            r7 = 1;
                        } else {
                            r7 = z;
                        }
                        r14.R(attributes8, r7);
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch leakage compensation config values");
                        mutableLiveData2.i(Boxing.a(z));
                        mutableLiveData.i(Boxing.a(z));
                    }
                    DeviceClientImpl deviceClientImplE218 = r14.E();
                    String address219 = r14.B().getAddress();
                    address219.getClass();
                    audioSharingConfigF = deviceClientImplE218.f(address219);
                    DeviceClientImpl deviceClientImplE219 = r14.E();
                    String address32 = r14.B().getAddress();
                    address32.getClass();
                    numG = deviceClientImplE219.g(address32);
                    if (audioSharingConfigF != null) {
                        Log.d(BudsDetailedInfoViewModel.D1, "audio share config state: " + numG);
                        Log.d(BudsDetailedInfoViewModel.D1, "audio share config support: " + audioSharingConfigF.b);
                        MutableLiveData mutableLiveData315 = r14.v;
                        if (audioSharingConfigF.getC() != 0) {
                            z4 = true;
                            if (audioSharingConfigF.getC() != 1) {
                                z5 = z;
                            }
                            mutableLiveData315.i(Boxing.a(z5));
                            MutableLiveData mutableLiveData316 = r14.w;
                            if (audioSharingConfigF.b == z4) {
                                z6 = true;
                            } else {
                                z6 = z;
                            }
                            mutableLiveData316.i(Boxing.a(z6));
                            r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                            c10 = audioSharingConfigF.getC();
                        } else {
                            z4 = true;
                        }
                        z5 = z4;
                        mutableLiveData315.i(Boxing.a(z5));
                        MutableLiveData mutableLiveData317 = r14.w;
                        if (audioSharingConfigF.b == z4) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        mutableLiveData317.i(Boxing.a(z6));
                        r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                        c10 = audioSharingConfigF.getC();
                    } else {
                        Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch audio sharing config values");
                        c10 = -1;
                    }
                    budsEntity.setAudioSharing(c10);
                    BudsDatabaseManager budsDatabaseManagerC5 = r14.C();
                    String strG7 = e3.g(r14);
                    budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                    batteryDetails2 = batteryDetails;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails2;
                    str4 = str2;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = str4;
                    hardwareDetails2 = hardwareDetailsU;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                    adaptationStatusConfig2 = adaptationStatusConfig8;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                    ?? r16 = hiResConfig;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = r16;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = r16;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = r16;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 2;
                    objC = budsDatabaseManagerC5.c(strG7, budsDetailedInfoViewModel$fetchBudsValues$1);
                    coroutineSingletons = coroutineSingletons4;
                    if (objC != coroutineSingletons) {
                        batteryDetails3 = batteryDetails2;
                        str5 = str4;
                        scanBudsEntity = (ScanBudsEntity) objC;
                        if (scanBudsEntity != null) {
                            budsEntity.setModelId(scanBudsEntity.getModelId());
                            budsEntity.setColourCode(scanBudsEntity.getColourCode());
                            r14.getN1().e(scanBudsEntity.getModelId());
                            r14.p1.e(scanBudsEntity.getColourCode());
                        }
                        BudsDatabaseManager budsDatabaseManagerC6 = r14.C();
                        String strG8 = e3.g(r14);
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = str5;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 3;
                        objA = budsDatabaseManagerC6.a(strG8, budsDetailedInfoViewModel$fetchBudsValues$1);
                        if (objA != coroutineSingletons) {
                            hardwareDetails3 = hardwareDetails2;
                            personalizedName = str5;
                            adaptationStatusConfig3 = adaptationStatusConfig2;
                            batteryDetails4 = batteryDetails3;
                            budsEntity3 = budsEntity;
                            budsEntity4 = (BudsEntity) objA;
                            Log.d(BudsDetailedInfoViewModel.D1, "savedEntity: " + budsEntity4);
                            fwVersion = hardwareDetails3.getFwVersion();
                            if (fwVersion == null) {
                                fwVersion = str;
                            }
                            r14.g0.i(fwVersion);
                            BudsDatabaseManager budsDatabaseManagerC7 = r14.C();
                            String strG9 = e3.g(r14);
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = personalizedName;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = budsEntity4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 4;
                            objB = budsDatabaseManagerC7.b(strG9, budsDetailedInfoViewModel$fetchBudsValues$1);
                            if (objB != coroutineSingletons) {
                                firmwareEntity = (FirmwareEntity) objB;
                                A = firmwareEntity;
                                if (firmwareEntity == null) {
                                    FirmwareEntity.INSTANCE.getClass();
                                    A = FirmwareEntity.Companion.a();
                                }
                                Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                                if (StringsKt.B(A.getAddress())) {
                                    String address33 = r14.B().getAddress();
                                    address33.getClass();
                                    A.setAddress(address33);
                                }
                                if (StringsKt.B(A.getModelId())) {
                                    A.setModelId(String.valueOf(r14.getN1().d()));
                                }
                                if (StringsKt.B(A.getColorId())) {
                                    A.setColorId(String.valueOf(r14.p1.d()));
                                }
                                if (!StringsKt.B(fwVersion)) {
                                    A.setCurrentVersionCode(fwVersion);
                                    numD0 = StringsKt.d0(fwVersion);
                                    if (numD0 != null) {
                                        IntValue = numD0.intValue();
                                    } else {
                                        IntValue = z;
                                    }
                                    A.setCurrentVersion(IntValue);
                                }
                                if (budsEntity4 != null) {
                                    personalizedName = budsEntity4.getPersonalizedName();
                                }
                                budsEntity3.setPersonalizedName(personalizedName);
                                r14.u.i(budsEntity3.getPersonalizedName());
                                if (budsEntity4 != null) {
                                    i3 = -1;
                                    if (budsEntity4.getAncMode() != -1) {
                                        ancMode = budsEntity4.getAncMode();
                                    }
                                    budsEntity3.setAncMode(ancMode);
                                    budsDatabaseManagerC = r14.C();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                                    if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig4 = adaptationStatusConfig3;
                                        batteryDetails5 = batteryDetails4;
                                        r13 = A;
                                        hardwareDetails4 = hardwareDetails3;
                                        if (StringsKt.B(r13.getAddress())) {
                                            C = r14.C();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                            if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                f = Float.parseFloat(fwVersion);
                                                if (f != 0.0f) {
                                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                    if (motoBudsModelD != null) {
                                                        r14.S0 = r14.w(motoBudsModelD, f);
                                                    } else {
                                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                    }
                                                }
                                                if (batteryDetails5.a()) {
                                                }
                                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                                r14.I.i(Boxing.a(true));
                                                r14.t0.i(Boxing.a(true));
                                                r14.R(Attributes.S0, 1);
                                                budsStats = r14.r;
                                                if (budsStats == null) {
                                                    Intrinsics.f("mBudsStats");
                                                    throw null;
                                                }
                                                bluetoothDeviceB = r14.B();
                                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                                }
                                            }
                                        } else {
                                            f = Float.parseFloat(fwVersion);
                                            if (f != 0.0f) {
                                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                if (motoBudsModelD != null) {
                                                    r14.S0 = r14.w(motoBudsModelD, f);
                                                } else {
                                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                }
                                            }
                                            if (batteryDetails5.a()) {
                                            }
                                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                            r14.I.i(Boxing.a(true));
                                            r14.t0.i(Boxing.a(true));
                                            r14.R(Attributes.S0, 1);
                                            budsStats = r14.r;
                                            if (budsStats == null) {
                                                Intrinsics.f("mBudsStats");
                                                throw null;
                                            }
                                            bluetoothDeviceB = r14.B();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                                adaptationStatusConfig4 = adaptationStatusConfig5;
                                            }
                                        }
                                        if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                            BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                        }
                                        return Unit.a;
                                    }
                                } else {
                                    i3 = -1;
                                }
                                ancMode = i3;
                                budsEntity3.setAncMode(ancMode);
                                budsDatabaseManagerC = r14.C();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                                if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig4 = adaptationStatusConfig3;
                                    batteryDetails5 = batteryDetails4;
                                    r13 = A;
                                    hardwareDetails4 = hardwareDetails3;
                                    if (StringsKt.B(r13.getAddress())) {
                                        C = r14.C();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                        if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            f = Float.parseFloat(fwVersion);
                                            if (f != 0.0f) {
                                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                if (motoBudsModelD != null) {
                                                    r14.S0 = r14.w(motoBudsModelD, f);
                                                } else {
                                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                }
                                            }
                                            if (batteryDetails5.a()) {
                                            }
                                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                            r14.I.i(Boxing.a(true));
                                            r14.t0.i(Boxing.a(true));
                                            r14.R(Attributes.S0, 1);
                                            budsStats = r14.r;
                                            if (budsStats == null) {
                                                Intrinsics.f("mBudsStats");
                                                throw null;
                                            }
                                            bluetoothDeviceB = r14.B();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                                adaptationStatusConfig4 = adaptationStatusConfig5;
                                            }
                                        }
                                    } else {
                                        f = Float.parseFloat(fwVersion);
                                        if (f != 0.0f) {
                                            motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                            if (motoBudsModelD != null) {
                                                r14.S0 = r14.w(motoBudsModelD, f);
                                            } else {
                                                Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                            }
                                        }
                                        if (batteryDetails5.a()) {
                                        }
                                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                        r14.I.i(Boxing.a(true));
                                        r14.t0.i(Boxing.a(true));
                                        r14.R(Attributes.S0, 1);
                                        budsStats = r14.r;
                                        if (budsStats == null) {
                                            Intrinsics.f("mBudsStats");
                                            throw null;
                                        }
                                        bluetoothDeviceB = r14.B();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            adaptationStatusConfig5 = adaptationStatusConfig4;
                                            adaptationStatusConfig4 = adaptationStatusConfig5;
                                        }
                                    }
                                    if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                        BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                    }
                                    return Unit.a;
                                }
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 1:
                z = false;
                budsEntityA = this.q;
                inEarDetectionConfigV = this.p;
                InEarStatusConfig inEarStatusConfig = this.o;
                adaptationStatusConfig = this.n;
                hiResConfig = null;
                hardwareDetails = this.m;
                str3 = this.l;
                BatteryDetails batteryDetails6 = this.k;
                budsEntity2 = this.j;
                ResultKt.b(obj);
                coroutineSingletons = coroutineSingletons2;
                inEarStatusConfigW = inEarStatusConfig;
                batteryDetailsH = batteryDetails6;
                str = "";
                z2 = true;
                MutableLiveData mutableLiveData112 = r14.B;
                if (inEarDetectionConfigV == null) {
                    z30 = z;
                } else {
                    z30 = z;
                }
                mutableLiveData112.i(Boxing.a(z30));
                MutableLiveData mutableLiveData113 = r14.h0;
                if (inEarStatusConfigW.b == z2) {
                    z31 = z;
                } else {
                    z31 = z;
                }
                mutableLiveData113.i(Boxing.a(z31));
                String str8 = str3;
                c = inEarStatusConfigW.getC();
                batteryDetails = batteryDetailsH;
                str2 = str8;
                budsEntity = budsEntity2;
                hardwareDetailsU = hardwareDetails;
                budsEntityA.setInEarConfig(c);
                DeviceClientImpl deviceClientImplE118 = r14.E();
                mutableLiveData = r14.T;
                mutableLiveData2 = r14.X;
                mutableLiveData3 = r14.J0;
                mutableLiveData4 = r14.W;
                mutableLiveData5 = r14.I0;
                mutableLiveData6 = r14.V;
                mutableLiveData7 = r14.H0;
                CoroutineSingletons coroutineSingletons5 = coroutineSingletons;
                mutableLiveData8 = r14.U;
                AdaptationStatusConfig adaptationStatusConfig9 = adaptationStatusConfig;
                String address117 = r14.B().getAddress();
                address117.getClass();
                inCaseConfigJ = deviceClientImplE118.j(address117);
                if (inCaseConfigJ != null) {
                    e3.s(inCaseConfigJ.b, inCaseConfigJ.c, "in-case info : ", ",", BudsDetailedInfoViewModel.D1);
                    r14.k0.i(inCaseConfigJ);
                    MutableLiveData mutableLiveData114 = r14.i0;
                    if (inCaseConfigJ.b == 1) {
                        z29 = z;
                    } else {
                        z29 = z;
                    }
                    mutableLiveData114.i(Boxing.a(z29));
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch in-case config values");
                }
                DeviceClientImpl deviceClientImplE119 = r14.E();
                String address118 = r14.B().getAddress();
                address118.getClass();
                r14.f1 = deviceClientImplE119.l(address118);
                budsEntity.setChannelId(r14.f1);
                if (r14.f1 != -1) {
                    Log.d(BudsDetailedInfoViewModel.D1, "Is Indian Sku : " + r14.Z);
                    MutableLiveData mutableLiveData115 = r14.Z;
                    if (r14.f1 == 1) {
                        z28 = true;
                    } else {
                        z28 = z;
                    }
                    mutableLiveData115.i(Boxing.a(z28));
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch the channel ID");
                }
                DeviceClientImpl deviceClientImplE1110 = r14.E();
                String address119 = r14.B().getAddress();
                address119.getClass();
                budsConfigM = deviceClientImplE1110.m(10, address119);
                if (budsConfigM instanceof HiResConfig) {
                    hiResConfig2 = (HiResConfig) budsConfigM;
                } else {
                    hiResConfig2 = hiResConfig;
                }
                if (hiResConfig2 != null) {
                    e3.s(hiResConfig2.b, hiResConfig2.getC(), "hi-res config : support ", " state ", BudsDetailedInfoViewModel.D1);
                    MutableLiveData mutableLiveData2110 = r14.O;
                    if (hiResConfig2.getC() == 1) {
                        z27 = true;
                    } else {
                        z27 = z;
                    }
                    mutableLiveData2110.i(Boxing.a(z27));
                    BudsDetailedInfoViewModel.p(r14, hiResConfig2.b);
                    c2 = hiResConfig2.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch hi-res config values");
                    c2 = -1;
                }
                budsEntity.setHiRes(c2);
                DeviceClientImpl deviceClientImplE1111 = r14.E();
                String address1110 = r14.B().getAddress();
                address1110.getClass();
                budsConfigM2 = deviceClientImplE1111.m(11, address1110);
                if (budsConfigM2 instanceof GameModeConfig) {
                    budsConfig = (GameModeConfig) budsConfigM2;
                } else {
                    budsConfig = hiResConfig;
                }
                if (budsConfig != null) {
                    Log.d(BudsDetailedInfoViewModel.D1, "low latency config : " + budsConfig.getC());
                    MutableLiveData mutableLiveData2111 = r14.P;
                    if (budsConfig.getC() == 1) {
                        z26 = true;
                    } else {
                        z26 = z;
                    }
                    mutableLiveData2111.i(Boxing.a(z26));
                    c3 = budsConfig.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch low latency config values");
                    c3 = -1;
                }
                budsEntity.setGamingMode(c3);
                DeviceClientImpl deviceClientImplE1112 = r14.E();
                String address1111 = r14.B().getAddress();
                address1111.getClass();
                budsConfigM3 = deviceClientImplE1112.m(21, address1111);
                if (budsConfigM3 instanceof VolumeBoostConfig) {
                    r0 = (VolumeBoostConfig) budsConfigM3;
                } else {
                    r0 = hiResConfig;
                }
                if (r0 != 0) {
                    Log.d(BudsDetailedInfoViewModel.D1, "volume boost config : " + r0.getC());
                    MutableLiveData mutableLiveData2112 = r14.a0;
                    if (r0.getC() == 1) {
                        z24 = true;
                    } else {
                        z24 = z;
                    }
                    mutableLiveData2112.i(Boxing.a(z24));
                    MutableLiveData mutableLiveData2113 = r14.b0;
                    if (r0.b == 1) {
                        z25 = true;
                    } else {
                        z25 = z;
                    }
                    mutableLiveData2113.i(Boxing.a(z25));
                    c4 = r0.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                    c4 = -1;
                }
                budsEntity.setVolumeBoost(c4);
                DeviceClientImpl deviceClientImplE1113 = r14.E();
                String address1112 = r14.B().getAddress();
                address1112.getClass();
                dualConnectionConfigS = deviceClientImplE1113.s(address1112);
                e3.s(dualConnectionConfigS.getC(), dualConnectionConfigS.b, "dual connection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                MutableLiveData mutableLiveData2114 = r14.e0;
                if (dualConnectionConfigS.getC() == 1) {
                    z3 = true;
                } else {
                    z3 = z;
                }
                mutableLiveData2114.i(Boxing.a(z3));
                budsEntity.setDualConnection(dualConnectionConfigS.getC());
                DeviceClientImpl deviceClientImplE1114 = r14.E();
                String address1113 = r14.B().getAddress();
                address1113.getClass();
                dangerDetectionConfigR = deviceClientImplE1114.r(address1113);
                if (dangerDetectionConfigR != null) {
                    e3.s(dangerDetectionConfigR.getC(), dangerDetectionConfigR.b, "danger detection config state: ", ", support : ", BudsDetailedInfoViewModel.D1);
                    r14.z0.i(dangerDetectionConfigR);
                } else {
                    Boxing.b(Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dangerDetection config values"));
                }
                DeviceClientImpl deviceClientImplE1115 = r14.E();
                String address2110 = r14.B().getAddress();
                address2110.getClass();
                budsConfigM4 = deviceClientImplE1115.m(9, address2110);
                if (budsConfigM4 instanceof LeAudioConfig) {
                    r1 = (LeAudioConfig) budsConfigM4;
                } else {
                    r1 = hiResConfig;
                }
                if (r1 != 0) {
                    e3.s(r1.getC(), r1.b, "LeAudio config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                    MutableLiveData mutableLiveData2115 = r14.c0;
                    if (r1.getC() == 1) {
                        z22 = true;
                    } else {
                        z22 = z;
                    }
                    mutableLiveData2115.i(Boxing.a(z22));
                    MutableLiveData mutableLiveData2116 = r14.d0;
                    if (r1.b == 1) {
                        z23 = true;
                    } else {
                        z23 = z;
                    }
                    mutableLiveData2116.i(Boxing.a(z23));
                    c5 = r1.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch dual connection config values");
                    c5 = -1;
                }
                budsEntity.setLeAudio(c5);
                DeviceClientImpl deviceClientImplE2110 = r14.E();
                String address2111 = r14.B().getAddress();
                address2111.getClass();
                crystalTalkConfigP = deviceClientImplE2110.p(address2111);
                if (crystalTalkConfigP != null) {
                    e3.s(crystalTalkConfigP.getC(), crystalTalkConfigP.b, "CrystalTalk config state: ", ",bud support : ", BudsDetailedInfoViewModel.D1);
                    MutableLiveData mutableLiveData2117 = r14.w0;
                    if (crystalTalkConfigP.getC() == 1) {
                        z20 = true;
                    } else {
                        z20 = z;
                    }
                    mutableLiveData2117.i(Boxing.a(z20));
                    MutableLiveData mutableLiveData2118 = r14.x0;
                    if (crystalTalkConfigP.b == 1) {
                        z21 = true;
                    } else {
                        z21 = z;
                    }
                    mutableLiveData2118.i(Boxing.a(z21));
                    c6 = crystalTalkConfigP.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch crystal talk config values");
                    c6 = -1;
                }
                budsEntity.setCrystalTalkConfig(c6);
                DeviceClientImpl deviceClientImplE2111 = r14.E();
                String address2112 = r14.B().getAddress();
                address2112.getClass();
                budsConfigM5 = deviceClientImplE2111.m(25, address2112);
                if (budsConfigM5 instanceof AutoVolumeConfig) {
                    r2 = (AutoVolumeConfig) budsConfigM5;
                } else {
                    r2 = hiResConfig;
                }
                if (r2 != 0) {
                    Log.d(BudsDetailedInfoViewModel.D1, "auto volume config : " + r2.getC());
                    MutableLiveData mutableLiveData2119 = r14.Q;
                    if (r2.getC() == 1) {
                        z18 = true;
                    } else {
                        z18 = z;
                    }
                    mutableLiveData2119.i(Boxing.a(z18));
                    MutableLiveData mutableLiveData318 = r14.S;
                    if (r2.b == 1) {
                        z19 = true;
                    } else {
                        z19 = z;
                    }
                    mutableLiveData318.i(Boxing.a(z19));
                    c7 = r2.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                    c7 = -1;
                }
                budsEntity.setAutoVolume(c7);
                DeviceClientImpl deviceClientImplE2112 = r14.E();
                String address2113 = r14.B().getAddress();
                address2113.getClass();
                budsConfigM6 = deviceClientImplE2112.m(30, address2113);
                if (budsConfigM6 instanceof BassEnhancementConfig) {
                    r3 = (BassEnhancementConfig) budsConfigM6;
                } else {
                    r3 = hiResConfig;
                }
                if (r3 != 0) {
                    Log.d(BudsDetailedInfoViewModel.D1, "bass enhancement config : " + r3.getC());
                    MutableLiveData mutableLiveData319 = r14.R;
                    if (r3.getC() == 1) {
                        z16 = true;
                    } else {
                        z16 = z;
                    }
                    mutableLiveData319.i(Boxing.a(z16));
                    MutableLiveData mutableLiveData3110 = r14.Y;
                    if (r3.b == 1) {
                        z17 = true;
                    } else {
                        z17 = z;
                    }
                    mutableLiveData3110.i(Boxing.a(z17));
                    c8 = r3.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch volume Boost config values");
                    c8 = -1;
                }
                budsEntity.setBassEnhancement(c8);
                DeviceClientImpl deviceClientImplE2113 = r14.E();
                String address2114 = r14.B().getAddress();
                address2114.getClass();
                budsConfigM7 = deviceClientImplE2113.m(27, address2114);
                if (budsConfigM7 instanceof CaseRecordingConfig) {
                    budsConfig2 = (CaseRecordingConfig) budsConfigM7;
                } else {
                    budsConfig2 = hiResConfig;
                }
                if (budsConfig2 != null) {
                    Log.d(BudsDetailedInfoViewModel.D1, "case recording config : " + budsConfig2.getC());
                    MutableLiveData mutableLiveData3111 = r14.y0;
                    if (budsConfig2.getC() == 1) {
                        z15 = true;
                    } else {
                        z15 = z;
                    }
                    mutableLiveData3111.i(Boxing.a(z15));
                    c9 = budsConfig2.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch case recording config values");
                    c9 = -1;
                }
                budsEntity.setCaseRecording(c9);
                DeviceClientImpl deviceClientImplE2114 = r14.E();
                String address2115 = r14.B().getAddress();
                address2115.getClass();
                budsConfigM8 = deviceClientImplE2114.m(39, address2115);
                if (budsConfigM8 instanceof MaxVolumeProtectionConfig) {
                    r4 = (MaxVolumeProtectionConfig) budsConfigM8;
                } else {
                    r4 = hiResConfig;
                }
                if (r4 != 0) {
                    e3.s(r4.b, r4.getC(), "max volume protection config : support ", " state ", BudsDetailedInfoViewModel.D1);
                    if (r4.b == 1) {
                        z13 = true;
                    } else {
                        z13 = z;
                    }
                    mutableLiveData8.i(Boxing.a(z13));
                    if (r4.getC() == 1) {
                        z14 = true;
                    } else {
                        z14 = z;
                    }
                    mutableLiveData7.i(Boxing.a(z14));
                    Attributes attributes9 = Attributes.N0;
                    if (r4.getC() == 1) {
                        r12 = 1;
                    } else {
                        r12 = z;
                    }
                    r14.R(attributes9, r12);
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch max volume protection config values");
                    mutableLiveData8.i(Boxing.a(z));
                    mutableLiveData7.i(Boxing.a(z));
                }
                DeviceClientImpl deviceClientImplE2115 = r14.E();
                String address2116 = r14.B().getAddress();
                address2116.getClass();
                budsConfigM9 = deviceClientImplE2115.m(40, address2116);
                if (budsConfigM9 instanceof BoostVoiceStronglyConfig) {
                    r5 = (BoostVoiceStronglyConfig) budsConfigM9;
                } else {
                    r5 = hiResConfig;
                }
                if (r5 != 0) {
                    e3.s(r5.b, r5.getC(), "boost voice strongly config : support ", " state ", BudsDetailedInfoViewModel.D1);
                    if (r5.b == 1) {
                        z11 = true;
                    } else {
                        z11 = z;
                    }
                    mutableLiveData6.i(Boxing.a(z11));
                    if (r5.getC() == 1) {
                        z12 = true;
                    } else {
                        z12 = z;
                    }
                    mutableLiveData5.i(Boxing.a(z12));
                    Attributes attributes10 = Attributes.M0;
                    if (r5.getC() == 1) {
                        r11 = 1;
                    } else {
                        r11 = z;
                    }
                    r14.R(attributes10, r11);
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch boost voice strongly config values");
                    mutableLiveData6.i(Boxing.a(z));
                    mutableLiveData5.i(Boxing.a(z));
                }
                DeviceClientImpl deviceClientImplE2116 = r14.E();
                String address2117 = r14.B().getAddress();
                address2117.getClass();
                conversationAwarenessConfigO = deviceClientImplE2116.o(address2117);
                if (conversationAwarenessConfigO != null) {
                    e3.s(conversationAwarenessConfigO.b, conversationAwarenessConfigO.getC(), "conversation awareness config : support ", " state ", BudsDetailedInfoViewModel.D1);
                    if (conversationAwarenessConfigO.b == 1) {
                        z9 = true;
                    } else {
                        z9 = z;
                    }
                    mutableLiveData4.i(Boxing.a(z9));
                    if (conversationAwarenessConfigO.getC() == 1) {
                        z10 = true;
                    } else {
                        z10 = z;
                    }
                    mutableLiveData3.i(Boxing.a(z10));
                    MutableLiveData mutableLiveData3112 = r14.K0;
                    i = conversationAwarenessConfigO.d;
                    if (i >= 6) {
                        r8 = z;
                    } else {
                        r8 = z;
                    }
                    mutableLiveData3112.i(Boxing.b(r8));
                    MutableLiveData mutableLiveData3113 = r14.L0;
                    i2 = conversationAwarenessConfigO.e;
                    if (i2 == 15) {
                        r9 = z;
                    } else if (i2 == 30) {
                        r9 = 1;
                    } else if (i2 == 45) {
                        r9 = 2;
                    } else if (i2 != 60) {
                        r9 = z;
                    } else {
                        r9 = 3;
                    }
                    mutableLiveData3113.i(Boxing.b(r9));
                    Attributes attributes11 = Attributes.L0;
                    if (conversationAwarenessConfigO.getC() == 1) {
                        r10 = 1;
                    } else {
                        r10 = z;
                    }
                    r14.R(attributes11, r10);
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch conversation awareness config values");
                    mutableLiveData4.i(Boxing.a(z));
                    mutableLiveData3.i(Boxing.a(z));
                }
                DeviceClientImpl deviceClientImplE2117 = r14.E();
                String address2118 = r14.B().getAddress();
                address2118.getClass();
                budsConfigM10 = deviceClientImplE2117.m(42, address2118);
                if (budsConfigM10 instanceof LeakageCompensationConfig) {
                    r6 = (LeakageCompensationConfig) budsConfigM10;
                } else {
                    r6 = hiResConfig;
                }
                if (r6 != 0) {
                    e3.s(r6.b, r6.getC(), "leakage compensation config : support ", " state ", BudsDetailedInfoViewModel.D1);
                    if (r6.b == 1) {
                        z7 = true;
                    } else {
                        z7 = z;
                    }
                    mutableLiveData2.i(Boxing.a(z7));
                    if (r6.getC() == 1) {
                        z8 = true;
                    } else {
                        z8 = z;
                    }
                    mutableLiveData.i(Boxing.a(z8));
                    Attributes attributes12 = Attributes.O0;
                    if (r6.getC() == 1) {
                        r7 = 1;
                    } else {
                        r7 = z;
                    }
                    r14.R(attributes12, r7);
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch leakage compensation config values");
                    mutableLiveData2.i(Boxing.a(z));
                    mutableLiveData.i(Boxing.a(z));
                }
                DeviceClientImpl deviceClientImplE2118 = r14.E();
                String address2119 = r14.B().getAddress();
                address2119.getClass();
                audioSharingConfigF = deviceClientImplE2118.f(address2119);
                DeviceClientImpl deviceClientImplE2119 = r14.E();
                String address34 = r14.B().getAddress();
                address34.getClass();
                numG = deviceClientImplE2119.g(address34);
                if (audioSharingConfigF != null) {
                    Log.d(BudsDetailedInfoViewModel.D1, "audio share config state: " + numG);
                    Log.d(BudsDetailedInfoViewModel.D1, "audio share config support: " + audioSharingConfigF.b);
                    MutableLiveData mutableLiveData3114 = r14.v;
                    if (audioSharingConfigF.getC() != 0) {
                        z4 = true;
                        if (audioSharingConfigF.getC() != 1) {
                            z5 = z;
                        }
                        mutableLiveData3114.i(Boxing.a(z5));
                        MutableLiveData mutableLiveData3115 = r14.w;
                        if (audioSharingConfigF.b == z4) {
                            z6 = true;
                        } else {
                            z6 = z;
                        }
                        mutableLiveData3115.i(Boxing.a(z6));
                        r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                        c10 = audioSharingConfigF.getC();
                    } else {
                        z4 = true;
                    }
                    z5 = z4;
                    mutableLiveData3114.i(Boxing.a(z5));
                    MutableLiveData mutableLiveData3116 = r14.w;
                    if (audioSharingConfigF.b == z4) {
                        z6 = true;
                    } else {
                        z6 = z;
                    }
                    mutableLiveData3116.i(Boxing.a(z6));
                    r14.M0.i(Boxing.b(audioSharingConfigF.getC()));
                    c10 = audioSharingConfigF.getC();
                } else {
                    Log.e(BudsDetailedInfoViewModel.D1, "unable to fetch audio sharing config values");
                    c10 = -1;
                }
                budsEntity.setAudioSharing(c10);
                BudsDatabaseManager budsDatabaseManagerC8 = r14.C();
                String strG10 = e3.g(r14);
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                batteryDetails2 = batteryDetails;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails2;
                str4 = str2;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = str4;
                hardwareDetails2 = hardwareDetailsU;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                adaptationStatusConfig2 = adaptationStatusConfig9;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                ?? r17 = hiResConfig;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = r17;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = r17;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = r17;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 2;
                objC = budsDatabaseManagerC8.c(strG10, budsDetailedInfoViewModel$fetchBudsValues$1);
                coroutineSingletons = coroutineSingletons5;
                if (objC != coroutineSingletons) {
                    batteryDetails3 = batteryDetails2;
                    str5 = str4;
                    scanBudsEntity = (ScanBudsEntity) objC;
                    if (scanBudsEntity != null) {
                        budsEntity.setModelId(scanBudsEntity.getModelId());
                        budsEntity.setColourCode(scanBudsEntity.getColourCode());
                        r14.getN1().e(scanBudsEntity.getModelId());
                        r14.p1.e(scanBudsEntity.getColourCode());
                    }
                    BudsDatabaseManager budsDatabaseManagerC9 = r14.C();
                    String strG11 = e3.g(r14);
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = str5;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 3;
                    objA = budsDatabaseManagerC9.a(strG11, budsDetailedInfoViewModel$fetchBudsValues$1);
                    if (objA != coroutineSingletons) {
                        hardwareDetails3 = hardwareDetails2;
                        personalizedName = str5;
                        adaptationStatusConfig3 = adaptationStatusConfig2;
                        batteryDetails4 = batteryDetails3;
                        budsEntity3 = budsEntity;
                        budsEntity4 = (BudsEntity) objA;
                        Log.d(BudsDetailedInfoViewModel.D1, "savedEntity: " + budsEntity4);
                        fwVersion = hardwareDetails3.getFwVersion();
                        if (fwVersion == null) {
                            fwVersion = str;
                        }
                        r14.g0.i(fwVersion);
                        BudsDatabaseManager budsDatabaseManagerC10 = r14.C();
                        String strG12 = e3.g(r14);
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = personalizedName;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.r = budsEntity4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 4;
                        objB = budsDatabaseManagerC10.b(strG12, budsDetailedInfoViewModel$fetchBudsValues$1);
                        if (objB != coroutineSingletons) {
                            firmwareEntity = (FirmwareEntity) objB;
                            A = firmwareEntity;
                            if (firmwareEntity == null) {
                                FirmwareEntity.INSTANCE.getClass();
                                A = FirmwareEntity.Companion.a();
                            }
                            Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                            if (StringsKt.B(A.getAddress())) {
                                String address35 = r14.B().getAddress();
                                address35.getClass();
                                A.setAddress(address35);
                            }
                            if (StringsKt.B(A.getModelId())) {
                                A.setModelId(String.valueOf(r14.getN1().d()));
                            }
                            if (StringsKt.B(A.getColorId())) {
                                A.setColorId(String.valueOf(r14.p1.d()));
                            }
                            if (!StringsKt.B(fwVersion)) {
                                A.setCurrentVersionCode(fwVersion);
                                numD0 = StringsKt.d0(fwVersion);
                                if (numD0 != null) {
                                    IntValue = numD0.intValue();
                                } else {
                                    IntValue = z;
                                }
                                A.setCurrentVersion(IntValue);
                            }
                            if (budsEntity4 != null) {
                                personalizedName = budsEntity4.getPersonalizedName();
                            }
                            budsEntity3.setPersonalizedName(personalizedName);
                            r14.u.i(budsEntity3.getPersonalizedName());
                            if (budsEntity4 != null) {
                                i3 = -1;
                                if (budsEntity4.getAncMode() != -1) {
                                    ancMode = budsEntity4.getAncMode();
                                }
                                budsEntity3.setAncMode(ancMode);
                                budsDatabaseManagerC = r14.C();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                                if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig4 = adaptationStatusConfig3;
                                    batteryDetails5 = batteryDetails4;
                                    r13 = A;
                                    hardwareDetails4 = hardwareDetails3;
                                    if (StringsKt.B(r13.getAddress())) {
                                        f = Float.parseFloat(fwVersion);
                                        if (f != 0.0f) {
                                            motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                            if (motoBudsModelD != null) {
                                                r14.S0 = r14.w(motoBudsModelD, f);
                                            } else {
                                                Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                            }
                                        }
                                        if (batteryDetails5.a()) {
                                        }
                                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                        r14.I.i(Boxing.a(true));
                                        r14.t0.i(Boxing.a(true));
                                        r14.R(Attributes.S0, 1);
                                        budsStats = r14.r;
                                        if (budsStats == null) {
                                            Intrinsics.f("mBudsStats");
                                            throw null;
                                        }
                                        bluetoothDeviceB = r14.B();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            adaptationStatusConfig5 = adaptationStatusConfig4;
                                            adaptationStatusConfig4 = adaptationStatusConfig5;
                                        }
                                        break;
                                    } else {
                                        C = r14.C();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                        if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            f = Float.parseFloat(fwVersion);
                                            if (f != 0.0f) {
                                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                                if (motoBudsModelD != null) {
                                                    r14.S0 = r14.w(motoBudsModelD, f);
                                                } else {
                                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                                }
                                            }
                                            if (batteryDetails5.a()) {
                                            }
                                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                            r14.I.i(Boxing.a(true));
                                            r14.t0.i(Boxing.a(true));
                                            r14.R(Attributes.S0, 1);
                                            budsStats = r14.r;
                                            if (budsStats == null) {
                                                Intrinsics.f("mBudsStats");
                                                throw null;
                                            }
                                            bluetoothDeviceB = r14.B();
                                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                                adaptationStatusConfig4 = adaptationStatusConfig5;
                                            }
                                        }
                                        break;
                                    }
                                    if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                        BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                    }
                                    return Unit.a;
                                }
                            } else {
                                i3 = -1;
                            }
                            ancMode = i3;
                            budsEntity3.setAncMode(ancMode);
                            budsDatabaseManagerC = r14.C();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                            if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                adaptationStatusConfig4 = adaptationStatusConfig3;
                                batteryDetails5 = batteryDetails4;
                                r13 = A;
                                hardwareDetails4 = hardwareDetails3;
                                if (StringsKt.B(r13.getAddress())) {
                                    f = Float.parseFloat(fwVersion);
                                    if (f != 0.0f) {
                                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                        if (motoBudsModelD != null) {
                                            r14.S0 = r14.w(motoBudsModelD, f);
                                        } else {
                                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                        }
                                    }
                                    if (batteryDetails5.a()) {
                                    }
                                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                    r14.I.i(Boxing.a(true));
                                    r14.t0.i(Boxing.a(true));
                                    r14.R(Attributes.S0, 1);
                                    budsStats = r14.r;
                                    if (budsStats == null) {
                                        Intrinsics.f("mBudsStats");
                                        throw null;
                                    }
                                    bluetoothDeviceB = r14.B();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig5 = adaptationStatusConfig4;
                                        adaptationStatusConfig4 = adaptationStatusConfig5;
                                    }
                                    break;
                                } else {
                                    C = r14.C();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                    if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        f = Float.parseFloat(fwVersion);
                                        if (f != 0.0f) {
                                            motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                            if (motoBudsModelD != null) {
                                                r14.S0 = r14.w(motoBudsModelD, f);
                                            } else {
                                                Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                            }
                                        }
                                        if (batteryDetails5.a()) {
                                        }
                                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                        r14.I.i(Boxing.a(true));
                                        r14.t0.i(Boxing.a(true));
                                        r14.R(Attributes.S0, 1);
                                        budsStats = r14.r;
                                        if (budsStats == null) {
                                            Intrinsics.f("mBudsStats");
                                            throw null;
                                        }
                                        bluetoothDeviceB = r14.B();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            adaptationStatusConfig5 = adaptationStatusConfig4;
                                            adaptationStatusConfig4 = adaptationStatusConfig5;
                                        }
                                    }
                                    break;
                                }
                                if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                    BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                }
                                return Unit.a;
                            }
                        }
                    }
                }
                return coroutineSingletons;
            case 2:
                AdaptationStatusConfig adaptationStatusConfig10 = this.n;
                hardwareDetails2 = this.m;
                str5 = this.l;
                BatteryDetails batteryDetails7 = this.k;
                z = false;
                budsEntity = this.j;
                ResultKt.b(obj);
                coroutineSingletons = coroutineSingletons2;
                str = "";
                batteryDetails3 = batteryDetails7;
                adaptationStatusConfig2 = adaptationStatusConfig10;
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                objC = obj;
                scanBudsEntity = (ScanBudsEntity) objC;
                if (scanBudsEntity != null) {
                    budsEntity.setModelId(scanBudsEntity.getModelId());
                    budsEntity.setColourCode(scanBudsEntity.getColourCode());
                    r14.getN1().e(scanBudsEntity.getModelId());
                    r14.p1.e(scanBudsEntity.getColourCode());
                }
                BudsDatabaseManager budsDatabaseManagerC11 = r14.C();
                String strG13 = e3.g(r14);
                budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails3;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = str5;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails2;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig2;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 3;
                objA = budsDatabaseManagerC11.a(strG13, budsDetailedInfoViewModel$fetchBudsValues$1);
                if (objA != coroutineSingletons) {
                    hardwareDetails3 = hardwareDetails2;
                    personalizedName = str5;
                    adaptationStatusConfig3 = adaptationStatusConfig2;
                    batteryDetails4 = batteryDetails3;
                    budsEntity3 = budsEntity;
                    budsEntity4 = (BudsEntity) objA;
                    Log.d(BudsDetailedInfoViewModel.D1, "savedEntity: " + budsEntity4);
                    fwVersion = hardwareDetails3.getFwVersion();
                    if (fwVersion == null) {
                        fwVersion = str;
                    }
                    r14.g0.i(fwVersion);
                    BudsDatabaseManager budsDatabaseManagerC12 = r14.C();
                    String strG14 = e3.g(r14);
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = personalizedName;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.r = budsEntity4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 4;
                    objB = budsDatabaseManagerC12.b(strG14, budsDetailedInfoViewModel$fetchBudsValues$1);
                    if (objB != coroutineSingletons) {
                        firmwareEntity = (FirmwareEntity) objB;
                        A = firmwareEntity;
                        if (firmwareEntity == null) {
                            FirmwareEntity.INSTANCE.getClass();
                            A = FirmwareEntity.Companion.a();
                        }
                        Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                        if (StringsKt.B(A.getAddress())) {
                            String address36 = r14.B().getAddress();
                            address36.getClass();
                            A.setAddress(address36);
                        }
                        if (StringsKt.B(A.getModelId())) {
                            A.setModelId(String.valueOf(r14.getN1().d()));
                        }
                        if (StringsKt.B(A.getColorId())) {
                            A.setColorId(String.valueOf(r14.p1.d()));
                        }
                        if (!StringsKt.B(fwVersion)) {
                            A.setCurrentVersionCode(fwVersion);
                            numD0 = StringsKt.d0(fwVersion);
                            if (numD0 != null) {
                                IntValue = numD0.intValue();
                            } else {
                                IntValue = z;
                            }
                            A.setCurrentVersion(IntValue);
                        }
                        if (budsEntity4 != null) {
                            personalizedName = budsEntity4.getPersonalizedName();
                        }
                        budsEntity3.setPersonalizedName(personalizedName);
                        r14.u.i(budsEntity3.getPersonalizedName());
                        if (budsEntity4 != null) {
                            i3 = -1;
                            if (budsEntity4.getAncMode() != -1) {
                                ancMode = budsEntity4.getAncMode();
                            }
                            budsEntity3.setAncMode(ancMode);
                            budsDatabaseManagerC = r14.C();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                            if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                adaptationStatusConfig4 = adaptationStatusConfig3;
                                batteryDetails5 = batteryDetails4;
                                r13 = A;
                                hardwareDetails4 = hardwareDetails3;
                                if (StringsKt.B(r13.getAddress())) {
                                    f = Float.parseFloat(fwVersion);
                                    if (f != 0.0f) {
                                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                        if (motoBudsModelD != null) {
                                            r14.S0 = r14.w(motoBudsModelD, f);
                                        } else {
                                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                        }
                                    }
                                    if (batteryDetails5.a()) {
                                    }
                                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                    r14.I.i(Boxing.a(true));
                                    r14.t0.i(Boxing.a(true));
                                    r14.R(Attributes.S0, 1);
                                    budsStats = r14.r;
                                    if (budsStats == null) {
                                        Intrinsics.f("mBudsStats");
                                        throw null;
                                    }
                                    bluetoothDeviceB = r14.B();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig5 = adaptationStatusConfig4;
                                        adaptationStatusConfig4 = adaptationStatusConfig5;
                                    }
                                    break;
                                } else {
                                    C = r14.C();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                    if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        f = Float.parseFloat(fwVersion);
                                        if (f != 0.0f) {
                                            motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                            if (motoBudsModelD != null) {
                                                r14.S0 = r14.w(motoBudsModelD, f);
                                            } else {
                                                Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                            }
                                        }
                                        if (batteryDetails5.a()) {
                                        }
                                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                        r14.I.i(Boxing.a(true));
                                        r14.t0.i(Boxing.a(true));
                                        r14.R(Attributes.S0, 1);
                                        budsStats = r14.r;
                                        if (budsStats == null) {
                                            Intrinsics.f("mBudsStats");
                                            throw null;
                                        }
                                        bluetoothDeviceB = r14.B();
                                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                            adaptationStatusConfig5 = adaptationStatusConfig4;
                                            adaptationStatusConfig4 = adaptationStatusConfig5;
                                        }
                                    }
                                    break;
                                }
                                if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                    BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                                }
                                return Unit.a;
                            }
                        } else {
                            i3 = -1;
                        }
                        ancMode = i3;
                        budsEntity3.setAncMode(ancMode);
                        budsDatabaseManagerC = r14.C();
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                        budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                        if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                            adaptationStatusConfig4 = adaptationStatusConfig3;
                            batteryDetails5 = batteryDetails4;
                            r13 = A;
                            hardwareDetails4 = hardwareDetails3;
                            if (StringsKt.B(r13.getAddress())) {
                                f = Float.parseFloat(fwVersion);
                                if (f != 0.0f) {
                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                    if (motoBudsModelD != null) {
                                        r14.S0 = r14.w(motoBudsModelD, f);
                                    } else {
                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                    }
                                }
                                if (batteryDetails5.a()) {
                                }
                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                r14.I.i(Boxing.a(true));
                                r14.t0.i(Boxing.a(true));
                                r14.R(Attributes.S0, 1);
                                budsStats = r14.r;
                                if (budsStats == null) {
                                    Intrinsics.f("mBudsStats");
                                    throw null;
                                }
                                bluetoothDeviceB = r14.B();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                }
                                break;
                            } else {
                                C = r14.C();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    f = Float.parseFloat(fwVersion);
                                    if (f != 0.0f) {
                                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                        if (motoBudsModelD != null) {
                                            r14.S0 = r14.w(motoBudsModelD, f);
                                        } else {
                                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                        }
                                    }
                                    if (batteryDetails5.a()) {
                                    }
                                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                    r14.I.i(Boxing.a(true));
                                    r14.t0.i(Boxing.a(true));
                                    r14.R(Attributes.S0, 1);
                                    budsStats = r14.r;
                                    if (budsStats == null) {
                                        Intrinsics.f("mBudsStats");
                                        throw null;
                                    }
                                    bluetoothDeviceB = r14.B();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig5 = adaptationStatusConfig4;
                                        adaptationStatusConfig4 = adaptationStatusConfig5;
                                    }
                                }
                                break;
                            }
                            if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                            }
                            return Unit.a;
                        }
                    }
                }
                return coroutineSingletons;
            case 3:
                AdaptationStatusConfig adaptationStatusConfig11 = this.n;
                HardwareDetails hardwareDetails5 = this.m;
                String str9 = this.l;
                batteryDetails4 = this.k;
                budsEntity3 = this.j;
                ResultKt.b(obj);
                coroutineSingletons = coroutineSingletons2;
                str = "";
                z = false;
                personalizedName = str9;
                hardwareDetails3 = hardwareDetails5;
                adaptationStatusConfig3 = adaptationStatusConfig11;
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                objA = obj;
                budsEntity4 = (BudsEntity) objA;
                Log.d(BudsDetailedInfoViewModel.D1, "savedEntity: " + budsEntity4);
                fwVersion = hardwareDetails3.getFwVersion();
                if (fwVersion == null) {
                    fwVersion = str;
                }
                r14.g0.i(fwVersion);
                BudsDatabaseManager budsDatabaseManagerC13 = r14.C();
                String strG15 = e3.g(r14);
                budsDetailedInfoViewModel$fetchBudsValues$1.j = budsEntity3;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = personalizedName;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.r = budsEntity4;
                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 4;
                objB = budsDatabaseManagerC13.b(strG15, budsDetailedInfoViewModel$fetchBudsValues$1);
                if (objB != coroutineSingletons) {
                    firmwareEntity = (FirmwareEntity) objB;
                    A = firmwareEntity;
                    if (firmwareEntity == null) {
                        FirmwareEntity.INSTANCE.getClass();
                        A = FirmwareEntity.Companion.a();
                    }
                    Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                    if (StringsKt.B(A.getAddress())) {
                        String address37 = r14.B().getAddress();
                        address37.getClass();
                        A.setAddress(address37);
                    }
                    if (StringsKt.B(A.getModelId())) {
                        A.setModelId(String.valueOf(r14.getN1().d()));
                    }
                    if (StringsKt.B(A.getColorId())) {
                        A.setColorId(String.valueOf(r14.p1.d()));
                    }
                    if (!StringsKt.B(fwVersion)) {
                        A.setCurrentVersionCode(fwVersion);
                        numD0 = StringsKt.d0(fwVersion);
                        if (numD0 != null) {
                            IntValue = numD0.intValue();
                        } else {
                            IntValue = z;
                        }
                        A.setCurrentVersion(IntValue);
                    }
                    if (budsEntity4 != null) {
                        personalizedName = budsEntity4.getPersonalizedName();
                    }
                    budsEntity3.setPersonalizedName(personalizedName);
                    r14.u.i(budsEntity3.getPersonalizedName());
                    if (budsEntity4 != null) {
                        i3 = -1;
                        if (budsEntity4.getAncMode() != -1) {
                            ancMode = budsEntity4.getAncMode();
                        }
                        budsEntity3.setAncMode(ancMode);
                        budsDatabaseManagerC = r14.C();
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                        budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                        if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                            adaptationStatusConfig4 = adaptationStatusConfig3;
                            batteryDetails5 = batteryDetails4;
                            r13 = A;
                            hardwareDetails4 = hardwareDetails3;
                            if (StringsKt.B(r13.getAddress())) {
                                f = Float.parseFloat(fwVersion);
                                if (f != 0.0f) {
                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                    if (motoBudsModelD != null) {
                                        r14.S0 = r14.w(motoBudsModelD, f);
                                    } else {
                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                    }
                                }
                                if (batteryDetails5.a()) {
                                }
                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                r14.I.i(Boxing.a(true));
                                r14.t0.i(Boxing.a(true));
                                r14.R(Attributes.S0, 1);
                                budsStats = r14.r;
                                if (budsStats == null) {
                                    Intrinsics.f("mBudsStats");
                                    throw null;
                                }
                                bluetoothDeviceB = r14.B();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                }
                                break;
                            } else {
                                C = r14.C();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                                if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    f = Float.parseFloat(fwVersion);
                                    if (f != 0.0f) {
                                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                        if (motoBudsModelD != null) {
                                            r14.S0 = r14.w(motoBudsModelD, f);
                                        } else {
                                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                        }
                                    }
                                    if (batteryDetails5.a()) {
                                    }
                                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                    r14.I.i(Boxing.a(true));
                                    r14.t0.i(Boxing.a(true));
                                    r14.R(Attributes.S0, 1);
                                    budsStats = r14.r;
                                    if (budsStats == null) {
                                        Intrinsics.f("mBudsStats");
                                        throw null;
                                    }
                                    bluetoothDeviceB = r14.B();
                                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                        adaptationStatusConfig5 = adaptationStatusConfig4;
                                        adaptationStatusConfig4 = adaptationStatusConfig5;
                                    }
                                }
                                break;
                            }
                            if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                                BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                            }
                            return Unit.a;
                        }
                    } else {
                        i3 = -1;
                    }
                    ancMode = i3;
                    budsEntity3.setAncMode(ancMode);
                    budsDatabaseManagerC = r14.C();
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                    budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                    if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                        adaptationStatusConfig4 = adaptationStatusConfig3;
                        batteryDetails5 = batteryDetails4;
                        r13 = A;
                        hardwareDetails4 = hardwareDetails3;
                        if (StringsKt.B(r13.getAddress())) {
                            f = Float.parseFloat(fwVersion);
                            if (f != 0.0f) {
                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                if (motoBudsModelD != null) {
                                    r14.S0 = r14.w(motoBudsModelD, f);
                                } else {
                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                }
                            }
                            if (batteryDetails5.a()) {
                            }
                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                            r14.I.i(Boxing.a(true));
                            r14.t0.i(Boxing.a(true));
                            r14.R(Attributes.S0, 1);
                            budsStats = r14.r;
                            if (budsStats == null) {
                                Intrinsics.f("mBudsStats");
                                throw null;
                            }
                            bluetoothDeviceB = r14.B();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                adaptationStatusConfig4 = adaptationStatusConfig5;
                            }
                            break;
                        } else {
                            C = r14.C();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                            if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                f = Float.parseFloat(fwVersion);
                                if (f != 0.0f) {
                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                    if (motoBudsModelD != null) {
                                        r14.S0 = r14.w(motoBudsModelD, f);
                                    } else {
                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                    }
                                }
                                if (batteryDetails5.a()) {
                                }
                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                r14.I.i(Boxing.a(true));
                                r14.t0.i(Boxing.a(true));
                                r14.R(Attributes.S0, 1);
                                budsStats = r14.r;
                                if (budsStats == null) {
                                    Intrinsics.f("mBudsStats");
                                    throw null;
                                }
                                bluetoothDeviceB = r14.B();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                }
                            }
                            break;
                        }
                        if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                            BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                        }
                        return Unit.a;
                    }
                }
                return coroutineSingletons;
            case 4:
                String str10 = this.s;
                budsEntity4 = this.r;
                adaptationStatusConfig3 = this.n;
                hardwareDetails3 = this.m;
                personalizedName = this.l;
                batteryDetails4 = this.k;
                budsEntity3 = this.j;
                ResultKt.b(obj);
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                fwVersion = str10;
                coroutineSingletons = coroutineSingletons2;
                z = false;
                objB = obj;
                firmwareEntity = (FirmwareEntity) objB;
                A = firmwareEntity;
                if (firmwareEntity == null) {
                    FirmwareEntity.INSTANCE.getClass();
                    A = FirmwareEntity.Companion.a();
                }
                Log.d(BudsDetailedInfoViewModel.D1, "firmwareEntity: " + A);
                if (StringsKt.B(A.getAddress())) {
                    String address38 = r14.B().getAddress();
                    address38.getClass();
                    A.setAddress(address38);
                }
                if (StringsKt.B(A.getModelId())) {
                    A.setModelId(String.valueOf(r14.getN1().d()));
                }
                if (StringsKt.B(A.getColorId())) {
                    A.setColorId(String.valueOf(r14.p1.d()));
                }
                if (!StringsKt.B(fwVersion)) {
                    A.setCurrentVersionCode(fwVersion);
                    numD0 = StringsKt.d0(fwVersion);
                    if (numD0 != null) {
                        IntValue = numD0.intValue();
                    } else {
                        IntValue = z;
                    }
                    A.setCurrentVersion(IntValue);
                }
                if (budsEntity4 != null) {
                    personalizedName = budsEntity4.getPersonalizedName();
                }
                budsEntity3.setPersonalizedName(personalizedName);
                r14.u.i(budsEntity3.getPersonalizedName());
                if (budsEntity4 != null) {
                    i3 = -1;
                    if (budsEntity4.getAncMode() != -1) {
                        ancMode = budsEntity4.getAncMode();
                    }
                    budsEntity3.setAncMode(ancMode);
                    budsDatabaseManagerC = r14.C();
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                    budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                    if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                        adaptationStatusConfig4 = adaptationStatusConfig3;
                        batteryDetails5 = batteryDetails4;
                        r13 = A;
                        hardwareDetails4 = hardwareDetails3;
                        if (StringsKt.B(r13.getAddress())) {
                            f = Float.parseFloat(fwVersion);
                            if (f != 0.0f) {
                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                if (motoBudsModelD != null) {
                                    r14.S0 = r14.w(motoBudsModelD, f);
                                } else {
                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                }
                            }
                            if (batteryDetails5.a()) {
                            }
                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                            r14.I.i(Boxing.a(true));
                            r14.t0.i(Boxing.a(true));
                            r14.R(Attributes.S0, 1);
                            budsStats = r14.r;
                            if (budsStats == null) {
                                Intrinsics.f("mBudsStats");
                                throw null;
                            }
                            bluetoothDeviceB = r14.B();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                adaptationStatusConfig4 = adaptationStatusConfig5;
                            }
                            break;
                        } else {
                            C = r14.C();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                            if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                f = Float.parseFloat(fwVersion);
                                if (f != 0.0f) {
                                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                    if (motoBudsModelD != null) {
                                        r14.S0 = r14.w(motoBudsModelD, f);
                                    } else {
                                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                    }
                                }
                                if (batteryDetails5.a()) {
                                }
                                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                                r14.I.i(Boxing.a(true));
                                r14.t0.i(Boxing.a(true));
                                r14.R(Attributes.S0, 1);
                                budsStats = r14.r;
                                if (budsStats == null) {
                                    Intrinsics.f("mBudsStats");
                                    throw null;
                                }
                                bluetoothDeviceB = r14.B();
                                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                    adaptationStatusConfig5 = adaptationStatusConfig4;
                                    adaptationStatusConfig4 = adaptationStatusConfig5;
                                }
                            }
                            break;
                        }
                        if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                            BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                        }
                        return Unit.a;
                    }
                    return coroutineSingletons;
                }
                i3 = -1;
                ancMode = i3;
                budsEntity3.setAncMode(ancMode);
                budsDatabaseManagerC = r14.C();
                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails4;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails3;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig3;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                budsDetailedInfoViewModel$fetchBudsValues$1.t = A;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 5;
                if (budsDatabaseManagerC.f(budsEntity3, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                    adaptationStatusConfig4 = adaptationStatusConfig3;
                    batteryDetails5 = batteryDetails4;
                    r13 = A;
                    hardwareDetails4 = hardwareDetails3;
                    if (StringsKt.B(r13.getAddress())) {
                        f = Float.parseFloat(fwVersion);
                        if (f != 0.0f) {
                            motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                            if (motoBudsModelD != null) {
                                r14.S0 = r14.w(motoBudsModelD, f);
                            } else {
                                Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                            }
                        }
                        if (batteryDetails5.a()) {
                        }
                        Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                        r14.I.i(Boxing.a(true));
                        r14.t0.i(Boxing.a(true));
                        r14.R(Attributes.S0, 1);
                        budsStats = r14.r;
                        if (budsStats == null) {
                            Intrinsics.f("mBudsStats");
                            throw null;
                        }
                        bluetoothDeviceB = r14.B();
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                        if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                            adaptationStatusConfig5 = adaptationStatusConfig4;
                            adaptationStatusConfig4 = adaptationStatusConfig5;
                        }
                        break;
                    } else {
                        C = r14.C();
                        budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                        budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                        budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                        budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                        budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                        if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                            f = Float.parseFloat(fwVersion);
                            if (f != 0.0f) {
                                motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                                if (motoBudsModelD != null) {
                                    r14.S0 = r14.w(motoBudsModelD, f);
                                } else {
                                    Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                                }
                            }
                            if (batteryDetails5.a()) {
                            }
                            Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                            r14.I.i(Boxing.a(true));
                            r14.t0.i(Boxing.a(true));
                            r14.R(Attributes.S0, 1);
                            budsStats = r14.r;
                            if (budsStats == null) {
                                Intrinsics.f("mBudsStats");
                                throw null;
                            }
                            bluetoothDeviceB = r14.B();
                            budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                            budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                            budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                            if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                                adaptationStatusConfig5 = adaptationStatusConfig4;
                                adaptationStatusConfig4 = adaptationStatusConfig5;
                            }
                        }
                        break;
                    }
                    if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                        BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                    }
                    return Unit.a;
                }
                return coroutineSingletons;
            case 5:
                FirmwareEntity firmwareEntity2 = this.t;
                String str11 = this.s;
                AdaptationStatusConfig adaptationStatusConfig12 = this.n;
                hardwareDetails3 = this.m;
                BatteryDetails batteryDetails8 = this.k;
                ResultKt.b(obj);
                coroutineSingletons = coroutineSingletons2;
                r13 = firmwareEntity2;
                adaptationStatusConfig4 = adaptationStatusConfig12;
                batteryDetails5 = batteryDetails8;
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                fwVersion = str11;
                hardwareDetails4 = hardwareDetails3;
                if (StringsKt.B(r13.getAddress())) {
                    f = Float.parseFloat(fwVersion);
                    if (f != 0.0f) {
                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                        if (motoBudsModelD != null) {
                            r14.S0 = r14.w(motoBudsModelD, f);
                        } else {
                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                        }
                    }
                    if (batteryDetails5.a()) {
                        break;
                    }
                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                    r14.I.i(Boxing.a(true));
                    r14.t0.i(Boxing.a(true));
                    r14.R(Attributes.S0, 1);
                    budsStats = r14.r;
                    if (budsStats == null) {
                        Intrinsics.f("mBudsStats");
                        throw null;
                    }
                    bluetoothDeviceB = r14.B();
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                        adaptationStatusConfig5 = adaptationStatusConfig4;
                        adaptationStatusConfig4 = adaptationStatusConfig5;
                    }
                    return coroutineSingletons;
                }
                C = r14.C();
                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = batteryDetails5;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = hardwareDetails4;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.s = fwVersion;
                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 6;
                if (C.f(r13, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                    f = Float.parseFloat(fwVersion);
                    if (f != 0.0f) {
                        motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                        if (motoBudsModelD != null) {
                            r14.S0 = r14.w(motoBudsModelD, f);
                        } else {
                            Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                        }
                    }
                    if (batteryDetails5.a()) {
                    }
                    Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                    r14.I.i(Boxing.a(true));
                    r14.t0.i(Boxing.a(true));
                    r14.R(Attributes.S0, 1);
                    budsStats = r14.r;
                    if (budsStats == null) {
                        Intrinsics.f("mBudsStats");
                        throw null;
                    }
                    bluetoothDeviceB = r14.B();
                    budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                    budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                    budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                    if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                        adaptationStatusConfig5 = adaptationStatusConfig4;
                        adaptationStatusConfig4 = adaptationStatusConfig5;
                    }
                    break;
                }
                return coroutineSingletons;
                if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                    BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                }
                return Unit.a;
            case 6:
                String str12 = this.s;
                adaptationStatusConfig4 = this.n;
                hardwareDetails4 = this.m;
                batteryDetails5 = this.k;
                ResultKt.b(obj);
                budsDetailedInfoViewModel$fetchBudsValues$1 = this;
                fwVersion = str12;
                coroutineSingletons = coroutineSingletons2;
                f = Float.parseFloat(fwVersion);
                if (f != 0.0f) {
                    motoBudsModelD = r14.j.d(String.valueOf(r14.getN1().d()), String.valueOf(r14.p1.d()));
                    if (motoBudsModelD != null) {
                        r14.S0 = r14.w(motoBudsModelD, f);
                    } else {
                        Boxing.b(Log.w(BudsDetailedInfoViewModel.D1, "fetchBudsValues: Failed to resolve MotoBudsModel dynamically for modelId=" + r14.getN1().d() + " colorId=" + r14.p1.d()));
                    }
                }
                if (batteryDetails5.a()) {
                    break;
                }
                Log.i(BudsDetailedInfoViewModel.D1, "fetchBudsValues: making fetch status true");
                r14.I.i(Boxing.a(true));
                r14.t0.i(Boxing.a(true));
                r14.R(Attributes.S0, 1);
                budsStats = r14.r;
                if (budsStats == null) {
                    Intrinsics.f("mBudsStats");
                    throw null;
                }
                bluetoothDeviceB = r14.B();
                budsDetailedInfoViewModel$fetchBudsValues$1.j = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.k = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.l = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.m = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.n = adaptationStatusConfig4;
                budsDetailedInfoViewModel$fetchBudsValues$1.o = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.p = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.q = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.r = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.s = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.t = null;
                budsDetailedInfoViewModel$fetchBudsValues$1.u = 7;
                if (budsStats.d(bluetoothDeviceB, budsDetailedInfoViewModel$fetchBudsValues$1) != coroutineSingletons) {
                    adaptationStatusConfig5 = adaptationStatusConfig4;
                    adaptationStatusConfig4 = adaptationStatusConfig5;
                    if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                        BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                    }
                    return Unit.a;
                }
                return coroutineSingletons;
            case 7:
                adaptationStatusConfig5 = this.n;
                ResultKt.b(obj);
                adaptationStatusConfig4 = adaptationStatusConfig5;
                if (!r14.j.f(String.valueOf(r14.getN1().d()), BudsFeature.ADAPTIVE_HEARING, null)) {
                    BuildersKt.c(ViewModelKt.a(r14), Dispatchers.a(), null, new AnonymousClass1(r14, null), 2);
                }
                return Unit.a;
            default:
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
