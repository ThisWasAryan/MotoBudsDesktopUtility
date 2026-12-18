package androidx.compose.animation.core;

import androidx.collection.MutableIntObjectMap;
import androidx.collection.ScatterMapKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Immutable;
import androidx.compose.runtime.internal.StabilityInferred;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec;", "T", "Landroidx/compose/animation/core/DurationBasedAnimationSpec;", "KeyframeEntity", "KeyframesSpecConfig", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@Immutable
@SourceDebugExtension
public final class KeyframesSpec<T> implements DurationBasedAnimationSpec<T> {
    public final KeyframesSpecConfig a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\b\u0012\u0004\u0012\u00028\u00010\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "T", "Landroidx/compose/animation/core/KeyframeBaseEntity;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class KeyframeEntity<T> extends KeyframeBaseEntity<T> {
        public final boolean equals(Object obj) {
            if (!(obj instanceof KeyframeEntity)) {
                return false;
            }
            KeyframeEntity keyframeEntity = (KeyframeEntity) obj;
            return keyframeEntity.a.equals(this.a) && Intrinsics.a(keyframeEntity.b, this.b);
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000*\u0004\b\u0001\u0010\u00012\u0014\u0012\u0004\u0012\u00028\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00030\u0002¨\u0006\u0004"}, d2 = {"Landroidx/compose/animation/core/KeyframesSpec$KeyframesSpecConfig;", "T", "Landroidx/compose/animation/core/KeyframesSpecBaseConfig;", "Landroidx/compose/animation/core/KeyframesSpec$KeyframeEntity;", "animation-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class KeyframesSpecConfig<T> extends KeyframesSpecBaseConfig<T, KeyframeEntity<T>> {
        public final KeyframeEntity a(Float f, int i) {
            KeyframeEntity keyframeEntity;
            long j;
            long j2;
            long j3;
            int iB;
            long[] jArr;
            int i2 = i;
            KeyframeEntity keyframeEntity2 = new KeyframeEntity(f, EasingKt.c);
            MutableIntObjectMap mutableIntObjectMap = this.b;
            mutableIntObjectMap.getClass();
            int i3 = -862048943;
            int iHashCode = Integer.hashCode(i2) * (-862048943);
            int i4 = iHashCode ^ (iHashCode << 16);
            int i5 = i4 >>> 7;
            int i6 = i4 & 127;
            int i7 = mutableIntObjectMap.d;
            int i8 = i5 & i7;
            int i9 = 0;
            loop0: while (true) {
                long[] jArr2 = mutableIntObjectMap.a;
                int i10 = i8 >> 3;
                int i11 = (i8 & 7) << 3;
                int i12 = i9;
                long j4 = (((-i11) >> 63) & (jArr2[i10 + 1] << (64 - i11))) | (jArr2[i10] >>> i11);
                long j5 = i6;
                long j6 = j4 ^ (j5 * 72340172838076673L);
                long j7 = (j6 - 72340172838076673L) & (~j6) & (-9187201950435737472L);
                while (j7 != 0) {
                    iB = ((Long.numberOfTrailingZeros(j7) >> 3) + i8) & i7;
                    int i13 = i3;
                    if (mutableIntObjectMap.b[iB] == i2) {
                        keyframeEntity = keyframeEntity2;
                        break loop0;
                    }
                    j7 &= j7 - 1;
                    i3 = i13;
                }
                int i14 = i3;
                if ((j4 & ((~j4) << 6) & (-9187201950435737472L)) != 0) {
                    int iB2 = mutableIntObjectMap.b(i5);
                    long j8 = 255;
                    if (mutableIntObjectMap.f != 0 || ((mutableIntObjectMap.a[iB2 >> 3] >> ((iB2 & 7) << 3)) & 255) == 254) {
                        keyframeEntity = keyframeEntity2;
                        j = j5;
                        j2 = 255;
                        j3 = 128;
                        iB = iB2;
                    } else {
                        int i15 = mutableIntObjectMap.d;
                        if (i15 > 8) {
                            j3 = 128;
                            if (Long.compareUnsigned(((long) mutableIntObjectMap.e) * 32, ((long) i15) * 25) <= 0) {
                                long[] jArr3 = mutableIntObjectMap.a;
                                int i16 = mutableIntObjectMap.d;
                                int[] iArr = mutableIntObjectMap.b;
                                Object[] objArr = mutableIntObjectMap.c;
                                int i17 = (i16 + 7) >> 3;
                                int i18 = 0;
                                while (i18 < i17) {
                                    long j9 = jArr3[i18] & (-9187201950435737472L);
                                    jArr3[i18] = (-72340172838076674L) & ((~j9) + (j9 >>> 7));
                                    i18++;
                                    j8 = j8;
                                    j5 = j5;
                                }
                                j = j5;
                                j2 = j8;
                                int iZ = ArraysKt.z(jArr3);
                                int i19 = iZ - 1;
                                long j10 = 72057594037927935L;
                                jArr3[i19] = (jArr3[i19] & 72057594037927935L) | (-72057594037927936L);
                                jArr3[iZ] = jArr3[0];
                                int i20 = 0;
                                while (i20 != i16) {
                                    int i21 = i20 >> 3;
                                    int i22 = (i20 & 7) << 3;
                                    long j11 = (jArr3[i21] >> i22) & j2;
                                    if (j11 != 128 && j11 == 254) {
                                        int iHashCode2 = Integer.hashCode(iArr[i20]) * i14;
                                        int i23 = iHashCode2 ^ (iHashCode2 << 16);
                                        int i24 = i23 >>> 7;
                                        int iB3 = mutableIntObjectMap.b(i24);
                                        int i25 = i24 & i16;
                                        long j12 = j10;
                                        if (((iB3 - i25) & i16) / 8 == ((i20 - i25) & i16) / 8) {
                                            jArr3[i21] = ((~(j2 << i22)) & jArr3[i21]) | (((long) (i23 & 127)) << i22);
                                            jArr3[jArr3.length - 1] = (jArr3[0] & j12) | Long.MIN_VALUE;
                                            i20++;
                                        } else {
                                            int i26 = iB3 >> 3;
                                            long j13 = jArr3[i26];
                                            int i27 = (iB3 & 7) << 3;
                                            if (((j13 >> i27) & j2) == 128) {
                                                jArr3[i26] = ((~(j2 << i27)) & j13) | (((long) (i23 & 127)) << i27);
                                                jArr3[i21] = (jArr3[i21] & (~(j2 << i22))) | (128 << i22);
                                                iArr[iB3] = iArr[i20];
                                                iArr[i20] = 0;
                                                objArr[iB3] = objArr[i20];
                                                objArr[i20] = null;
                                            } else {
                                                jArr3[i26] = (((long) (i23 & 127)) << i27) | ((~(j2 << i27)) & j13);
                                                int i28 = iArr[iB3];
                                                iArr[iB3] = iArr[i20];
                                                iArr[i20] = i28;
                                                Object obj = objArr[iB3];
                                                objArr[iB3] = objArr[i20];
                                                objArr[i20] = obj;
                                                i20--;
                                            }
                                            jArr3[jArr3.length - 1] = (jArr3[0] & j12) | Long.MIN_VALUE;
                                            i20++;
                                        }
                                        keyframeEntity2 = keyframeEntity2;
                                        j10 = j12;
                                    } else {
                                        i20++;
                                    }
                                }
                                keyframeEntity = keyframeEntity2;
                                mutableIntObjectMap.f = ScatterMapKt.a(mutableIntObjectMap.d) - mutableIntObjectMap.e;
                            }
                            iB = mutableIntObjectMap.b(i5);
                        } else {
                            j3 = 128;
                        }
                        keyframeEntity = keyframeEntity2;
                        j = j5;
                        j2 = 255;
                        int iB4 = ScatterMapKt.b(mutableIntObjectMap.d);
                        long[] jArr4 = mutableIntObjectMap.a;
                        int[] iArr2 = mutableIntObjectMap.b;
                        Object[] objArr2 = mutableIntObjectMap.c;
                        int i29 = mutableIntObjectMap.d;
                        mutableIntObjectMap.c(iB4);
                        long[] jArr5 = mutableIntObjectMap.a;
                        int[] iArr3 = mutableIntObjectMap.b;
                        Object[] objArr3 = mutableIntObjectMap.c;
                        int i30 = mutableIntObjectMap.d;
                        int i31 = 0;
                        while (i31 < i29) {
                            if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & 255) < j3) {
                                int i32 = iArr2[i31];
                                int iHashCode3 = Integer.hashCode(i32) * i14;
                                int i33 = iHashCode3 ^ (iHashCode3 << 16);
                                int iB5 = mutableIntObjectMap.b(i33 >>> 7);
                                jArr = jArr5;
                                long j14 = i33 & 127;
                                int i34 = iB5 >> 3;
                                int i35 = (iB5 & 7) << 3;
                                long j15 = (jArr[i34] & (~(255 << i35))) | (j14 << i35);
                                jArr[i34] = j15;
                                jArr[(((iB5 - 7) & i30) + (i30 & 7)) >> 3] = j15;
                                iArr3[iB5] = i32;
                                objArr3[iB5] = objArr2[i31];
                            } else {
                                jArr = jArr5;
                            }
                            i31++;
                            jArr4 = jArr4;
                            jArr5 = jArr;
                        }
                        iB = mutableIntObjectMap.b(i5);
                    }
                    mutableIntObjectMap.e++;
                    int i36 = mutableIntObjectMap.f;
                    long[] jArr6 = mutableIntObjectMap.a;
                    int i37 = iB >> 3;
                    long j16 = jArr6[i37];
                    int i38 = (iB & 7) << 3;
                    mutableIntObjectMap.f = i36 - (((j16 >> i38) & j2) == j3 ? 1 : 0);
                    int i39 = mutableIntObjectMap.d;
                    long j17 = (j16 & (~(j2 << i38))) | (j << i38);
                    jArr6[i37] = j17;
                    jArr6[(((iB - 7) & i39) + (i39 & 7)) >> 3] = j17;
                    break;
                }
                i9 = i12 + 8;
                i8 = (i8 + i9) & i7;
                i2 = i;
                i3 = i14;
            }
            mutableIntObjectMap.b[iB] = i;
            mutableIntObjectMap.c[iB] = keyframeEntity;
            return keyframeEntity;
        }
    }

    public KeyframesSpec(KeyframesSpecConfig keyframesSpecConfig) {
        this.a = keyframesSpecConfig;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0063 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x0065 A[LOOP:0: B:5:0x0017->B:15:0x0065, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0068 A[EDGE_INSN: B:19:0x0068->B:16:0x0068 BREAK  A[LOOP:0: B:5:0x0017->B:15:0x0065], SYNTHETIC] */
    @Override // androidx.compose.animation.core.DurationBasedAnimationSpec, androidx.compose.animation.core.AnimationSpec
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final VectorizedKeyframesSpec a(TwoWayConverter twoWayConverter) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        KeyframesSpecConfig keyframesSpecConfig = this.a;
        MutableIntObjectMap mutableIntObjectMap = keyframesSpecConfig.b;
        int[] iArr = mutableIntObjectMap.b;
        Object[] objArr = mutableIntObjectMap.c;
        long[] jArr = mutableIntObjectMap.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            int i4 = (i << 3) + i3;
                            int i5 = iArr[i4];
                            KeyframeEntity keyframeEntity = (KeyframeEntity) objArr[i4];
                            linkedHashMap.put(Integer.valueOf(i5), new Pair(twoWayConverter.getA().i(keyframeEntity.a), keyframeEntity.b));
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return new VectorizedKeyframesSpec(linkedHashMap, keyframesSpecConfig.a);
    }
}
