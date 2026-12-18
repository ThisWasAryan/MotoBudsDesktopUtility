package androidx.compose.foundation.lazy;

import androidx.compose.foundation.gestures.FlingBehavior;
import androidx.compose.foundation.gestures.ScrollableDefaults;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.layout.PaddingValuesImpl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.Modifier;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LazyDslKt {
    /* JADX WARN: Code duplicated, block: B:110:0x0151 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:111:0x0153  */
    /* JADX WARN: Code duplicated, block: B:112:0x015a  */
    /* JADX WARN: Code duplicated, block: B:114:0x015d  */
    /* JADX WARN: Code duplicated, block: B:117:0x0163 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x0165  */
    /* JADX WARN: Code duplicated, block: B:119:0x0168  */
    /* JADX WARN: Code duplicated, block: B:122:0x016f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0176  */
    /* JADX WARN: Code duplicated, block: B:127:0x0181  */
    /* JADX WARN: Code duplicated, block: B:129:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:135:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:0x0050  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x0061  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0071  */
    /* JADX WARN: Code duplicated, block: B:45:0x0079  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:52:0x008a  */
    /* JADX WARN: Code duplicated, block: B:54:0x0090  */
    /* JADX WARN: Code duplicated, block: B:56:0x0094  */
    /* JADX WARN: Code duplicated, block: B:58:0x009c  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:71:0x00be  */
    /* JADX WARN: Code duplicated, block: B:74:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:80:0x00df  */
    /* JADX WARN: Code duplicated, block: B:81:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:85:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:87:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:88:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:90:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:93:0x010e  */
    /* JADX WARN: Code duplicated, block: B:97:0x011f  */
    /* JADX WARN: Code duplicated, block: B:99:0x012c  */
    public static final void a(final Modifier modifier, final LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Vertical vertical, Alignment.Horizontal horizontal, FlingBehavior flingBehavior, boolean z2, final Function1 function1, Composer composer, final int i, final int i2) {
        int i3;
        final PaddingValues paddingValues2;
        int i4;
        boolean z3;
        int i5;
        Arrangement.Vertical vertical2;
        int i6;
        Alignment.Horizontal horizontal2;
        int i7;
        FlingBehavior flingBehaviorA;
        int i8;
        boolean z4;
        int i9;
        int i10;
        PaddingValues paddingValuesImpl;
        boolean z5;
        FlingBehavior flingBehavior2;
        Arrangement.Vertical vertical3;
        final boolean z6;
        final FlingBehavior flingBehavior3;
        final boolean z7;
        final Alignment.Horizontal horizontal3;
        final Arrangement.Vertical vertical4;
        RecomposeScopeImpl recomposeScopeImplV;
        int i11;
        ComposerImpl composerImplO = composer.o(-740714857);
        if ((i & 14) == 0) {
            i3 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= composerImplO.I(lazyListState) ? 32 : 16;
        }
        int i12 = i2 & 4;
        if (i12 == 0) {
            if ((i & 896) == 0) {
                paddingValues2 = paddingValues;
                i3 |= composerImplO.I(paddingValues2) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    z3 = z;
                    if (composerImplO.c(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((57344 & i) == 0) {
                    if ((i2 & 16) == 0) {
                        vertical2 = vertical;
                        int i13 = composerImplO.I(vertical2) ? 16384 : 8192;
                        i3 |= i13;
                    } else {
                        vertical2 = vertical;
                    }
                    i3 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((i & 458752) == 0) {
                        horizontal2 = horizontal;
                        if (composerImplO.I(horizontal2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((i & 3670016) == 0) {
                        if ((i2 & 64) == 0) {
                            flingBehaviorA = flingBehavior;
                            int i14 = composerImplO.I(flingBehaviorA) ? 1048576 : 524288;
                            i3 |= i14;
                        } else {
                            flingBehaviorA = flingBehavior;
                        }
                        i3 |= i14;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                        if ((i & 29360128) == 0) {
                            z4 = z2;
                            if (composerImplO.c(z4)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                            i3 |= i9;
                        }
                        if ((i & 234881024) == 0) {
                            int i15 = i3;
                            if (composerImplO.k(function1)) {
                                i11 = 67108864;
                            } else {
                                i11 = 33554432;
                            }
                            i10 = i15 | i11;
                        } else {
                            i10 = i3;
                        }
                        if ((i10 & 191739611) == 38347922 || !composerImplO.r()) {
                            composerImplO.n0();
                            if ((i & 1) != 0 || composerImplO.Z()) {
                                if (i12 != 0) {
                                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                                } else {
                                    paddingValuesImpl = paddingValues2;
                                }
                                if (i4 != 0) {
                                    z3 = false;
                                }
                                if ((i2 & 16) != 0) {
                                    if (z3) {
                                        vertical3 = Arrangement.d;
                                    } else {
                                        vertical3 = Arrangement.c;
                                    }
                                    i10 &= -57345;
                                    vertical2 = vertical3;
                                }
                                if (i6 != 0) {
                                    horizontal2 = Alignment.Companion.k;
                                }
                                if ((i2 & 64) != 0) {
                                    i10 &= -3670017;
                                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z4;
                                }
                                flingBehavior2 = flingBehaviorA;
                            } else {
                                composerImplO.v();
                                if ((i2 & 16) != 0) {
                                    i10 &= -57345;
                                }
                                if ((i2 & 64) != 0) {
                                    i10 &= -3670017;
                                }
                                vertical2 = vertical2;
                                horizontal2 = horizontal2;
                                i10 = i10;
                                z5 = z4;
                                flingBehavior2 = flingBehaviorA;
                                paddingValuesImpl = paddingValues2;
                            }
                            boolean z8 = z3;
                            composerImplO.U();
                            int i16 = i10 >> 3;
                            LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z8, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i16 & 458752) | (i16 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                            paddingValues2 = paddingValuesImpl;
                            z6 = z8;
                            flingBehavior3 = flingBehavior2;
                            z7 = z5;
                            horizontal3 = horizontal2;
                            vertical4 = vertical2;
                        } else {
                            composerImplO.v();
                            z6 = z3;
                            vertical4 = vertical2;
                            horizontal3 = horizontal2;
                            z7 = z4;
                            flingBehavior3 = flingBehaviorA;
                        }
                        recomposeScopeImplV = composerImplO.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 12582912;
                    z4 = z2;
                    if ((i & 234881024) == 0) {
                        int i17 = i3;
                        if (composerImplO.k(function1)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i10 = i17 | i11;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z9 = z3;
                        composerImplO.U();
                        int i18 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z9, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i18 & 458752) | (i18 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z9;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z10 = z3;
                        composerImplO.U();
                        int i19 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z10, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i19 & 458752) | (i19 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z10;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    }
                    recomposeScopeImplV = composerImplO.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                horizontal2 = horizontal;
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i14;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i110 = i3;
                        if (composerImplO.k(function1)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i10 = i110 | i11;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z11 = z3;
                        composerImplO.U();
                        int i111 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z11, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111 & 458752) | (i111 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z11;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z12 = z3;
                        composerImplO.U();
                        int i112 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z12, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i112 & 458752) | (i112 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z12;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    }
                    recomposeScopeImplV = composerImplO.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i113 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i113 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z13 = z3;
                    composerImplO.U();
                    int i114 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z13, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i114 & 458752) | (i114 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z13;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z14 = z3;
                    composerImplO.U();
                    int i115 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z14, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i115 & 458752) | (i115 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z14;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z3 = z;
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerImplO.I(vertical2)) {
                    }
                    i3 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i3 |= i13;
            } else {
                vertical2 = vertical;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & 458752) == 0) {
                    horizontal2 = horizontal;
                    if (composerImplO.I(horizontal2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i14;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i116 = i3;
                        if (composerImplO.k(function1)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i10 = i116 | i11;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z15 = z3;
                        composerImplO.U();
                        int i117 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z15, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i117 & 458752) | (i117 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z15;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z16 = z3;
                        composerImplO.U();
                        int i118 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z16, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i118 & 458752) | (i118 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z16;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    }
                    recomposeScopeImplV = composerImplO.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i119 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i119 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z17 = z3;
                    composerImplO.U();
                    int i1110 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z17, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1110 & 458752) | (i1110 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z17;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z18 = z3;
                    composerImplO.U();
                    int i1111 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z18, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1111 & 458752) | (i1111 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z18;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            horizontal2 = horizontal;
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i14;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i1112 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i1112 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z19 = z3;
                    composerImplO.U();
                    int i1113 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z19, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1113 & 458752) | (i1113 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z19;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z110 = z3;
                    composerImplO.U();
                    int i1114 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z110, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1114 & 458752) | (i1114 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z110;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i1115 = i3;
                if (composerImplO.k(function1)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i10 = i1115 | i11;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z111 = z3;
                composerImplO.U();
                int i1116 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z111, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1116 & 458752) | (i1116 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z111;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z112 = z3;
                composerImplO.U();
                int i1117 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z112, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1117 & 458752) | (i1117 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z112;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        paddingValues2 = paddingValues;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                z3 = z;
                if (composerImplO.c(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    vertical2 = vertical;
                    if (composerImplO.I(vertical2)) {
                    }
                    i3 |= i13;
                } else {
                    vertical2 = vertical;
                }
                i3 |= i13;
            } else {
                vertical2 = vertical;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & 458752) == 0) {
                    horizontal2 = horizontal;
                    if (composerImplO.I(horizontal2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i14;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i1118 = i3;
                        if (composerImplO.k(function1)) {
                            i11 = 67108864;
                        } else {
                            i11 = 33554432;
                        }
                        i10 = i1118 | i11;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z113 = z3;
                        composerImplO.U();
                        int i1119 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z113, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1119 & 458752) | (i1119 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z113;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        } else {
                            if (i12 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            } else {
                                paddingValuesImpl = paddingValues2;
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    vertical3 = Arrangement.c;
                                } else {
                                    vertical3 = Arrangement.d;
                                }
                                i10 &= -57345;
                                vertical2 = vertical3;
                            }
                            if (i6 != 0) {
                                horizontal2 = Alignment.Companion.k;
                            }
                            if ((i2 & 64) != 0) {
                                i10 &= -3670017;
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            flingBehavior2 = flingBehaviorA;
                        }
                        boolean z114 = z3;
                        composerImplO.U();
                        int i11110 = i10 >> 3;
                        LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z114, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11110 & 458752) | (i11110 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                        paddingValues2 = paddingValuesImpl;
                        z6 = z114;
                        flingBehavior3 = flingBehavior2;
                        z7 = z5;
                        horizontal3 = horizontal2;
                        vertical4 = vertical2;
                    }
                    recomposeScopeImplV = composerImplO.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i11111 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i11111 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z115 = z3;
                    composerImplO.U();
                    int i11112 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z115, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11112 & 458752) | (i11112 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z115;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z116 = z3;
                    composerImplO.U();
                    int i11113 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z116, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11113 & 458752) | (i11113 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z116;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            horizontal2 = horizontal;
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i14;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i11114 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i11114 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z117 = z3;
                    composerImplO.U();
                    int i11115 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z117, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11115 & 458752) | (i11115 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z117;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z118 = z3;
                    composerImplO.U();
                    int i11116 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z118, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11116 & 458752) | (i11116 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z118;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i11117 = i3;
                if (composerImplO.k(function1)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i10 = i11117 | i11;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z119 = z3;
                composerImplO.U();
                int i11118 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z119, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11118 & 458752) | (i11118 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z119;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z1110 = z3;
                composerImplO.U();
                int i11119 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1110, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i11119 & 458752) | (i11119 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z1110;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z;
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                vertical2 = vertical;
                if (composerImplO.I(vertical2)) {
                }
                i3 |= i13;
            } else {
                vertical2 = vertical;
            }
            i3 |= i13;
        } else {
            vertical2 = vertical;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((i & 458752) == 0) {
                horizontal2 = horizontal;
                if (composerImplO.I(horizontal2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i14;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i14;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i111110 = i3;
                    if (composerImplO.k(function1)) {
                        i11 = 67108864;
                    } else {
                        i11 = 33554432;
                    }
                    i10 = i111110 | i11;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z1111 = z3;
                    composerImplO.U();
                    int i111111 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1111, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111111 & 458752) | (i111111 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z1111;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    } else {
                        if (i12 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        } else {
                            paddingValuesImpl = paddingValues2;
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                vertical3 = Arrangement.c;
                            } else {
                                vertical3 = Arrangement.d;
                            }
                            i10 &= -57345;
                            vertical2 = vertical3;
                        }
                        if (i6 != 0) {
                            horizontal2 = Alignment.Companion.k;
                        }
                        if ((i2 & 64) != 0) {
                            i10 &= -3670017;
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        flingBehavior2 = flingBehaviorA;
                    }
                    boolean z1112 = z3;
                    composerImplO.U();
                    int i111112 = i10 >> 3;
                    LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1112, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111112 & 458752) | (i111112 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                    paddingValues2 = paddingValuesImpl;
                    z6 = z1112;
                    flingBehavior3 = flingBehavior2;
                    z7 = z5;
                    horizontal3 = horizontal2;
                    vertical4 = vertical2;
                }
                recomposeScopeImplV = composerImplO.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i111113 = i3;
                if (composerImplO.k(function1)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i10 = i111113 | i11;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z1113 = z3;
                composerImplO.U();
                int i111114 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1113, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111114 & 458752) | (i111114 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z1113;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z1114 = z3;
                composerImplO.U();
                int i111115 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1114, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111115 & 458752) | (i111115 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z1114;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        horizontal2 = horizontal;
        if ((i & 3670016) == 0) {
            if ((i2 & 64) == 0) {
                flingBehaviorA = flingBehavior;
                if (composerImplO.I(flingBehaviorA)) {
                }
                i3 |= i14;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i3 |= i14;
        } else {
            flingBehaviorA = flingBehavior;
        }
        i8 = i2 & 128;
        if (i8 != 0) {
            if ((i & 29360128) == 0) {
                z4 = z2;
                if (composerImplO.c(z4)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i & 234881024) == 0) {
                int i111116 = i3;
                if (composerImplO.k(function1)) {
                    i11 = 67108864;
                } else {
                    i11 = 33554432;
                }
                i10 = i111116 | i11;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z1115 = z3;
                composerImplO.U();
                int i111117 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1115, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111117 & 458752) | (i111117 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z1115;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                } else {
                    if (i12 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    } else {
                        paddingValuesImpl = paddingValues2;
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            vertical3 = Arrangement.c;
                        } else {
                            vertical3 = Arrangement.d;
                        }
                        i10 &= -57345;
                        vertical2 = vertical3;
                    }
                    if (i6 != 0) {
                        horizontal2 = Alignment.Companion.k;
                    }
                    if ((i2 & 64) != 0) {
                        i10 &= -3670017;
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    flingBehavior2 = flingBehaviorA;
                }
                boolean z1116 = z3;
                composerImplO.U();
                int i111118 = i10 >> 3;
                LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1116, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i111118 & 458752) | (i111118 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
                paddingValues2 = paddingValuesImpl;
                z6 = z1116;
                flingBehavior3 = flingBehavior2;
                z7 = z5;
                horizontal3 = horizontal2;
                vertical4 = vertical2;
            }
            recomposeScopeImplV = composerImplO.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 12582912;
        z4 = z2;
        if ((i & 234881024) == 0) {
            int i111119 = i3;
            if (composerImplO.k(function1)) {
                i11 = 67108864;
            } else {
                i11 = 33554432;
            }
            i10 = i111119 | i11;
        } else {
            i10 = i3;
        }
        if ((i10 & 191739611) == 38347922) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    paddingValuesImpl = paddingValues2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        vertical3 = Arrangement.c;
                    } else {
                        vertical3 = Arrangement.d;
                    }
                    i10 &= -57345;
                    vertical2 = vertical3;
                }
                if (i6 != 0) {
                    horizontal2 = Alignment.Companion.k;
                }
                if ((i2 & 64) != 0) {
                    i10 &= -3670017;
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                flingBehavior2 = flingBehaviorA;
            } else {
                if (i12 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    paddingValuesImpl = paddingValues2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        vertical3 = Arrangement.c;
                    } else {
                        vertical3 = Arrangement.d;
                    }
                    i10 &= -57345;
                    vertical2 = vertical3;
                }
                if (i6 != 0) {
                    horizontal2 = Alignment.Companion.k;
                }
                if ((i2 & 64) != 0) {
                    i10 &= -3670017;
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                flingBehavior2 = flingBehaviorA;
            }
            boolean z1117 = z3;
            composerImplO.U();
            int i1111110 = i10 >> 3;
            LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1117, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1111110 & 458752) | (i1111110 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
            paddingValues2 = paddingValuesImpl;
            z6 = z1117;
            flingBehavior3 = flingBehavior2;
            z7 = z5;
            horizontal3 = horizontal2;
            vertical4 = vertical2;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if (i12 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    paddingValuesImpl = paddingValues2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        vertical3 = Arrangement.c;
                    } else {
                        vertical3 = Arrangement.d;
                    }
                    i10 &= -57345;
                    vertical2 = vertical3;
                }
                if (i6 != 0) {
                    horizontal2 = Alignment.Companion.k;
                }
                if ((i2 & 64) != 0) {
                    i10 &= -3670017;
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                flingBehavior2 = flingBehaviorA;
            } else {
                if (i12 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                } else {
                    paddingValuesImpl = paddingValues2;
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        vertical3 = Arrangement.c;
                    } else {
                        vertical3 = Arrangement.d;
                    }
                    i10 &= -57345;
                    vertical2 = vertical3;
                }
                if (i6 != 0) {
                    horizontal2 = Alignment.Companion.k;
                }
                if ((i2 & 64) != 0) {
                    i10 &= -3670017;
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                flingBehavior2 = flingBehaviorA;
            }
            boolean z1118 = z3;
            composerImplO.U();
            int i1111111 = i10 >> 3;
            LazyListKt.a(modifier, lazyListState, paddingValuesImpl, z1118, true, flingBehavior2, z5, horizontal2, vertical2, null, null, function1, composerImplO, (234881024 & (i10 << 9)) | (i10 & 14) | 24576 | (i10 & 112) | (i10 & 896) | (i10 & 7168) | (i1111111 & 458752) | (i1111111 & 3670016) | ((i10 << 15) & 1879048192), (i10 >> 18) & 896, 3200);
            paddingValues2 = paddingValuesImpl;
            z6 = z1118;
            flingBehavior3 = flingBehavior2;
            z7 = z5;
            horizontal3 = horizontal2;
            vertical4 = vertical2;
        }
        recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyColumn$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    LazyDslKt.a(modifier, lazyListState, paddingValues2, z6, vertical4, horizontal3, flingBehavior3, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012b  */
    /* JADX WARN: Code duplicated, block: B:103:0x0138  */
    /* JADX WARN: Code duplicated, block: B:117:0x0164  */
    /* JADX WARN: Code duplicated, block: B:119:0x016b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0173  */
    /* JADX WARN: Code duplicated, block: B:122:0x0177  */
    /* JADX WARN: Code duplicated, block: B:124:0x0180  */
    /* JADX WARN: Code duplicated, block: B:127:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:128:0x0187  */
    /* JADX WARN: Code duplicated, block: B:129:0x018a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0191  */
    /* JADX WARN: Code duplicated, block: B:135:0x0198  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:139:0x01af  */
    /* JADX WARN: Code duplicated, block: B:143:0x0200  */
    /* JADX WARN: Code duplicated, block: B:145:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0059  */
    /* JADX WARN: Code duplicated, block: B:36:0x005e  */
    /* JADX WARN: Code duplicated, block: B:38:0x0062  */
    /* JADX WARN: Code duplicated, block: B:40:0x006a  */
    /* JADX WARN: Code duplicated, block: B:41:0x006d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0076  */
    /* JADX WARN: Code duplicated, block: B:47:0x007a  */
    /* JADX WARN: Code duplicated, block: B:49:0x0082  */
    /* JADX WARN: Code duplicated, block: B:50:0x0085  */
    /* JADX WARN: Code duplicated, block: B:53:0x008b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0093  */
    /* JADX WARN: Code duplicated, block: B:58:0x0099  */
    /* JADX WARN: Code duplicated, block: B:60:0x009d  */
    /* JADX WARN: Code duplicated, block: B:62:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:63:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:71:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:78:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:80:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:82:0x00de  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:89:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:91:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:92:0x0102  */
    /* JADX WARN: Code duplicated, block: B:94:0x0107  */
    /* JADX WARN: Code duplicated, block: B:97:0x0115  */
    public static final void b(final Modifier modifier, LazyListState lazyListState, PaddingValues paddingValues, boolean z, Arrangement.Horizontal horizontal, Alignment.Vertical vertical, FlingBehavior flingBehavior, boolean z2, final Function1 function1, Composer composer, final int i, final int i2) {
        int i3;
        PaddingValues paddingValuesImpl;
        int i4;
        boolean z3;
        int i5;
        Arrangement.Horizontal horizontal2;
        int i6;
        Alignment.Vertical vertical2;
        int i7;
        FlingBehavior flingBehaviorA;
        int i8;
        boolean z4;
        int i9;
        int i10;
        LazyListState lazyListStateA;
        boolean z5;
        int i11;
        Arrangement.Horizontal horizontal3;
        ComposerImpl composerImpl;
        final LazyListState lazyListState2;
        final PaddingValues paddingValues2;
        final boolean z6;
        final FlingBehavior flingBehavior2;
        final boolean z7;
        final Alignment.Vertical vertical3;
        final Arrangement.Horizontal horizontal4;
        RecomposeScopeImpl recomposeScopeImplV;
        int i12;
        ComposerImpl composerImplO = composer.o(-1724297413);
        if ((i & 14) == 0) {
            i3 = (composerImplO.I(modifier) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 112) == 0) {
            i3 |= ((i2 & 2) == 0 && composerImplO.I(lazyListState)) ? 32 : 16;
        }
        int i13 = i2 & 4;
        if (i13 == 0) {
            if ((i & 896) == 0) {
                paddingValuesImpl = paddingValues;
                i3 |= composerImplO.I(paddingValuesImpl) ? 256 : 128;
            }
            i4 = i2 & 8;
            if (i4 != 0) {
                if ((i & 7168) == 0) {
                    z3 = z;
                    if (composerImplO.c(z3)) {
                        i5 = 2048;
                    } else {
                        i5 = 1024;
                    }
                    i3 |= i5;
                }
                if ((57344 & i) == 0) {
                    if ((i2 & 16) == 0) {
                        horizontal2 = horizontal;
                        int i14 = composerImplO.I(horizontal2) ? 16384 : 8192;
                        i3 |= i14;
                    } else {
                        horizontal2 = horizontal;
                    }
                    i3 |= i14;
                } else {
                    horizontal2 = horizontal;
                }
                i6 = i2 & 32;
                if (i6 != 0) {
                    if ((i & 458752) == 0) {
                        vertical2 = vertical;
                        if (composerImplO.I(vertical2)) {
                            i7 = 131072;
                        } else {
                            i7 = 65536;
                        }
                        i3 |= i7;
                    }
                    if ((i & 3670016) == 0) {
                        if ((i2 & 64) == 0) {
                            flingBehaviorA = flingBehavior;
                            int i15 = composerImplO.I(flingBehaviorA) ? 1048576 : 524288;
                            i3 |= i15;
                        } else {
                            flingBehaviorA = flingBehavior;
                        }
                        i3 |= i15;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i8 = i2 & 128;
                    if (i8 != 0) {
                        if ((i & 29360128) == 0) {
                            z4 = z2;
                            if (composerImplO.c(z4)) {
                                i9 = 8388608;
                            } else {
                                i9 = 4194304;
                            }
                            i3 |= i9;
                        }
                        if ((i & 234881024) == 0) {
                            int i16 = i3;
                            if (composerImplO.k(function1)) {
                                i12 = 67108864;
                            } else {
                                i12 = 33554432;
                            }
                            i10 = i16 | i12;
                        } else {
                            i10 = i3;
                        }
                        if ((i10 & 191739611) == 38347922 || !composerImplO.r()) {
                            composerImplO.n0();
                            if ((i & 1) != 0 || composerImplO.Z()) {
                                if ((i2 & 2) != 0) {
                                    lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                    i10 &= -113;
                                } else {
                                    lazyListStateA = lazyListState;
                                }
                                if (i13 != 0) {
                                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                                }
                                if (i4 != 0) {
                                    z3 = false;
                                }
                                if ((i2 & 16) != 0) {
                                    if (z3) {
                                        horizontal3 = Arrangement.b;
                                    } else {
                                        horizontal3 = Arrangement.a;
                                    }
                                    i10 &= -57345;
                                    horizontal2 = horizontal3;
                                }
                                if (i6 != 0) {
                                    vertical2 = Alignment.Companion.h;
                                }
                                if ((i2 & 64) != 0) {
                                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                    i10 &= -3670017;
                                }
                                if (i8 != 0) {
                                    z5 = true;
                                } else {
                                    z5 = z4;
                                }
                                i11 = i10;
                            } else {
                                composerImplO.v();
                                if ((i2 & 2) != 0) {
                                    i10 &= -113;
                                }
                                if ((i2 & 16) != 0) {
                                    i10 &= -57345;
                                }
                                if ((i2 & 64) != 0) {
                                    i10 &= -3670017;
                                }
                                horizontal2 = horizontal2;
                                vertical2 = vertical2;
                                z5 = z4;
                                i11 = i10;
                                lazyListStateA = lazyListState;
                                paddingValuesImpl = paddingValuesImpl;
                            }
                            FlingBehavior flingBehavior3 = flingBehaviorA;
                            boolean z8 = z3;
                            composerImplO.U();
                            int i17 = i11 >> 3;
                            composerImpl = composerImplO;
                            LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z8, false, flingBehavior3, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i17 & 458752) | (i17 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                            lazyListState2 = lazyListStateA;
                            paddingValues2 = paddingValuesImpl;
                            z6 = z8;
                            flingBehavior2 = flingBehavior3;
                            z7 = z5;
                            vertical3 = vertical2;
                            horizontal4 = horizontal2;
                        } else {
                            composerImplO.v();
                            lazyListState2 = lazyListState;
                            composerImpl = composerImplO;
                            paddingValues2 = paddingValuesImpl;
                            z6 = z3;
                            horizontal4 = horizontal2;
                            vertical3 = vertical2;
                            z7 = z4;
                            flingBehavior2 = flingBehaviorA;
                        }
                        recomposeScopeImplV = composerImpl.V();
                        if (recomposeScopeImplV != null) {
                            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(2);
                                }

                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    ((Number) obj2).intValue();
                                    LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                    return Unit.a;
                                }
                            };
                        }
                    }
                    i3 |= 12582912;
                    z4 = z2;
                    if ((i & 234881024) == 0) {
                        int i18 = i3;
                        if (composerImplO.k(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i10 = i18 | i12;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior4 = flingBehaviorA;
                        boolean z9 = z3;
                        composerImplO.U();
                        int i19 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z9, false, flingBehavior4, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i19 & 458752) | (i19 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z9;
                        flingBehavior2 = flingBehavior4;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior5 = flingBehaviorA;
                        boolean z10 = z3;
                        composerImplO.U();
                        int i110 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z10, false, flingBehavior5, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i110 & 458752) | (i110 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z10;
                        flingBehavior2 = flingBehavior5;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 196608;
                vertical2 = vertical;
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i15;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i111 = i3;
                        if (composerImplO.k(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i10 = i111 | i12;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior6 = flingBehaviorA;
                        boolean z11 = z3;
                        composerImplO.U();
                        int i112 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z11, false, flingBehavior6, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i112 & 458752) | (i112 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z11;
                        flingBehavior2 = flingBehavior6;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior7 = flingBehaviorA;
                        boolean z12 = z3;
                        composerImplO.U();
                        int i113 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z12, false, flingBehavior7, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i113 & 458752) | (i113 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z12;
                        flingBehavior2 = flingBehavior7;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i114 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i114 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior8 = flingBehaviorA;
                    boolean z13 = z3;
                    composerImplO.U();
                    int i115 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z13, false, flingBehavior8, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i115 & 458752) | (i115 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z13;
                    flingBehavior2 = flingBehavior8;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior9 = flingBehaviorA;
                    boolean z14 = z3;
                    composerImplO.U();
                    int i116 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z14, false, flingBehavior9, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i116 & 458752) | (i116 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z14;
                    flingBehavior2 = flingBehavior9;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 3072;
            z3 = z;
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerImplO.I(horizontal2)) {
                    }
                    i3 |= i14;
                } else {
                    horizontal2 = horizontal;
                }
                i3 |= i14;
            } else {
                horizontal2 = horizontal;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & 458752) == 0) {
                    vertical2 = vertical;
                    if (composerImplO.I(vertical2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i15;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i117 = i3;
                        if (composerImplO.k(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i10 = i117 | i12;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior10 = flingBehaviorA;
                        boolean z15 = z3;
                        composerImplO.U();
                        int i118 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z15, false, flingBehavior10, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i118 & 458752) | (i118 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z15;
                        flingBehavior2 = flingBehavior10;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior11 = flingBehaviorA;
                        boolean z16 = z3;
                        composerImplO.U();
                        int i119 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z16, false, flingBehavior11, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i119 & 458752) | (i119 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z16;
                        flingBehavior2 = flingBehavior11;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i1110 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i1110 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior12 = flingBehaviorA;
                    boolean z17 = z3;
                    composerImplO.U();
                    int i1111 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z17, false, flingBehavior12, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1111 & 458752) | (i1111 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z17;
                    flingBehavior2 = flingBehavior12;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior13 = flingBehaviorA;
                    boolean z18 = z3;
                    composerImplO.U();
                    int i1112 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z18, false, flingBehavior13, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1112 & 458752) | (i1112 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z18;
                    flingBehavior2 = flingBehavior13;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            vertical2 = vertical;
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i15;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i1113 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i1113 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior14 = flingBehaviorA;
                    boolean z19 = z3;
                    composerImplO.U();
                    int i1114 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z19, false, flingBehavior14, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1114 & 458752) | (i1114 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z19;
                    flingBehavior2 = flingBehavior14;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior15 = flingBehaviorA;
                    boolean z110 = z3;
                    composerImplO.U();
                    int i1115 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z110, false, flingBehavior15, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1115 & 458752) | (i1115 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z110;
                    flingBehavior2 = flingBehavior15;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i1116 = i3;
                if (composerImplO.k(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i10 = i1116 | i12;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior16 = flingBehaviorA;
                boolean z111 = z3;
                composerImplO.U();
                int i1117 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z111, false, flingBehavior16, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1117 & 458752) | (i1117 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z111;
                flingBehavior2 = flingBehavior16;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior17 = flingBehaviorA;
                boolean z112 = z3;
                composerImplO.U();
                int i1118 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z112, false, flingBehavior17, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1118 & 458752) | (i1118 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z112;
                flingBehavior2 = flingBehavior17;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 384;
        paddingValuesImpl = paddingValues;
        i4 = i2 & 8;
        if (i4 != 0) {
            if ((i & 7168) == 0) {
                z3 = z;
                if (composerImplO.c(z3)) {
                    i5 = 2048;
                } else {
                    i5 = 1024;
                }
                i3 |= i5;
            }
            if ((57344 & i) == 0) {
                if ((i2 & 16) == 0) {
                    horizontal2 = horizontal;
                    if (composerImplO.I(horizontal2)) {
                    }
                    i3 |= i14;
                } else {
                    horizontal2 = horizontal;
                }
                i3 |= i14;
            } else {
                horizontal2 = horizontal;
            }
            i6 = i2 & 32;
            if (i6 != 0) {
                if ((i & 458752) == 0) {
                    vertical2 = vertical;
                    if (composerImplO.I(vertical2)) {
                        i7 = 131072;
                    } else {
                        i7 = 65536;
                    }
                    i3 |= i7;
                }
                if ((i & 3670016) == 0) {
                    if ((i2 & 64) == 0) {
                        flingBehaviorA = flingBehavior;
                        if (composerImplO.I(flingBehaviorA)) {
                        }
                        i3 |= i15;
                    } else {
                        flingBehaviorA = flingBehavior;
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i8 = i2 & 128;
                if (i8 != 0) {
                    if ((i & 29360128) == 0) {
                        z4 = z2;
                        if (composerImplO.c(z4)) {
                            i9 = 8388608;
                        } else {
                            i9 = 4194304;
                        }
                        i3 |= i9;
                    }
                    if ((i & 234881024) == 0) {
                        int i1119 = i3;
                        if (composerImplO.k(function1)) {
                            i12 = 67108864;
                        } else {
                            i12 = 33554432;
                        }
                        i10 = i1119 | i12;
                    } else {
                        i10 = i3;
                    }
                    if ((i10 & 191739611) == 38347922) {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior18 = flingBehaviorA;
                        boolean z113 = z3;
                        composerImplO.U();
                        int i11110 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z113, false, flingBehavior18, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11110 & 458752) | (i11110 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z113;
                        flingBehavior2 = flingBehavior18;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    } else {
                        composerImplO.n0();
                        if ((i & 1) != 0) {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        } else {
                            if ((i2 & 2) != 0) {
                                lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                                i10 &= -113;
                            } else {
                                lazyListStateA = lazyListState;
                            }
                            if (i13 != 0) {
                                paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                            }
                            if (i4 != 0) {
                                z3 = false;
                            }
                            if ((i2 & 16) != 0) {
                                if (z3) {
                                    horizontal3 = Arrangement.a;
                                } else {
                                    horizontal3 = Arrangement.b;
                                }
                                i10 &= -57345;
                                horizontal2 = horizontal3;
                            }
                            if (i6 != 0) {
                                vertical2 = Alignment.Companion.h;
                            }
                            if ((i2 & 64) != 0) {
                                flingBehaviorA = ScrollableDefaults.a(composerImplO);
                                i10 &= -3670017;
                            }
                            if (i8 != 0) {
                                z5 = true;
                            } else {
                                z5 = z4;
                            }
                            i11 = i10;
                        }
                        FlingBehavior flingBehavior19 = flingBehaviorA;
                        boolean z114 = z3;
                        composerImplO.U();
                        int i11111 = i11 >> 3;
                        composerImpl = composerImplO;
                        LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z114, false, flingBehavior19, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11111 & 458752) | (i11111 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                        lazyListState2 = lazyListStateA;
                        paddingValues2 = paddingValuesImpl;
                        z6 = z114;
                        flingBehavior2 = flingBehavior19;
                        z7 = z5;
                        vertical3 = vertical2;
                        horizontal4 = horizontal2;
                    }
                    recomposeScopeImplV = composerImpl.V();
                    if (recomposeScopeImplV != null) {
                        recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(2);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                ((Number) obj2).intValue();
                                LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                                return Unit.a;
                            }
                        };
                    }
                }
                i3 |= 12582912;
                z4 = z2;
                if ((i & 234881024) == 0) {
                    int i11112 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i11112 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior110 = flingBehaviorA;
                    boolean z115 = z3;
                    composerImplO.U();
                    int i11113 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z115, false, flingBehavior110, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11113 & 458752) | (i11113 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z115;
                    flingBehavior2 = flingBehavior110;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior111 = flingBehaviorA;
                    boolean z116 = z3;
                    composerImplO.U();
                    int i11114 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z116, false, flingBehavior111, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11114 & 458752) | (i11114 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z116;
                    flingBehavior2 = flingBehavior111;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 196608;
            vertical2 = vertical;
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i15;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i11115 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i11115 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior112 = flingBehaviorA;
                    boolean z117 = z3;
                    composerImplO.U();
                    int i11116 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z117, false, flingBehavior112, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11116 & 458752) | (i11116 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z117;
                    flingBehavior2 = flingBehavior112;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior113 = flingBehaviorA;
                    boolean z118 = z3;
                    composerImplO.U();
                    int i11117 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z118, false, flingBehavior113, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11117 & 458752) | (i11117 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z118;
                    flingBehavior2 = flingBehavior113;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i11118 = i3;
                if (composerImplO.k(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i10 = i11118 | i12;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior114 = flingBehaviorA;
                boolean z119 = z3;
                composerImplO.U();
                int i11119 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z119, false, flingBehavior114, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i11119 & 458752) | (i11119 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z119;
                flingBehavior2 = flingBehavior114;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior115 = flingBehaviorA;
                boolean z1110 = z3;
                composerImplO.U();
                int i111110 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1110, false, flingBehavior115, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111110 & 458752) | (i111110 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z1110;
                flingBehavior2 = flingBehavior115;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 3072;
        z3 = z;
        if ((57344 & i) == 0) {
            if ((i2 & 16) == 0) {
                horizontal2 = horizontal;
                if (composerImplO.I(horizontal2)) {
                }
                i3 |= i14;
            } else {
                horizontal2 = horizontal;
            }
            i3 |= i14;
        } else {
            horizontal2 = horizontal;
        }
        i6 = i2 & 32;
        if (i6 != 0) {
            if ((i & 458752) == 0) {
                vertical2 = vertical;
                if (composerImplO.I(vertical2)) {
                    i7 = 131072;
                } else {
                    i7 = 65536;
                }
                i3 |= i7;
            }
            if ((i & 3670016) == 0) {
                if ((i2 & 64) == 0) {
                    flingBehaviorA = flingBehavior;
                    if (composerImplO.I(flingBehaviorA)) {
                    }
                    i3 |= i15;
                } else {
                    flingBehaviorA = flingBehavior;
                }
                i3 |= i15;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i8 = i2 & 128;
            if (i8 != 0) {
                if ((i & 29360128) == 0) {
                    z4 = z2;
                    if (composerImplO.c(z4)) {
                        i9 = 8388608;
                    } else {
                        i9 = 4194304;
                    }
                    i3 |= i9;
                }
                if ((i & 234881024) == 0) {
                    int i111111 = i3;
                    if (composerImplO.k(function1)) {
                        i12 = 67108864;
                    } else {
                        i12 = 33554432;
                    }
                    i10 = i111111 | i12;
                } else {
                    i10 = i3;
                }
                if ((i10 & 191739611) == 38347922) {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior116 = flingBehaviorA;
                    boolean z1111 = z3;
                    composerImplO.U();
                    int i111112 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1111, false, flingBehavior116, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111112 & 458752) | (i111112 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z1111;
                    flingBehavior2 = flingBehavior116;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                } else {
                    composerImplO.n0();
                    if ((i & 1) != 0) {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    } else {
                        if ((i2 & 2) != 0) {
                            lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                            i10 &= -113;
                        } else {
                            lazyListStateA = lazyListState;
                        }
                        if (i13 != 0) {
                            paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                        if (i4 != 0) {
                            z3 = false;
                        }
                        if ((i2 & 16) != 0) {
                            if (z3) {
                                horizontal3 = Arrangement.a;
                            } else {
                                horizontal3 = Arrangement.b;
                            }
                            i10 &= -57345;
                            horizontal2 = horizontal3;
                        }
                        if (i6 != 0) {
                            vertical2 = Alignment.Companion.h;
                        }
                        if ((i2 & 64) != 0) {
                            flingBehaviorA = ScrollableDefaults.a(composerImplO);
                            i10 &= -3670017;
                        }
                        if (i8 != 0) {
                            z5 = true;
                        } else {
                            z5 = z4;
                        }
                        i11 = i10;
                    }
                    FlingBehavior flingBehavior117 = flingBehaviorA;
                    boolean z1112 = z3;
                    composerImplO.U();
                    int i111113 = i11 >> 3;
                    composerImpl = composerImplO;
                    LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1112, false, flingBehavior117, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111113 & 458752) | (i111113 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                    lazyListState2 = lazyListStateA;
                    paddingValues2 = paddingValuesImpl;
                    z6 = z1112;
                    flingBehavior2 = flingBehavior117;
                    z7 = z5;
                    vertical3 = vertical2;
                    horizontal4 = horizontal2;
                }
                recomposeScopeImplV = composerImpl.V();
                if (recomposeScopeImplV != null) {
                    recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            ((Number) obj2).intValue();
                            LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                            return Unit.a;
                        }
                    };
                }
            }
            i3 |= 12582912;
            z4 = z2;
            if ((i & 234881024) == 0) {
                int i111114 = i3;
                if (composerImplO.k(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i10 = i111114 | i12;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior118 = flingBehaviorA;
                boolean z1113 = z3;
                composerImplO.U();
                int i111115 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1113, false, flingBehavior118, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111115 & 458752) | (i111115 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z1113;
                flingBehavior2 = flingBehavior118;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior119 = flingBehaviorA;
                boolean z1114 = z3;
                composerImplO.U();
                int i111116 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1114, false, flingBehavior119, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111116 & 458752) | (i111116 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z1114;
                flingBehavior2 = flingBehavior119;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 196608;
        vertical2 = vertical;
        if ((i & 3670016) == 0) {
            if ((i2 & 64) == 0) {
                flingBehaviorA = flingBehavior;
                if (composerImplO.I(flingBehaviorA)) {
                }
                i3 |= i15;
            } else {
                flingBehaviorA = flingBehavior;
            }
            i3 |= i15;
        } else {
            flingBehaviorA = flingBehavior;
        }
        i8 = i2 & 128;
        if (i8 != 0) {
            if ((i & 29360128) == 0) {
                z4 = z2;
                if (composerImplO.c(z4)) {
                    i9 = 8388608;
                } else {
                    i9 = 4194304;
                }
                i3 |= i9;
            }
            if ((i & 234881024) == 0) {
                int i111117 = i3;
                if (composerImplO.k(function1)) {
                    i12 = 67108864;
                } else {
                    i12 = 33554432;
                }
                i10 = i111117 | i12;
            } else {
                i10 = i3;
            }
            if ((i10 & 191739611) == 38347922) {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior1110 = flingBehaviorA;
                boolean z1115 = z3;
                composerImplO.U();
                int i111118 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1115, false, flingBehavior1110, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111118 & 458752) | (i111118 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z1115;
                flingBehavior2 = flingBehavior1110;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            } else {
                composerImplO.n0();
                if ((i & 1) != 0) {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                } else {
                    if ((i2 & 2) != 0) {
                        lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                        i10 &= -113;
                    } else {
                        lazyListStateA = lazyListState;
                    }
                    if (i13 != 0) {
                        paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                    }
                    if (i4 != 0) {
                        z3 = false;
                    }
                    if ((i2 & 16) != 0) {
                        if (z3) {
                            horizontal3 = Arrangement.a;
                        } else {
                            horizontal3 = Arrangement.b;
                        }
                        i10 &= -57345;
                        horizontal2 = horizontal3;
                    }
                    if (i6 != 0) {
                        vertical2 = Alignment.Companion.h;
                    }
                    if ((i2 & 64) != 0) {
                        flingBehaviorA = ScrollableDefaults.a(composerImplO);
                        i10 &= -3670017;
                    }
                    if (i8 != 0) {
                        z5 = true;
                    } else {
                        z5 = z4;
                    }
                    i11 = i10;
                }
                FlingBehavior flingBehavior1111 = flingBehaviorA;
                boolean z1116 = z3;
                composerImplO.U();
                int i111119 = i11 >> 3;
                composerImpl = composerImplO;
                LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1116, false, flingBehavior1111, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i111119 & 458752) | (i111119 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
                lazyListState2 = lazyListStateA;
                paddingValues2 = paddingValuesImpl;
                z6 = z1116;
                flingBehavior2 = flingBehavior1111;
                z7 = z5;
                vertical3 = vertical2;
                horizontal4 = horizontal2;
            }
            recomposeScopeImplV = composerImpl.V();
            if (recomposeScopeImplV != null) {
                recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        ((Number) obj2).intValue();
                        LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                        return Unit.a;
                    }
                };
            }
        }
        i3 |= 12582912;
        z4 = z2;
        if ((i & 234881024) == 0) {
            int i1111110 = i3;
            if (composerImplO.k(function1)) {
                i12 = 67108864;
            } else {
                i12 = 33554432;
            }
            i10 = i1111110 | i12;
        } else {
            i10 = i3;
        }
        if ((i10 & 191739611) == 38347922) {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                    i10 &= -113;
                } else {
                    lazyListStateA = lazyListState;
                }
                if (i13 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        horizontal3 = Arrangement.a;
                    } else {
                        horizontal3 = Arrangement.b;
                    }
                    i10 &= -57345;
                    horizontal2 = horizontal3;
                }
                if (i6 != 0) {
                    vertical2 = Alignment.Companion.h;
                }
                if ((i2 & 64) != 0) {
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                i11 = i10;
            } else {
                if ((i2 & 2) != 0) {
                    lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                    i10 &= -113;
                } else {
                    lazyListStateA = lazyListState;
                }
                if (i13 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        horizontal3 = Arrangement.a;
                    } else {
                        horizontal3 = Arrangement.b;
                    }
                    i10 &= -57345;
                    horizontal2 = horizontal3;
                }
                if (i6 != 0) {
                    vertical2 = Alignment.Companion.h;
                }
                if ((i2 & 64) != 0) {
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                i11 = i10;
            }
            FlingBehavior flingBehavior1112 = flingBehaviorA;
            boolean z1117 = z3;
            composerImplO.U();
            int i1111111 = i11 >> 3;
            composerImpl = composerImplO;
            LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1117, false, flingBehavior1112, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1111111 & 458752) | (i1111111 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
            lazyListState2 = lazyListStateA;
            paddingValues2 = paddingValuesImpl;
            z6 = z1117;
            flingBehavior2 = flingBehavior1112;
            z7 = z5;
            vertical3 = vertical2;
            horizontal4 = horizontal2;
        } else {
            composerImplO.n0();
            if ((i & 1) != 0) {
                if ((i2 & 2) != 0) {
                    lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                    i10 &= -113;
                } else {
                    lazyListStateA = lazyListState;
                }
                if (i13 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        horizontal3 = Arrangement.a;
                    } else {
                        horizontal3 = Arrangement.b;
                    }
                    i10 &= -57345;
                    horizontal2 = horizontal3;
                }
                if (i6 != 0) {
                    vertical2 = Alignment.Companion.h;
                }
                if ((i2 & 64) != 0) {
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                i11 = i10;
            } else {
                if ((i2 & 2) != 0) {
                    lazyListStateA = LazyListStateKt.a(0, 3, composerImplO);
                    i10 &= -113;
                } else {
                    lazyListStateA = lazyListState;
                }
                if (i13 != 0) {
                    paddingValuesImpl = new PaddingValuesImpl(0.0f, 0.0f, 0.0f, 0.0f);
                }
                if (i4 != 0) {
                    z3 = false;
                }
                if ((i2 & 16) != 0) {
                    if (z3) {
                        horizontal3 = Arrangement.a;
                    } else {
                        horizontal3 = Arrangement.b;
                    }
                    i10 &= -57345;
                    horizontal2 = horizontal3;
                }
                if (i6 != 0) {
                    vertical2 = Alignment.Companion.h;
                }
                if ((i2 & 64) != 0) {
                    flingBehaviorA = ScrollableDefaults.a(composerImplO);
                    i10 &= -3670017;
                }
                if (i8 != 0) {
                    z5 = true;
                } else {
                    z5 = z4;
                }
                i11 = i10;
            }
            FlingBehavior flingBehavior1113 = flingBehaviorA;
            boolean z1118 = z3;
            composerImplO.U();
            int i1111112 = i11 >> 3;
            composerImpl = composerImplO;
            LazyListKt.a(modifier, lazyListStateA, paddingValuesImpl, z1118, false, flingBehavior1113, z5, null, null, vertical2, horizontal2, function1, composerImpl, (i11 & 14) | 24576 | (i11 & 112) | (i11 & 896) | (i11 & 7168) | (i1111112 & 458752) | (i1111112 & 3670016), ((i11 >> 15) & 14) | ((i11 >> 9) & 112) | ((i11 >> 18) & 896), 896);
            lazyListState2 = lazyListStateA;
            paddingValues2 = paddingValuesImpl;
            z6 = z1118;
            flingBehavior2 = flingBehavior1113;
            z7 = z5;
            vertical3 = vertical2;
            horizontal4 = horizontal2;
        }
        recomposeScopeImplV = composerImpl.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.foundation.lazy.LazyDslKt$LazyRow$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    LazyDslKt.b(modifier, lazyListState2, paddingValues2, z6, horizontal4, vertical3, flingBehavior2, z7, function1, (Composer) obj, RecomposeScopeImplKt.a(i | 1), i2);
                    return Unit.a;
                }
            };
        }
    }
}
