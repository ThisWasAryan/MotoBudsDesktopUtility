package androidx.datastore.preferences.core;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.core.CorruptionException;
import androidx.datastore.core.Serializer;
import androidx.datastore.core.UncloseableOutputStream;
import androidx.datastore.preferences.PreferencesProto;
import androidx.datastore.preferences.protobuf.ByteString;
import androidx.datastore.preferences.protobuf.GeneratedMessageLite;
import androidx.datastore.preferences.protobuf.Internal;
import androidx.datastore.preferences.protobuf.InvalidProtocolBufferException;
import defpackage.j;
import defpackage.y5;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/datastore/preferences/core/PreferencesFileSerializer;", "Landroidx/datastore/core/Serializer;", "Landroidx/datastore/preferences/core/Preferences;", "datastore-preferences-core_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class PreferencesFileSerializer implements Serializer<Preferences> {
    public static final PreferencesFileSerializer a = new PreferencesFileSerializer();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PreferencesProto.Value.ValueCase.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[6] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[2] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[3] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[4] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[5] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[7] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[8] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            a = iArr;
        }
    }

    public final MutablePreferences a(FileInputStream fileInputStream) throws CorruptionException {
        try {
            PreferencesProto.PreferenceMap preferenceMapA = PreferencesProto.PreferenceMap.A(fileInputStream);
            Preferences.Pair[] pairArr = new Preferences.Pair[0];
            MutablePreferences mutablePreferences = new MutablePreferences(false);
            Preferences.Pair[] pairArr2 = (Preferences.Pair[]) Arrays.copyOf(pairArr, pairArr.length);
            mutablePreferences.c();
            if (pairArr2.length > 0) {
                pairArr2[0].getClass();
                mutablePreferences.f(null, null);
                throw null;
            }
            Map mapY = preferenceMapA.y();
            mapY.getClass();
            for (Map.Entry entry : mapY.entrySet()) {
                String str = (String) entry.getKey();
                PreferencesProto.Value value = (PreferencesProto.Value) entry.getValue();
                str.getClass();
                value.getClass();
                PreferencesProto.Value.ValueCase valueCaseP = value.P();
                switch (valueCaseP == null ? -1 : WhenMappings.a[valueCaseP.ordinal()]) {
                    case -1:
                        throw new CorruptionException("Value case is null.", null);
                    case 0:
                    default:
                        y5.d();
                        return null;
                    case 1:
                        mutablePreferences.f(new Preferences.Key(str), Boolean.valueOf(value.F()));
                        break;
                    case 2:
                        mutablePreferences.f(new Preferences.Key(str), Float.valueOf(value.K()));
                        break;
                    case 3:
                        mutablePreferences.f(new Preferences.Key(str), Double.valueOf(value.J()));
                        break;
                    case 4:
                        mutablePreferences.f(new Preferences.Key(str), Integer.valueOf(value.L()));
                        break;
                    case 5:
                        mutablePreferences.f(new Preferences.Key(str), Long.valueOf(value.M()));
                        break;
                    case 6:
                        Preferences.Key key = new Preferences.Key(str);
                        String strN = value.N();
                        strN.getClass();
                        mutablePreferences.f(key, strN);
                        break;
                    case 7:
                        Preferences.Key key2 = new Preferences.Key(str);
                        Internal.ProtobufList protobufListZ = value.O().z();
                        protobufListZ.getClass();
                        mutablePreferences.f(key2, CollectionsKt.o0(protobufListZ));
                        break;
                    case 8:
                        Preferences.Key key3 = new Preferences.Key(str);
                        byte[] bArrS = value.G().s();
                        bArrS.getClass();
                        mutablePreferences.f(key3, bArrS);
                        break;
                    case 9:
                        throw new CorruptionException("Value not set.", null);
                }
            }
            return new MutablePreferences(new LinkedHashMap(mutablePreferences.a()), true);
        } catch (InvalidProtocolBufferException e) {
            throw new CorruptionException("Unable to parse preferences proto.", e);
        }
    }

    public final void b(Object obj, UncloseableOutputStream uncloseableOutputStream) throws IOException {
        GeneratedMessageLite generatedMessageLiteK;
        Map mapA = ((Preferences) obj).a();
        PreferencesProto.PreferenceMap.Builder builderZ = PreferencesProto.PreferenceMap.z();
        for (Map.Entry entry : mapA.entrySet()) {
            Preferences.Key key = (Preferences.Key) entry.getKey();
            Object value = entry.getValue();
            String str = key.a;
            if (value instanceof Boolean) {
                PreferencesProto.Value.Builder builderQ = PreferencesProto.Value.Q();
                boolean zBooleanValue = ((Boolean) value).booleanValue();
                builderQ.m();
                PreferencesProto.Value.C((PreferencesProto.Value) builderQ.g, zBooleanValue);
                generatedMessageLiteK = builderQ.k();
            } else if (value instanceof Float) {
                PreferencesProto.Value.Builder builderQ2 = PreferencesProto.Value.Q();
                float fFloatValue = ((Number) value).floatValue();
                builderQ2.m();
                PreferencesProto.Value.D((PreferencesProto.Value) builderQ2.g, fFloatValue);
                generatedMessageLiteK = builderQ2.k();
            } else if (value instanceof Double) {
                PreferencesProto.Value.Builder builderQ3 = PreferencesProto.Value.Q();
                double dDoubleValue = ((Number) value).doubleValue();
                builderQ3.m();
                PreferencesProto.Value.A((PreferencesProto.Value) builderQ3.g, dDoubleValue);
                generatedMessageLiteK = builderQ3.k();
            } else if (value instanceof Integer) {
                PreferencesProto.Value.Builder builderQ4 = PreferencesProto.Value.Q();
                int iIntValue = ((Number) value).intValue();
                builderQ4.m();
                PreferencesProto.Value.E((PreferencesProto.Value) builderQ4.g, iIntValue);
                generatedMessageLiteK = builderQ4.k();
            } else if (value instanceof Long) {
                PreferencesProto.Value.Builder builderQ5 = PreferencesProto.Value.Q();
                long jLongValue = ((Number) value).longValue();
                builderQ5.m();
                PreferencesProto.Value.x((PreferencesProto.Value) builderQ5.g, jLongValue);
                generatedMessageLiteK = builderQ5.k();
            } else if (value instanceof String) {
                PreferencesProto.Value.Builder builderQ6 = PreferencesProto.Value.Q();
                builderQ6.m();
                PreferencesProto.Value.y((PreferencesProto.Value) builderQ6.g, (String) value);
                generatedMessageLiteK = builderQ6.k();
            } else if (value instanceof Set) {
                PreferencesProto.Value.Builder builderQ7 = PreferencesProto.Value.Q();
                PreferencesProto.StringSet.Builder builderA = PreferencesProto.StringSet.A();
                builderA.m();
                PreferencesProto.StringSet.x((PreferencesProto.StringSet) builderA.g, (Set) value);
                builderQ7.m();
                PreferencesProto.Value.z((PreferencesProto.Value) builderQ7.g, (PreferencesProto.StringSet) builderA.k());
                generatedMessageLiteK = builderQ7.k();
            } else {
                if (!(value instanceof byte[])) {
                    j.m("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return;
                }
                PreferencesProto.Value.Builder builderQ8 = PreferencesProto.Value.Q();
                byte[] bArr = (byte[]) value;
                ByteString byteStringH = ByteString.h(bArr, 0, bArr.length);
                builderQ8.m();
                PreferencesProto.Value.B((PreferencesProto.Value) builderQ8.g, byteStringH);
                generatedMessageLiteK = builderQ8.k();
            }
            builderZ.getClass();
            str.getClass();
            builderZ.m();
            PreferencesProto.PreferenceMap.x((PreferencesProto.PreferenceMap) builderZ.g).put(str, (PreferencesProto.Value) generatedMessageLiteK);
        }
        ((PreferencesProto.PreferenceMap) builderZ.k()).l(uncloseableOutputStream);
    }
}
