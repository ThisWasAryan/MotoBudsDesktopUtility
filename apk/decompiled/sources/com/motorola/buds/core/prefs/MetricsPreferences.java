package com.motorola.buds.core.prefs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.PreferenceDataStore;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/buds/core/prefs/MetricsPreferences;", "", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class MetricsPreferences {
    public static final Preferences.Key i = new Preferences.Key("metrics_user_consent");
    public static final Preferences.Key j = new Preferences.Key("metrics_activation_registry");
    public static final Preferences.Key k = new Preferences.Key("metrics_optin_registry");
    public static final Preferences.Key l = new Preferences.Key("metrics_last_upload_ts");
    public static final Preferences.Key m = new Preferences.Key("metrics_user_feedback_selection");
    public static final Preferences.Key n = new Preferences.Key("metrics_siri_stats");
    public static final Preferences.Key o = new Preferences.Key("metrics_siri_onboarding_step");
    public final PreferenceDataStore a;
    public final MetricsPreferences$special$$inlined$map$1 b;
    public final MetricsPreferences$special$$inlined$map$2 c;
    public final MetricsPreferences$special$$inlined$map$3 d;
    public final MetricsPreferences$special$$inlined$map$4 e;
    public final MetricsPreferences$special$$inlined$map$5 f;
    public final MetricsPreferences$special$$inlined$map$6 g;
    public final MetricsPreferences$special$$inlined$map$7 h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005R\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0005R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u0005R\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0005R\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0005R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, d2 = {"Lcom/motorola/buds/core/prefs/MetricsPreferences$Companion;", "", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "KEY_USER_CONSENT", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "KEY_ACTIVATION_REGISTRY", "KEY_OPTIN_REGISTRY", "", "KEY_LAST_UPLOAD_TS", "", "KEY_USER_FEEDBACK", "KEY_SIRI_STATS", "KEY_SIRI_ONBOARDING_STEP", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$7] */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1] */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$2] */
    /* JADX WARN: Type inference failed for: r1v2, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$3] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$4] */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$5] */
    /* JADX WARN: Type inference failed for: r1v5, types: [com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$6] */
    public MetricsPreferences(PreferenceDataStore preferenceDataStore) {
        this.a = preferenceDataStore;
        DataStore dataStore = preferenceDataStore.a;
        final Flow data = dataStore.getD();
        this.b = new Flow<Boolean>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$1$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        Boolean bool = (Boolean) ((Preferences) obj).b(MetricsPreferences.i);
                        Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
                        anonymousClass1.j = 1;
                        if (this.f.emit(boolValueOf, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data2 = dataStore.getD();
        this.c = new Flow<Integer>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$2

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$2$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$2$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$2$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        Integer num = (Integer) ((Preferences) obj).b(MetricsPreferences.m);
                        Integer num2 = new Integer(num != null ? num.intValue() : -1);
                        anonymousClass1.j = 1;
                        if (this.f.emit(num2, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data2.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data3 = dataStore.getD();
        this.d = new Flow<String>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$3

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$3$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$3$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$3$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        String str = (String) ((Preferences) obj).b(MetricsPreferences.j);
                        if (str == null) {
                            str = "{}";
                        }
                        anonymousClass1.j = 1;
                        if (this.f.emit(str, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data3.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data4 = dataStore.getD();
        this.e = new Flow<String>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$4

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$4$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$4$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$4$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        String str = (String) ((Preferences) obj).b(MetricsPreferences.k);
                        if (str == null) {
                            str = "{}";
                        }
                        anonymousClass1.j = 1;
                        if (this.f.emit(str, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data4.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data5 = dataStore.getD();
        this.f = new Flow<Long>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$5

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$5$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$5$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$5$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        Long l = (Long) ((Preferences) obj).b(MetricsPreferences.l);
                        Long l2 = new Long(l != null ? l.longValue() : 0L);
                        anonymousClass1.j = 1;
                        if (this.f.emit(l2, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data5.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data6 = dataStore.getD();
        this.g = new Flow<String>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$6

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$6$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$6$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$6$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        String str = (String) ((Preferences) obj).b(MetricsPreferences.n);
                        if (str == null) {
                            str = "{}";
                        }
                        anonymousClass1.j = 1;
                        if (this.f.emit(str, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data6.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
        final Flow data7 = dataStore.getD();
        this.h = new Flow<Integer>() { // from class: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$7

            /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$7$2, reason: invalid class name */
            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
            @SourceDebugExtension
            public final class AnonymousClass2<T> implements FlowCollector {
                public final /* synthetic */ FlowCollector f;

                /* JADX INFO: renamed from: com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$7$2$1, reason: invalid class name */
                @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
                @DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$special$$inlined$map$7$2", f = "MetricsPreferences.kt", l = {50}, m = "emit", v = 2)
                public final class AnonymousClass1 extends ContinuationImpl {
                    public /* synthetic */ Object i;
                    public int j;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.i = obj;
                        this.j |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.f = flowCollector;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        int i = anonymousClass1.j;
                        if ((i & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.j = i - Integer.MIN_VALUE;
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                    } else {
                        anonymousClass1 = new AnonymousClass1(continuation);
                    }
                    Object obj2 = anonymousClass1.i;
                    CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
                    int i2 = anonymousClass1.j;
                    if (i2 == 0) {
                        ResultKt.b(obj2);
                        Integer num = (Integer) ((Preferences) obj).b(MetricsPreferences.o);
                        Integer num2 = new Integer(num != null ? num.intValue() : 0);
                        anonymousClass1.j = 1;
                        if (this.f.emit(num2, anonymousClass1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                    } else {
                        if (i2 != 1) {
                            j.m("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        ResultKt.b(obj2);
                    }
                    return Unit.a;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public final Object b(FlowCollector flowCollector, Continuation continuation) {
                Object objB = data7.b(new AnonymousClass2(flowCollector), continuation);
                return objB == CoroutineSingletons.f ? objB : Unit.a;
            }
        };
    }

    public final Object a(String str, Continuation continuation) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setActivationRegistry$2(str, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object b(long j2, SuspendLambda suspendLambda) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setLastUploadTimestamp$2(j2, null), suspendLambda);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object c(String str, Continuation continuation) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setOptinRegistry$2(str, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object d(String str, ContinuationImpl continuationImpl) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setSiriStats$2(str, null), continuationImpl);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object e(boolean z, Continuation continuation) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setUserConsent$2(z, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }

    public final Object f(int i2, Continuation continuation) {
        Object objA = PreferencesKt.a(this.a, new MetricsPreferences$setUserFeedbackSelection$2(i2, null), continuation);
        return objA == CoroutineSingletons.f ? objA : Unit.a;
    }
}
