package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.dao.BudsDAO;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsRepository;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BudsRepository {
    public final BudsDAO a;
    public final MutexImpl b;

    public BudsRepository(BudsDAO budsDAO) {
        budsDAO.getClass();
        this.a = budsDAO;
        this.b = new MutexImpl();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
    public final Object a(ScanBudsEntity scanBudsEntity, ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$delete$1 budsRepository$delete$1;
        Mutex mutex;
        int i;
        Object obj;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$delete$1) {
            budsRepository$delete$1 = (BudsRepository$delete$1) continuationImpl;
            int i2 = budsRepository$delete$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$delete$1.n = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$delete$1 = new BudsRepository$delete$1(this, continuationImpl);
            }
        } else {
            budsRepository$delete$1 = new BudsRepository$delete$1(this, continuationImpl);
        }
        Object obj2 = budsRepository$delete$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$delete$1.n;
        try {
            if (i3 == 0) {
                ResultKt.b(obj2);
                budsRepository$delete$1.i = scanBudsEntity;
                mutex = this.b;
                budsRepository$delete$1.j = mutex;
                i = 0;
                budsRepository$delete$1.k = 0;
                budsRepository$delete$1.n = 1;
                obj = scanBudsEntity;
                if (mutex.a(budsRepository$delete$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$delete$1.j;
                try {
                    ResultKt.b(obj2);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i4 = budsRepository$delete$1.k;
            Mutex mutex3 = budsRepository$delete$1.j;
            Object obj3 = budsRepository$delete$1.i;
            ResultKt.b(obj2);
            mutex = mutex3;
            i = i4;
            obj = obj3;
            BudsDAO budsDAO = this.a;
            budsRepository$delete$1.i = null;
            budsRepository$delete$1.j = mutex;
            budsRepository$delete$1.k = i;
            budsRepository$delete$1.n = 2;
            if (budsDAO.a(obj, budsRepository$delete$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$deleteBudMetricsEntityTable$1 budsRepository$deleteBudMetricsEntityTable$1;
        Mutex mutex;
        int i;
        Throwable th;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$deleteBudMetricsEntityTable$1) {
            budsRepository$deleteBudMetricsEntityTable$1 = (BudsRepository$deleteBudMetricsEntityTable$1) continuationImpl;
            int i2 = budsRepository$deleteBudMetricsEntityTable$1.m;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$deleteBudMetricsEntityTable$1.m = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$deleteBudMetricsEntityTable$1 = new BudsRepository$deleteBudMetricsEntityTable$1(this, continuationImpl);
            }
        } else {
            budsRepository$deleteBudMetricsEntityTable$1 = new BudsRepository$deleteBudMetricsEntityTable$1(this, continuationImpl);
        }
        Object obj = budsRepository$deleteBudMetricsEntityTable$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$deleteBudMetricsEntityTable$1.m;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                mutex = this.b;
                budsRepository$deleteBudMetricsEntityTable$1.i = mutex;
                i = 0;
                budsRepository$deleteBudMetricsEntityTable$1.j = 0;
                budsRepository$deleteBudMetricsEntityTable$1.m = 1;
                if (mutex.a(budsRepository$deleteBudMetricsEntityTable$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$deleteBudMetricsEntityTable$1.i;
                try {
                    ResultKt.b(obj);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.d(null);
                    throw th;
                }
            }
            i = budsRepository$deleteBudMetricsEntityTable$1.j;
            Mutex mutex3 = budsRepository$deleteBudMetricsEntityTable$1.i;
            ResultKt.b(obj);
            mutex = mutex3;
            BudsDAO budsDAO = this.a;
            budsRepository$deleteBudMetricsEntityTable$1.i = mutex;
            budsRepository$deleteBudMetricsEntityTable$1.j = i;
            budsRepository$deleteBudMetricsEntityTable$1.m = 2;
            if (budsDAO.b(budsRepository$deleteBudMetricsEntityTable$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$updateCustomEqualizerForMacAddress$1 budsRepository$updateCustomEqualizerForMacAddress$1;
        int i;
        String str3;
        Mutex mutex;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$updateCustomEqualizerForMacAddress$1) {
            budsRepository$updateCustomEqualizerForMacAddress$1 = (BudsRepository$updateCustomEqualizerForMacAddress$1) continuationImpl;
            int i2 = budsRepository$updateCustomEqualizerForMacAddress$1.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$updateCustomEqualizerForMacAddress$1.o = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$updateCustomEqualizerForMacAddress$1 = new BudsRepository$updateCustomEqualizerForMacAddress$1(this, continuationImpl);
            }
        } else {
            budsRepository$updateCustomEqualizerForMacAddress$1 = new BudsRepository$updateCustomEqualizerForMacAddress$1(this, continuationImpl);
        }
        Object obj = budsRepository$updateCustomEqualizerForMacAddress$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$updateCustomEqualizerForMacAddress$1.o;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                BudsLogger.a("BudsRepository", "macAddress=" + str + " , equalizerSetting=" + str2);
                budsRepository$updateCustomEqualizerForMacAddress$1.i = str;
                budsRepository$updateCustomEqualizerForMacAddress$1.j = str2;
                MutexImpl mutexImpl = this.b;
                budsRepository$updateCustomEqualizerForMacAddress$1.k = mutexImpl;
                i = 0;
                budsRepository$updateCustomEqualizerForMacAddress$1.l = 0;
                budsRepository$updateCustomEqualizerForMacAddress$1.o = 1;
                if (mutexImpl.a(budsRepository$updateCustomEqualizerForMacAddress$1) != coroutineSingletons) {
                    str3 = str2;
                    mutex = mutexImpl;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$updateCustomEqualizerForMacAddress$1.k;
                try {
                    ResultKt.b(obj);
                    Unit unit = Unit.a;
                    mutex2.d(null);
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i4 = budsRepository$updateCustomEqualizerForMacAddress$1.l;
            mutex = budsRepository$updateCustomEqualizerForMacAddress$1.k;
            String str4 = budsRepository$updateCustomEqualizerForMacAddress$1.j;
            String str5 = budsRepository$updateCustomEqualizerForMacAddress$1.i;
            ResultKt.b(obj);
            str3 = str4;
            i = i4;
            str = str5;
            BudsDAO budsDAO = this.a;
            budsRepository$updateCustomEqualizerForMacAddress$1.i = null;
            budsRepository$updateCustomEqualizerForMacAddress$1.j = null;
            budsRepository$updateCustomEqualizerForMacAddress$1.k = mutex;
            budsRepository$updateCustomEqualizerForMacAddress$1.l = i;
            budsRepository$updateCustomEqualizerForMacAddress$1.o = 2;
            if (budsDAO.r(str, str3, budsRepository$updateCustomEqualizerForMacAddress$1) != coroutineSingletons) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.d(null);
                return unit2;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, int i, ContinuationImpl continuationImpl) {
        BudsRepository$updateLiveTranslation$1 budsRepository$updateLiveTranslation$1;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$updateLiveTranslation$1) {
            budsRepository$updateLiveTranslation$1 = (BudsRepository$updateLiveTranslation$1) continuationImpl;
            int i3 = budsRepository$updateLiveTranslation$1.o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                budsRepository$updateLiveTranslation$1.o = i3 - Integer.MIN_VALUE;
            } else {
                budsRepository$updateLiveTranslation$1 = new BudsRepository$updateLiveTranslation$1(this, continuationImpl);
            }
        } else {
            budsRepository$updateLiveTranslation$1 = new BudsRepository$updateLiveTranslation$1(this, continuationImpl);
        }
        Object obj = budsRepository$updateLiveTranslation$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = budsRepository$updateLiveTranslation$1.o;
        try {
            if (i4 == 0) {
                ResultKt.b(obj);
                budsRepository$updateLiveTranslation$1.i = str;
                mutex = this.b;
                budsRepository$updateLiveTranslation$1.j = mutex;
                budsRepository$updateLiveTranslation$1.k = i;
                i2 = 0;
                budsRepository$updateLiveTranslation$1.l = 0;
                budsRepository$updateLiveTranslation$1.o = 1;
                if (mutex.a(budsRepository$updateLiveTranslation$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$updateLiveTranslation$1.j;
                try {
                    ResultKt.b(obj);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i5 = budsRepository$updateLiveTranslation$1.l;
            i = budsRepository$updateLiveTranslation$1.k;
            Mutex mutex3 = budsRepository$updateLiveTranslation$1.j;
            String str2 = budsRepository$updateLiveTranslation$1.i;
            ResultKt.b(obj);
            mutex = mutex3;
            i2 = i5;
            str = str2;
            BudsDAO budsDAO = this.a;
            budsRepository$updateLiveTranslation$1.i = null;
            budsRepository$updateLiveTranslation$1.j = mutex;
            budsRepository$updateLiveTranslation$1.k = i;
            budsRepository$updateLiveTranslation$1.l = i2;
            budsRepository$updateLiveTranslation$1.o = 2;
            if (budsDAO.s(str, i, budsRepository$updateLiveTranslation$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$updatePresetForMacAddress$1 budsRepository$updatePresetForMacAddress$1;
        int i;
        String str3;
        Mutex mutex;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$updatePresetForMacAddress$1) {
            budsRepository$updatePresetForMacAddress$1 = (BudsRepository$updatePresetForMacAddress$1) continuationImpl;
            int i2 = budsRepository$updatePresetForMacAddress$1.o;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$updatePresetForMacAddress$1.o = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$updatePresetForMacAddress$1 = new BudsRepository$updatePresetForMacAddress$1(this, continuationImpl);
            }
        } else {
            budsRepository$updatePresetForMacAddress$1 = new BudsRepository$updatePresetForMacAddress$1(this, continuationImpl);
        }
        Object obj = budsRepository$updatePresetForMacAddress$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$updatePresetForMacAddress$1.o;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                BudsLogger.a("BudsRepository", "macAddress=" + str + " , preset=" + str2);
                budsRepository$updatePresetForMacAddress$1.i = str;
                budsRepository$updatePresetForMacAddress$1.j = str2;
                MutexImpl mutexImpl = this.b;
                budsRepository$updatePresetForMacAddress$1.k = mutexImpl;
                i = 0;
                budsRepository$updatePresetForMacAddress$1.l = 0;
                budsRepository$updatePresetForMacAddress$1.o = 1;
                if (mutexImpl.a(budsRepository$updatePresetForMacAddress$1) != coroutineSingletons) {
                    str3 = str2;
                    mutex = mutexImpl;
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$updatePresetForMacAddress$1.k;
                try {
                    ResultKt.b(obj);
                    Unit unit = Unit.a;
                    mutex2.d(null);
                    return unit;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i4 = budsRepository$updatePresetForMacAddress$1.l;
            mutex = budsRepository$updatePresetForMacAddress$1.k;
            String str4 = budsRepository$updatePresetForMacAddress$1.j;
            String str5 = budsRepository$updatePresetForMacAddress$1.i;
            ResultKt.b(obj);
            str3 = str4;
            i = i4;
            str = str5;
            BudsDAO budsDAO = this.a;
            budsRepository$updatePresetForMacAddress$1.i = null;
            budsRepository$updatePresetForMacAddress$1.j = null;
            budsRepository$updatePresetForMacAddress$1.k = mutex;
            budsRepository$updatePresetForMacAddress$1.l = i;
            budsRepository$updatePresetForMacAddress$1.o = 2;
            if (budsDAO.t(str, str3, budsRepository$updatePresetForMacAddress$1) != coroutineSingletons) {
                mutex2 = mutex;
                Unit unit2 = Unit.a;
                mutex2.d(null);
                return unit2;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, int i, ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$updateSoundRecognition$1 budsRepository$updateSoundRecognition$1;
        Mutex mutex;
        int i2;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$updateSoundRecognition$1) {
            budsRepository$updateSoundRecognition$1 = (BudsRepository$updateSoundRecognition$1) continuationImpl;
            int i3 = budsRepository$updateSoundRecognition$1.o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                budsRepository$updateSoundRecognition$1.o = i3 - Integer.MIN_VALUE;
            } else {
                budsRepository$updateSoundRecognition$1 = new BudsRepository$updateSoundRecognition$1(this, continuationImpl);
            }
        } else {
            budsRepository$updateSoundRecognition$1 = new BudsRepository$updateSoundRecognition$1(this, continuationImpl);
        }
        Object obj = budsRepository$updateSoundRecognition$1.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = budsRepository$updateSoundRecognition$1.o;
        try {
            if (i4 == 0) {
                ResultKt.b(obj);
                budsRepository$updateSoundRecognition$1.i = str;
                mutex = this.b;
                budsRepository$updateSoundRecognition$1.j = mutex;
                budsRepository$updateSoundRecognition$1.k = i;
                i2 = 0;
                budsRepository$updateSoundRecognition$1.l = 0;
                budsRepository$updateSoundRecognition$1.o = 1;
                if (mutex.a(budsRepository$updateSoundRecognition$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$updateSoundRecognition$1.j;
                try {
                    ResultKt.b(obj);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i5 = budsRepository$updateSoundRecognition$1.l;
            i = budsRepository$updateSoundRecognition$1.k;
            Mutex mutex3 = budsRepository$updateSoundRecognition$1.j;
            String str2 = budsRepository$updateSoundRecognition$1.i;
            ResultKt.b(obj);
            mutex = mutex3;
            i2 = i5;
            str = str2;
            BudsDAO budsDAO = this.a;
            budsRepository$updateSoundRecognition$1.i = null;
            budsRepository$updateSoundRecognition$1.j = mutex;
            budsRepository$updateSoundRecognition$1.k = i;
            budsRepository$updateSoundRecognition$1.l = i2;
            budsRepository$updateSoundRecognition$1.o = 2;
            if (budsDAO.u(str, i, budsRepository$updateSoundRecognition$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(Object obj, Continuation continuation) {
        BudsRepository$upsert$1 budsRepository$upsert$1;
        Mutex mutex;
        int i;
        Mutex mutex2;
        if (continuation instanceof BudsRepository$upsert$1) {
            budsRepository$upsert$1 = (BudsRepository$upsert$1) continuation;
            int i2 = budsRepository$upsert$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$upsert$1.n = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$upsert$1 = new BudsRepository$upsert$1(this, continuation);
            }
        } else {
            budsRepository$upsert$1 = new BudsRepository$upsert$1(this, continuation);
        }
        Object obj2 = budsRepository$upsert$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$upsert$1.n;
        try {
            if (i3 == 0) {
                ResultKt.b(obj2);
                budsRepository$upsert$1.i = obj;
                mutex = this.b;
                budsRepository$upsert$1.j = mutex;
                i = 0;
                budsRepository$upsert$1.k = 0;
                budsRepository$upsert$1.n = 1;
                if (mutex.a(budsRepository$upsert$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$upsert$1.j;
                try {
                    ResultKt.b(obj2);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i4 = budsRepository$upsert$1.k;
            Mutex mutex3 = budsRepository$upsert$1.j;
            Object obj3 = budsRepository$upsert$1.i;
            ResultKt.b(obj2);
            mutex = mutex3;
            i = i4;
            obj = obj3;
            BudsDAO budsDAO = this.a;
            budsRepository$upsert$1.i = null;
            budsRepository$upsert$1.j = mutex;
            budsRepository$upsert$1.k = i;
            budsRepository$upsert$1.n = 2;
            if (budsDAO.v(obj, budsRepository$upsert$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(BudsUsageEntity budsUsageEntity, ContinuationImpl continuationImpl) throws Throwable {
        BudsRepository$upsertBudsUsage$1 budsRepository$upsertBudsUsage$1;
        Mutex mutex;
        int i;
        Mutex mutex2;
        if (continuationImpl instanceof BudsRepository$upsertBudsUsage$1) {
            budsRepository$upsertBudsUsage$1 = (BudsRepository$upsertBudsUsage$1) continuationImpl;
            int i2 = budsRepository$upsertBudsUsage$1.n;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                budsRepository$upsertBudsUsage$1.n = i2 - Integer.MIN_VALUE;
            } else {
                budsRepository$upsertBudsUsage$1 = new BudsRepository$upsertBudsUsage$1(this, continuationImpl);
            }
        } else {
            budsRepository$upsertBudsUsage$1 = new BudsRepository$upsertBudsUsage$1(this, continuationImpl);
        }
        Object obj = budsRepository$upsertBudsUsage$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i3 = budsRepository$upsertBudsUsage$1.n;
        try {
            if (i3 == 0) {
                ResultKt.b(obj);
                budsRepository$upsertBudsUsage$1.i = budsUsageEntity;
                mutex = this.b;
                budsRepository$upsertBudsUsage$1.j = mutex;
                i = 0;
                budsRepository$upsertBudsUsage$1.k = 0;
                budsRepository$upsertBudsUsage$1.n = 1;
                if (mutex.a(budsRepository$upsertBudsUsage$1) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 != 1) {
                if (i3 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = budsRepository$upsertBudsUsage$1.j;
                try {
                    ResultKt.b(obj);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th) {
                    th = th;
                    mutex2.d(null);
                    throw th;
                }
            }
            int i4 = budsRepository$upsertBudsUsage$1.k;
            Mutex mutex3 = budsRepository$upsertBudsUsage$1.j;
            BudsUsageEntity budsUsageEntity2 = budsRepository$upsertBudsUsage$1.i;
            ResultKt.b(obj);
            mutex = mutex3;
            i = i4;
            budsUsageEntity = budsUsageEntity2;
            BudsDAO budsDAO = this.a;
            budsRepository$upsertBudsUsage$1.i = null;
            budsRepository$upsertBudsUsage$1.j = mutex;
            budsRepository$upsertBudsUsage$1.k = i;
            budsRepository$upsertBudsUsage$1.n = 2;
            if (budsDAO.A(budsUsageEntity, budsRepository$upsertBudsUsage$1) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            mutex2 = mutex;
            mutex2.d(null);
            throw th;
        }
    }
}
