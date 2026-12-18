package androidx.recyclerview.widget;

import androidx.collection.LongSparseArray;
import androidx.collection.LongSparseArrayKt;
import androidx.collection.SimpleArrayMap;
import androidx.core.util.Pools;
import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class ViewInfoStore {
    public final SimpleArrayMap a = new SimpleArrayMap(0);
    public final LongSparseArray b = new LongSparseArray((Object) null);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class InfoRecord {
        public static final Pools.SimplePool d = new Pools.SimplePool(20);
        public int a;
        public RecyclerView.ItemAnimator.ItemHolderInfo b;
        public RecyclerView.ItemAnimator.ItemHolderInfo c;

        public static InfoRecord a() {
            InfoRecord infoRecord = (InfoRecord) d.a();
            return infoRecord == null ? new InfoRecord() : infoRecord;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ProcessCallback {
    }

    public final void a(RecyclerView.ViewHolder viewHolder, RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo) {
        SimpleArrayMap simpleArrayMap = this.a;
        InfoRecord infoRecordA = (InfoRecord) simpleArrayMap.get(viewHolder);
        if (infoRecordA == null) {
            infoRecordA = InfoRecord.a();
            simpleArrayMap.put(viewHolder, infoRecordA);
        }
        infoRecordA.c = itemHolderInfo;
        infoRecordA.a |= 8;
    }

    public final RecyclerView.ItemAnimator.ItemHolderInfo b(RecyclerView.ViewHolder viewHolder, int i) {
        InfoRecord infoRecord;
        RecyclerView.ItemAnimator.ItemHolderInfo itemHolderInfo;
        SimpleArrayMap simpleArrayMap = this.a;
        int iD = simpleArrayMap.d(viewHolder);
        if (iD >= 0 && (infoRecord = (InfoRecord) simpleArrayMap.i(iD)) != null) {
            int i2 = infoRecord.a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                infoRecord.a = i3;
                if (i == 4) {
                    itemHolderInfo = infoRecord.b;
                } else if (i == 8) {
                    itemHolderInfo = infoRecord.c;
                } else {
                    j.x("Must provide flag PRE or POST");
                }
                if ((i3 & 12) == 0) {
                    simpleArrayMap.g(iD);
                    infoRecord.a = 0;
                    infoRecord.b = null;
                    infoRecord.c = null;
                    InfoRecord.d.b(infoRecord);
                }
                return itemHolderInfo;
            }
        }
        return null;
    }

    public final void c(RecyclerView.ViewHolder viewHolder) {
        InfoRecord infoRecord = (InfoRecord) this.a.get(viewHolder);
        if (infoRecord == null) {
            return;
        }
        infoRecord.a &= -2;
    }

    public final void d(RecyclerView.ViewHolder viewHolder) {
        LongSparseArray longSparseArray = this.b;
        for (int iL = longSparseArray.l() - 1; iL >= 0; iL--) {
            if (viewHolder == longSparseArray.m(iL)) {
                Object[] objArr = longSparseArray.h;
                Object obj = objArr[iL];
                Object obj2 = LongSparseArrayKt.a;
                if (obj == obj2) {
                    break;
                }
                objArr[iL] = obj2;
                longSparseArray.f = true;
                break;
            }
        }
        InfoRecord infoRecord = (InfoRecord) this.a.remove(viewHolder);
        if (infoRecord != null) {
            infoRecord.a = 0;
            infoRecord.b = null;
            infoRecord.c = null;
            InfoRecord.d.b(infoRecord);
        }
    }
}
