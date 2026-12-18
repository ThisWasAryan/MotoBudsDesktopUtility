package com.motorola.motobuds.audioshare;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.buds.core.database.dao.AudioShareDao;
import defpackage.j;
import java.util.ArrayList;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Singleton
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareRepository;", "", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AudioShareRepository {
    public final AudioShareDao a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/audioshare/AudioShareRepository$Companion;", "", "", "MAX_RECENT_DEVICES", "I", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public AudioShareRepository(AudioShareDao audioShareDao) {
        this.a = audioShareDao;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(ArrayList arrayList, ContinuationImpl continuationImpl) {
        AudioShareRepository$saveDevices$1 audioShareRepository$saveDevices$1;
        if (continuationImpl instanceof AudioShareRepository$saveDevices$1) {
            audioShareRepository$saveDevices$1 = (AudioShareRepository$saveDevices$1) continuationImpl;
            int i = audioShareRepository$saveDevices$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                audioShareRepository$saveDevices$1.k = i - Integer.MIN_VALUE;
            } else {
                audioShareRepository$saveDevices$1 = new AudioShareRepository$saveDevices$1(this, continuationImpl);
            }
        } else {
            audioShareRepository$saveDevices$1 = new AudioShareRepository$saveDevices$1(this, continuationImpl);
        }
        Object obj = audioShareRepository$saveDevices$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = audioShareRepository$saveDevices$1.k;
        Unit unit = Unit.a;
        AudioShareDao audioShareDao = this.a;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (!arrayList.isEmpty()) {
                audioShareRepository$saveDevices$1.k = 1;
                if (audioShareDao.insertDevices(arrayList, audioShareRepository$saveDevices$1) != coroutineSingletons) {
                }
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(obj);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        audioShareRepository$saveDevices$1.k = 2;
        return audioShareDao.pruneOldDevices(audioShareRepository$saveDevices$1) == coroutineSingletons ? coroutineSingletons : unit;
    }
}
