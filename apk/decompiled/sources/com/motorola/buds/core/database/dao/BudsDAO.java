package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.Dao;
import androidx.room.coroutines.FlowUtil$createFlow$$inlined$map$1;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.ScanBudsEntity;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Dao
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b'\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/dao/BudsDAO;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class BudsDAO {
    public abstract Object A(BudsUsageEntity budsUsageEntity, Continuation continuation);

    public abstract Object B(FirmwareEntity firmwareEntity, Continuation continuation);

    public abstract Object C(ScanBudsEntity scanBudsEntity, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:38:0x0092 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Object obj, ContinuationImpl continuationImpl) {
        BudsDAO$delete$1 budsDAO$delete$1;
        String publicAddress;
        if (continuationImpl instanceof BudsDAO$delete$1) {
            budsDAO$delete$1 = (BudsDAO$delete$1) continuationImpl;
            int i = budsDAO$delete$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsDAO$delete$1.l = i - Integer.MIN_VALUE;
            } else {
                budsDAO$delete$1 = new BudsDAO$delete$1(this, continuationImpl);
            }
        } else {
            budsDAO$delete$1 = new BudsDAO$delete$1(this, continuationImpl);
        }
        Object obj2 = budsDAO$delete$1.j;
        Object obj3 = CoroutineSingletons.f;
        int i2 = budsDAO$delete$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(obj2);
            if (!(obj instanceof ScanBudsEntity)) {
                if (obj instanceof BudsMetricsEntity) {
                    budsDAO$delete$1.i = null;
                    budsDAO$delete$1.l = 4;
                    if (d((BudsMetricsEntity) obj, budsDAO$delete$1) == obj3) {
                    }
                }
                return unit;
            }
            budsDAO$delete$1.i = obj;
            budsDAO$delete$1.l = 1;
            if (f((ScanBudsEntity) obj, budsDAO$delete$1) != obj3) {
            }
            return obj3;
        }
        if (i2 == 1) {
            obj = budsDAO$delete$1.i;
            ResultKt.b(obj2);
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    ResultKt.b(obj2);
                    return unit;
                }
                if (i2 == 4) {
                    ResultKt.b(obj2);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            obj = budsDAO$delete$1.i;
            ResultKt.b(obj2);
        }
        publicAddress = ((ScanBudsEntity) obj).getPublicAddress();
        budsDAO$delete$1.i = null;
        budsDAO$delete$1.l = 3;
        if (e(publicAddress, budsDAO$delete$1) != obj3) {
            return obj3;
        }
        return unit;
        String publicAddress2 = ((ScanBudsEntity) obj).getPublicAddress();
        budsDAO$delete$1.i = obj;
        budsDAO$delete$1.l = 2;
        if (c(publicAddress2, budsDAO$delete$1) != obj3) {
            publicAddress = ((ScanBudsEntity) obj).getPublicAddress();
            budsDAO$delete$1.i = null;
            budsDAO$delete$1.l = 3;
            if (e(publicAddress, budsDAO$delete$1) != obj3) {
                return unit;
            }
        }
        return obj3;
    }

    public abstract Object b(Continuation continuation);

    public abstract Object c(String str, ContinuationImpl continuationImpl);

    public abstract Object d(BudsMetricsEntity budsMetricsEntity, Continuation continuation);

    public abstract Object e(String str, Continuation continuation);

    public abstract Object f(ScanBudsEntity scanBudsEntity, Continuation continuation);

    public abstract Object g(Continuation continuation);

    public abstract FlowUtil$createFlow$$inlined$map$1 h();

    public abstract Object i(Continuation continuation);

    public abstract Object j(ContinuationImpl continuationImpl);

    public abstract FlowUtil$createFlow$$inlined$map$1 k();

    public abstract Object l(String str, Continuation continuation);

    public abstract FlowUtil$createFlow$$inlined$map$1 m(String str);

    public abstract Object n(String str, SuspendLambda suspendLambda);

    public abstract Object o(String str, ContinuationImpl continuationImpl);

    public abstract Object p(String str, ContinuationImpl continuationImpl);

    public abstract Object q(String str, ContinuationImpl continuationImpl);

    public abstract Object r(String str, String str2, Continuation continuation);

    public abstract Object s(String str, int i, Continuation continuation);

    public abstract Object t(String str, String str2, Continuation continuation);

    public abstract Object u(String str, int i, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:50:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:51:0x00c1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object v(Object obj, ContinuationImpl continuationImpl) {
        BudsDAO$upsert$1 budsDAO$upsert$1;
        if (continuationImpl instanceof BudsDAO$upsert$1) {
            budsDAO$upsert$1 = (BudsDAO$upsert$1) continuationImpl;
            int i = budsDAO$upsert$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsDAO$upsert$1.l = i - Integer.MIN_VALUE;
            } else {
                budsDAO$upsert$1 = new BudsDAO$upsert$1(this, continuationImpl);
            }
        } else {
            budsDAO$upsert$1 = new BudsDAO$upsert$1(this, continuationImpl);
        }
        Object obj2 = budsDAO$upsert$1.j;
        Object obj3 = CoroutineSingletons.f;
        int i2 = budsDAO$upsert$1.l;
        Unit unit = Unit.a;
        switch (i2) {
            case 0:
                ResultKt.b(obj2);
                if (obj instanceof ScanBudsEntity) {
                    budsDAO$upsert$1.i = null;
                    budsDAO$upsert$1.l = 1;
                    if (C((ScanBudsEntity) obj, budsDAO$upsert$1) == obj3) {
                        return obj3;
                    }
                    return unit;
                }
                if (obj instanceof BudsEntity) {
                    BudsEntity budsEntity = (BudsEntity) obj;
                    String budsSerialFromHardwareInfo = budsEntity.getBudsSerialFromHardwareInfo();
                    if (StringsKt.B(budsSerialFromHardwareInfo)) {
                        budsSerialFromHardwareInfo = budsEntity.getBudsSerial();
                    }
                    budsEntity.setBudsSerial(budsSerialFromHardwareInfo);
                    budsDAO$upsert$1.i = obj;
                    budsDAO$upsert$1.l = 2;
                    if (w(budsEntity, budsDAO$upsert$1) != obj3) {
                        budsDAO$upsert$1.i = null;
                        budsDAO$upsert$1.l = 3;
                        if (z((BudsEntity) obj, budsDAO$upsert$1) != obj3) {
                            return unit;
                        }
                    }
                } else {
                    if (!(obj instanceof BudsMetricsEntity)) {
                        if (obj instanceof FirmwareEntity) {
                            budsDAO$upsert$1.i = obj;
                            budsDAO$upsert$1.l = 5;
                            if (B((FirmwareEntity) obj, budsDAO$upsert$1) != obj3) {
                                budsDAO$upsert$1.i = null;
                                budsDAO$upsert$1.l = 6;
                                if (x((FirmwareEntity) obj, budsDAO$upsert$1) == obj3) {
                                }
                            }
                        }
                        return unit;
                    }
                    budsDAO$upsert$1.i = null;
                    budsDAO$upsert$1.l = 4;
                    if (y((BudsMetricsEntity) obj, budsDAO$upsert$1) != obj3) {
                        return unit;
                    }
                }
                return obj3;
            case 1:
                ResultKt.b(obj2);
                return unit;
            case 2:
                obj = budsDAO$upsert$1.i;
                ResultKt.b(obj2);
                budsDAO$upsert$1.i = null;
                budsDAO$upsert$1.l = 3;
                if (z((BudsEntity) obj, budsDAO$upsert$1) != obj3) {
                    return obj3;
                }
                return unit;
            case 3:
                ResultKt.b(obj2);
                return unit;
            case 4:
                ResultKt.b(obj2);
                return unit;
            case 5:
                obj = budsDAO$upsert$1.i;
                ResultKt.b(obj2);
                budsDAO$upsert$1.i = null;
                budsDAO$upsert$1.l = 6;
                if (x((FirmwareEntity) obj, budsDAO$upsert$1) == obj3) {
                    return obj3;
                }
                return unit;
            case 6:
                ResultKt.b(obj2);
                return unit;
            default:
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    public abstract Object w(BudsEntity budsEntity, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object x(FirmwareEntity firmwareEntity, ContinuationImpl continuationImpl) {
        BudsDAO$upsertBudsEntityIfReq$1 budsDAO$upsertBudsEntityIfReq$1;
        if (continuationImpl instanceof BudsDAO$upsertBudsEntityIfReq$1) {
            budsDAO$upsertBudsEntityIfReq$1 = (BudsDAO$upsertBudsEntityIfReq$1) continuationImpl;
            int i = budsDAO$upsertBudsEntityIfReq$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                budsDAO$upsertBudsEntityIfReq$1.l = i - Integer.MIN_VALUE;
            } else {
                budsDAO$upsertBudsEntityIfReq$1 = new BudsDAO$upsertBudsEntityIfReq$1(this, continuationImpl);
            }
        } else {
            budsDAO$upsertBudsEntityIfReq$1 = new BudsDAO$upsertBudsEntityIfReq$1(this, continuationImpl);
        }
        Object objL = budsDAO$upsertBudsEntityIfReq$1.j;
        Object obj = CoroutineSingletons.f;
        int i2 = budsDAO$upsertBudsEntityIfReq$1.l;
        Unit unit = Unit.a;
        if (i2 == 0) {
            ResultKt.b(objL);
            String address = firmwareEntity.getAddress();
            budsDAO$upsertBudsEntityIfReq$1.i = firmwareEntity;
            budsDAO$upsertBudsEntityIfReq$1.l = 1;
            objL = l(address, budsDAO$upsertBudsEntityIfReq$1);
            if (objL != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ResultKt.b(objL);
                return unit;
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        firmwareEntity = budsDAO$upsertBudsEntityIfReq$1.i;
        ResultKt.b(objL);
        BudsEntity budsEntity = (BudsEntity) objL;
        if (budsEntity != null) {
            budsEntity.setFirmwareVersion(firmwareEntity.getCurrentVersionCode() + "|" + (firmwareEntity.getForceOTA() ? 1 : 0));
            budsDAO$upsertBudsEntityIfReq$1.i = null;
            budsDAO$upsertBudsEntityIfReq$1.l = 2;
            if (v(budsEntity, budsDAO$upsertBudsEntityIfReq$1) == obj) {
                return obj;
            }
        }
        return unit;
    }

    public abstract Object y(BudsMetricsEntity budsMetricsEntity, Continuation continuation);

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007a, code lost:
    
        if (v(r8, r0) == r1) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object z(com.motorola.buds.core.database.entities.BudsEntity r7, kotlin.coroutines.jvm.internal.ContinuationImpl r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.motorola.buds.core.database.dao.BudsDAO$upsertBudsMetricsIfReq$1
            if (r0 == 0) goto L13
            r0 = r8
            com.motorola.buds.core.database.dao.BudsDAO$upsertBudsMetricsIfReq$1 r0 = (com.motorola.buds.core.database.dao.BudsDAO$upsertBudsMetricsIfReq$1) r0
            int r1 = r0.l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.l = r1
            goto L18
        L13:
            com.motorola.buds.core.database.dao.BudsDAO$upsertBudsMetricsIfReq$1 r0 = new com.motorola.buds.core.database.dao.BudsDAO$upsertBudsMetricsIfReq$1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r0.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L37
            if (r2 == r5) goto L31
            if (r2 != r4) goto L2b
            kotlin.ResultKt.b(r8)
            goto L7d
        L2b:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r6)
            return r3
        L31:
            com.motorola.buds.core.database.entities.BudsEntity r7 = r0.i
            kotlin.ResultKt.b(r8)
            goto L49
        L37:
            kotlin.ResultKt.b(r8)
            java.lang.String r8 = r7.getBrEdrAddress()
            r0.i = r7
            r0.l = r5
            java.lang.Object r8 = r6.p(r8, r0)
            if (r8 != r1) goto L49
            goto L7c
        L49:
            com.motorola.buds.core.database.entities.BudsMetricsEntity r8 = (com.motorola.buds.core.database.entities.BudsMetricsEntity) r8
            if (r8 != 0) goto L58
            com.motorola.buds.core.database.entities.BudsMetricsEntity$Companion r8 = com.motorola.buds.core.database.entities.BudsMetricsEntity.INSTANCE
            r8.getClass()
            java.lang.String r8 = ""
            com.motorola.buds.core.database.entities.BudsMetricsEntity r8 = com.motorola.buds.core.database.entities.BudsMetricsEntity.Companion.a(r8)
        L58:
            java.lang.String r2 = r7.getBrEdrAddress()
            r8.setBrEdrAddress(r2)
            int r2 = r7.getCrystalTalkConfig()
            r5 = -1
            if (r2 == r5) goto L72
            int r7 = r7.getCrystalTalkConfig()
            java.lang.Integer r2 = new java.lang.Integer
            r2.<init>(r7)
            r8.setCrystalTalk(r2)
        L72:
            r0.i = r3
            r0.l = r4
            java.lang.Object r6 = r6.v(r8, r0)
            if (r6 != r1) goto L7d
        L7c:
            return r1
        L7d:
            kotlin.Unit r6 = kotlin.Unit.a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.database.dao.BudsDAO.z(com.motorola.buds.core.database.entities.BudsEntity, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
