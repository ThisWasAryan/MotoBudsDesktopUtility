package com.tbuonomo.viewpagerdotsindicator.compose;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.Composer$Companion$Empty$1;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.ui.Modifier;
import com.tbuonomo.viewpagerdotsindicator.compose.type.BalloonIndicatorType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"viewpagerdotsindicator_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DotsIndicatorKt {
    /* JADX WARN: Code duplicated, block: B:23:0x0045  */
    /* JADX WARN: Code duplicated, block: B:25:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x004e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0057  */
    /* JADX WARN: Code duplicated, block: B:32:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x006a  */
    /* JADX WARN: Code duplicated, block: B:39:0x0070  */
    /* JADX WARN: Code duplicated, block: B:40:0x0073  */
    /* JADX WARN: Code duplicated, block: B:44:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0082  */
    /* JADX WARN: Code duplicated, block: B:47:0x0085  */
    /* JADX WARN: Code duplicated, block: B:51:0x008c  */
    /* JADX WARN: Code duplicated, block: B:53:0x0092  */
    /* JADX WARN: Code duplicated, block: B:55:0x0097  */
    /* JADX WARN: Code duplicated, block: B:57:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:67:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:68:0x00be  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00ee A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:75:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:78:0x0112 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:79:0x0114  */
    /* JADX WARN: Code duplicated, block: B:83:0x0143 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:84:0x0144  */
    public static final void a(Modifier modifier, final float f, final BalloonIndicatorType balloonIndicatorType, final int i, final Function0 function0, Function1 function1, Composer composer, final int i2, final int i3) {
        int i4;
        Modifier modifier2;
        int i5;
        Function1 function2;
        int i6;
        Modifier modifier3;
        boolean zI;
        Object objF;
        final State state;
        boolean zI2;
        Object objF2;
        final Modifier modifier4;
        final Function1 function3;
        RecomposeScopeImpl recomposeScopeImplV;
        int i7;
        int i8;
        int i9;
        int i10;
        function0.getClass();
        ComposerImpl composerImplO = composer.o(-1298032090);
        if ((i2 & 14) == 0) {
            i4 = (composerImplO.h(10) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        int i11 = i3 & 2;
        if (i11 == 0) {
            if ((i2 & 112) == 0) {
                modifier2 = modifier;
                i4 |= composerImplO.I(modifier2) ? 32 : 16;
            }
            if ((i2 & 896) == 0) {
                if (composerImplO.g(f)) {
                    i10 = 256;
                } else {
                    i10 = 128;
                }
                i4 |= i10;
            }
            if ((i2 & 7168) == 0) {
                if (composerImplO.I(balloonIndicatorType)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i4 |= i9;
            }
            if ((i2 & 57344) == 0) {
                if (composerImplO.h(i)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i2 & 458752) == 0) {
                if (composerImplO.k(function0)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i4 |= i7;
            }
            i5 = i3 & 64;
            if (i5 != 0) {
                if ((3670016 & i2) == 0) {
                    function2 = function1;
                    if (composerImplO.k(function2)) {
                        i6 = 1048576;
                    } else {
                        i6 = 524288;
                    }
                    i4 |= i6;
                }
                if ((2995931 & i4) == 599186 || !composerImplO.r()) {
                    if (i11 != 0) {
                        modifier3 = Modifier.Companion.f;
                    } else {
                        modifier3 = modifier2;
                    }
                    if (i5 != 0) {
                        function2 = null;
                    }
                    Integer numValueOf = Integer.valueOf(i);
                    Object objInvoke = function0.invoke();
                    composerImplO.e(1618982084);
                    zI = composerImplO.I(10) | composerImplO.I(numValueOf) | composerImplO.I(objInvoke);
                    objF = composerImplO.f();
                    Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                    if (zI || objF == composer$Companion$Empty$1) {
                        objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                float f2;
                                float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                                if (fFloatValue == 9.0f) {
                                    fFloatValue = 8.9999f;
                                }
                                int i12 = (int) fFloatValue;
                                if (i12 + 1 > 9.0f || i12 < 0) {
                                    f2 = 0.0f;
                                } else {
                                    f2 = (fFloatValue % 1.0f) + i12;
                                }
                                return Float.valueOf(f2);
                            }
                        });
                        composerImplO.C(objF);
                    }
                    composerImplO.T(false);
                    state = (State) objF;
                    composerImplO.e(1157296644);
                    zI2 = composerImplO.I(state);
                    objF2 = composerImplO.f();
                    if (zI2 || objF2 == composer$Companion$Empty$1) {
                        objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return Float.valueOf(((Number) state.getF()).floatValue());
                            }
                        };
                        composerImplO.C(objF2);
                    }
                    composerImplO.T(false);
                    int i12 = i4 << 6;
                    Modifier modifier5 = modifier3;
                    balloonIndicatorType.a((Function0) objF2, modifier5, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i12 & 896) | ((i4 << 3) & 7168) | (i12 & 458752));
                    modifier4 = modifier5;
                } else {
                    composerImplO.v();
                    modifier4 = modifier2;
                }
                function3 = function2;
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV == null) {
                    return;
                }
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        DotsIndicatorKt.a(modifier4, f, balloonIndicatorType, i, function0, function3, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1), i3);
                        return Unit.a;
                    }
                };
            }
            i4 |= 1572864;
            function2 = function1;
            if ((2995931 & i4) == 599186) {
                if (i11 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    function2 = null;
                }
                Integer numValueOf2 = Integer.valueOf(i);
                Object objInvoke2 = function0.invoke();
                composerImplO.e(1618982084);
                zI = composerImplO.I(10) | composerImplO.I(numValueOf2) | composerImplO.I(objInvoke2);
                objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$2 = Composer.Companion.a;
                if (zI) {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i13 = (int) fFloatValue;
                            if (i13 + 1 > 9.0f || i13 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i13;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                } else {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i13 = (int) fFloatValue;
                            if (i13 + 1 > 9.0f || i13 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i13;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                state = (State) objF;
                composerImplO.e(1157296644);
                zI2 = composerImplO.I(state);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                int i13 = i4 << 6;
                Modifier modifier6 = modifier3;
                balloonIndicatorType.a((Function0) objF2, modifier6, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i13 & 896) | ((i4 << 3) & 7168) | (i13 & 458752));
                modifier4 = modifier6;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    function2 = null;
                }
                Integer numValueOf3 = Integer.valueOf(i);
                Object objInvoke3 = function0.invoke();
                composerImplO.e(1618982084);
                zI = composerImplO.I(10) | composerImplO.I(numValueOf3) | composerImplO.I(objInvoke3);
                objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$3 = Composer.Companion.a;
                if (zI) {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i14 = (int) fFloatValue;
                            if (i14 + 1 > 9.0f || i14 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i14;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                } else {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i14 = (int) fFloatValue;
                            if (i14 + 1 > 9.0f || i14 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i14;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                state = (State) objF;
                composerImplO.e(1157296644);
                zI2 = composerImplO.I(state);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                int i14 = i4 << 6;
                Modifier modifier7 = modifier3;
                balloonIndicatorType.a((Function0) objF2, modifier7, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i14 & 896) | ((i4 << 3) & 7168) | (i14 & 458752));
                modifier4 = modifier7;
            }
            function3 = function2;
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV == null) {
                return;
            }
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DotsIndicatorKt.a(modifier4, f, balloonIndicatorType, i, function0, function3, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
        i4 |= 48;
        modifier2 = modifier;
        if ((i2 & 896) == 0) {
            if (composerImplO.g(f)) {
                i10 = 256;
            } else {
                i10 = 128;
            }
            i4 |= i10;
        }
        if ((i2 & 7168) == 0) {
            if (composerImplO.I(balloonIndicatorType)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i4 |= i9;
        }
        if ((i2 & 57344) == 0) {
            if (composerImplO.h(i)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i4 |= i8;
        }
        if ((i2 & 458752) == 0) {
            if (composerImplO.k(function0)) {
                i7 = 131072;
            } else {
                i7 = 65536;
            }
            i4 |= i7;
        }
        i5 = i3 & 64;
        if (i5 != 0) {
            if ((3670016 & i2) == 0) {
                function2 = function1;
                if (composerImplO.k(function2)) {
                    i6 = 1048576;
                } else {
                    i6 = 524288;
                }
                i4 |= i6;
            }
            if ((2995931 & i4) == 599186) {
                if (i11 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    function2 = null;
                }
                Integer numValueOf4 = Integer.valueOf(i);
                Object objInvoke4 = function0.invoke();
                composerImplO.e(1618982084);
                zI = composerImplO.I(10) | composerImplO.I(numValueOf4) | composerImplO.I(objInvoke4);
                objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$4 = Composer.Companion.a;
                if (zI) {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i15 = (int) fFloatValue;
                            if (i15 + 1 > 9.0f || i15 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i15;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                } else {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i15 = (int) fFloatValue;
                            if (i15 + 1 > 9.0f || i15 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i15;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                state = (State) objF;
                composerImplO.e(1157296644);
                zI2 = composerImplO.I(state);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                int i15 = i4 << 6;
                Modifier modifier8 = modifier3;
                balloonIndicatorType.a((Function0) objF2, modifier8, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i15 & 896) | ((i4 << 3) & 7168) | (i15 & 458752));
                modifier4 = modifier8;
            } else {
                if (i11 != 0) {
                    modifier3 = Modifier.Companion.f;
                } else {
                    modifier3 = modifier2;
                }
                if (i5 != 0) {
                    function2 = null;
                }
                Integer numValueOf5 = Integer.valueOf(i);
                Object objInvoke5 = function0.invoke();
                composerImplO.e(1618982084);
                zI = composerImplO.I(10) | composerImplO.I(numValueOf5) | composerImplO.I(objInvoke5);
                objF = composerImplO.f();
                Composer$Companion$Empty$1 composer$Companion$Empty$5 = Composer.Companion.a;
                if (zI) {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i16 = (int) fFloatValue;
                            if (i16 + 1 > 9.0f || i16 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i16;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                } else {
                    objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            float f2;
                            float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                            if (fFloatValue == 9.0f) {
                                fFloatValue = 8.9999f;
                            }
                            int i16 = (int) fFloatValue;
                            if (i16 + 1 > 9.0f || i16 < 0) {
                                f2 = 0.0f;
                            } else {
                                f2 = (fFloatValue % 1.0f) + i16;
                            }
                            return Float.valueOf(f2);
                        }
                    });
                    composerImplO.C(objF);
                }
                composerImplO.T(false);
                state = (State) objF;
                composerImplO.e(1157296644);
                zI2 = composerImplO.I(state);
                objF2 = composerImplO.f();
                if (zI2) {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                } else {
                    objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return Float.valueOf(((Number) state.getF()).floatValue());
                        }
                    };
                    composerImplO.C(objF2);
                }
                composerImplO.T(false);
                int i16 = i4 << 6;
                Modifier modifier9 = modifier3;
                balloonIndicatorType.a((Function0) objF2, modifier9, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i16 & 896) | ((i4 << 3) & 7168) | (i16 & 458752));
                modifier4 = modifier9;
            }
            function3 = function2;
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV == null) {
                return;
            }
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    DotsIndicatorKt.a(modifier4, f, balloonIndicatorType, i, function0, function3, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1), i3);
                    return Unit.a;
                }
            };
        }
        i4 |= 1572864;
        function2 = function1;
        if ((2995931 & i4) == 599186) {
            if (i11 != 0) {
                modifier3 = Modifier.Companion.f;
            } else {
                modifier3 = modifier2;
            }
            if (i5 != 0) {
                function2 = null;
            }
            Integer numValueOf6 = Integer.valueOf(i);
            Object objInvoke6 = function0.invoke();
            composerImplO.e(1618982084);
            zI = composerImplO.I(10) | composerImplO.I(numValueOf6) | composerImplO.I(objInvoke6);
            objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$6 = Composer.Companion.a;
            if (zI) {
                objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f2;
                        float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                        if (fFloatValue == 9.0f) {
                            fFloatValue = 8.9999f;
                        }
                        int i17 = (int) fFloatValue;
                        if (i17 + 1 > 9.0f || i17 < 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = (fFloatValue % 1.0f) + i17;
                        }
                        return Float.valueOf(f2);
                    }
                });
                composerImplO.C(objF);
            } else {
                objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f2;
                        float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                        if (fFloatValue == 9.0f) {
                            fFloatValue = 8.9999f;
                        }
                        int i17 = (int) fFloatValue;
                        if (i17 + 1 > 9.0f || i17 < 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = (fFloatValue % 1.0f) + i17;
                        }
                        return Float.valueOf(f2);
                    }
                });
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            state = (State) objF;
            composerImplO.e(1157296644);
            zI2 = composerImplO.I(state);
            objF2 = composerImplO.f();
            if (zI2) {
                objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) state.getF()).floatValue());
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) state.getF()).floatValue());
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            int i17 = i4 << 6;
            Modifier modifier10 = modifier3;
            balloonIndicatorType.a((Function0) objF2, modifier10, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i17 & 896) | ((i4 << 3) & 7168) | (i17 & 458752));
            modifier4 = modifier10;
        } else {
            if (i11 != 0) {
                modifier3 = Modifier.Companion.f;
            } else {
                modifier3 = modifier2;
            }
            if (i5 != 0) {
                function2 = null;
            }
            Integer numValueOf7 = Integer.valueOf(i);
            Object objInvoke7 = function0.invoke();
            composerImplO.e(1618982084);
            zI = composerImplO.I(10) | composerImplO.I(numValueOf7) | composerImplO.I(objInvoke7);
            objF = composerImplO.f();
            Composer$Companion$Empty$1 composer$Companion$Empty$7 = Composer.Companion.a;
            if (zI) {
                objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f2;
                        float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                        if (fFloatValue == 9.0f) {
                            fFloatValue = 8.9999f;
                        }
                        int i18 = (int) fFloatValue;
                        if (i18 + 1 > 9.0f || i18 < 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = (fFloatValue % 1.0f) + i18;
                        }
                        return Float.valueOf(f2);
                    }
                });
                composerImplO.C(objF);
            } else {
                objF = SnapshotStateKt.d(new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$globalOffset$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        float f2;
                        float fFloatValue = i + ((Number) function0.invoke()).floatValue();
                        if (fFloatValue == 9.0f) {
                            fFloatValue = 8.9999f;
                        }
                        int i18 = (int) fFloatValue;
                        if (i18 + 1 > 9.0f || i18 < 0) {
                            f2 = 0.0f;
                        } else {
                            f2 = (fFloatValue % 1.0f) + i18;
                        }
                        return Float.valueOf(f2);
                    }
                });
                composerImplO.C(objF);
            }
            composerImplO.T(false);
            state = (State) objF;
            composerImplO.e(1157296644);
            zI2 = composerImplO.I(state);
            objF2 = composerImplO.f();
            if (zI2) {
                objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) state.getF()).floatValue());
                    }
                };
                composerImplO.C(objF2);
            } else {
                objF2 = new Function0<Float>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$4$1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Float.valueOf(((Number) state.getF()).floatValue());
                    }
                };
                composerImplO.C(objF2);
            }
            composerImplO.T(false);
            int i18 = i4 << 6;
            Modifier modifier11 = modifier3;
            balloonIndicatorType.a((Function0) objF2, modifier11, f, function2, composerImplO, ((i4 >> 6) & 57344) | (i4 & 112) | (i18 & 896) | ((i4 << 3) & 7168) | (i18 & 458752));
            modifier4 = modifier11;
        }
        function3 = function2;
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV == null) {
            return;
        }
        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: com.tbuonomo.viewpagerdotsindicator.compose.DotsIndicatorKt$DotsIndicator$5
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                ((Number) obj2).intValue();
                DotsIndicatorKt.a(modifier4, f, balloonIndicatorType, i, function0, function3, (Composer) obj, RecomposeScopeImplKt.a(i2 | 1), i3);
                return Unit.a;
            }
        };
    }
}
