package com.motorola.buds.core.database.entities;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;
import defpackage.e3;
import defpackage.l;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.Json;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000#\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0003\b\u009b\u0001\b\u0087\b\u0018\u0000 ¹\u00012\u00020\u0001:\u0002¹\u0001BÛ\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u0006\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0006\u0012\u0006\u0010\u0012\u001a\u00020\u0006\u0012\u0006\u0010\u0013\u001a\u00020\u0006\u0012\u0006\u0010\u0014\u001a\u00020\u0006\u0012\u0006\u0010\u0015\u001a\u00020\u0006\u0012\u0006\u0010\u0016\u001a\u00020\u0006\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\u0006\u0010\u0018\u001a\u00020\u0006\u0012\u0006\u0010\u0019\u001a\u00020\u0006\u0012\u0006\u0010\u001a\u001a\u00020\u0006\u0012\u0006\u0010\u001b\u001a\u00020\u0006\u0012\u0006\u0010\u001c\u001a\u00020\u0006\u0012\u0006\u0010\u001d\u001a\u00020\u0006\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020\u001f\u0012\u0006\u0010!\u001a\u00020\u0006\u0012\u0006\u0010\"\u001a\u00020\u0003\u0012\u0006\u0010#\u001a\u00020\u0003\u0012\u0006\u0010$\u001a\u00020\u0006\u0012\u0006\u0010%\u001a\u00020\u0006\u0012\u0006\u0010&\u001a\u00020\u0006\u0012\u0006\u0010'\u001a\u00020\u0003\u0012\b\b\u0002\u0010(\u001a\u00020\u0006\u0012\b\b\u0002\u0010)\u001a\u00020\u0006\u0012\b\b\u0002\u0010*\u001a\u00020\u0006\u0012\b\b\u0002\u0010+\u001a\u00020\u0006\u0012\b\b\u0002\u0010,\u001a\u00020\u0006\u0012\b\b\u0002\u0010-\u001a\u00020\u0006¢\u0006\u0004\b.\u0010/J\u0007\u0010\u008a\u0001\u001a\u00020\u0003J\n\u0010\u008b\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008c\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008d\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u008e\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u008f\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0090\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0091\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0092\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0093\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0094\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0095\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0096\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0097\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u0098\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u0099\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009a\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009b\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009c\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009d\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u009e\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010\u009f\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010 \u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¡\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¢\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010£\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¤\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¥\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010¦\u0001\u001a\u00020\u001fHÆ\u0003J\n\u0010§\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¨\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010©\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010ª\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010²\u0001\u001a\u00020\u0006HÆ\u0003J\n\u0010³\u0001\u001a\u00020\u0006HÆ\u0003J¤\u0003\u0010´\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u00062\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00062\b\b\u0002\u0010\u0012\u001a\u00020\u00062\b\b\u0002\u0010\u0013\u001a\u00020\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00062\b\b\u0002\u0010\u0016\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00032\b\b\u0002\u0010\u0018\u001a\u00020\u00062\b\b\u0002\u0010\u0019\u001a\u00020\u00062\b\b\u0002\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u001b\u001a\u00020\u00062\b\b\u0002\u0010\u001c\u001a\u00020\u00062\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u001f2\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u00062\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u00032\b\b\u0002\u0010$\u001a\u00020\u00062\b\b\u0002\u0010%\u001a\u00020\u00062\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u00032\b\b\u0002\u0010(\u001a\u00020\u00062\b\b\u0002\u0010)\u001a\u00020\u00062\b\b\u0002\u0010*\u001a\u00020\u00062\b\b\u0002\u0010+\u001a\u00020\u00062\b\b\u0002\u0010,\u001a\u00020\u00062\b\b\u0002\u0010-\u001a\u00020\u0006HÆ\u0001J\u0016\u0010µ\u0001\u001a\u00020\u001f2\t\u0010¶\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010·\u0001\u001a\u00020\u0006HÖ\u0081\u0004J\u000b\u0010¸\u0001\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00101\"\u0004\b5\u00103R\u001e\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010\u0007\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u00101\"\u0004\b;\u00103R\u001e\u0010\b\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u00101\"\u0004\b=\u00103R\u001e\u0010\t\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00107\"\u0004\b?\u00109R\u001e\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u00107\"\u0004\bA\u00109R\u001e\u0010\u000b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u00107\"\u0004\bC\u00109R\u001e\u0010\f\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u00107\"\u0004\bE\u00109R\u001e\u0010\r\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u00101\"\u0004\bG\u00103R\u001e\u0010\u000e\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u00101\"\u0004\bI\u00103R\u001e\u0010\u000f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u00101\"\u0004\bK\u00103R\u001e\u0010\u0010\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u00101\"\u0004\bM\u00103R\u001e\u0010\u0011\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00107\"\u0004\bO\u00109R\u001e\u0010\u0012\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u00107\"\u0004\bQ\u00109R\u001e\u0010\u0013\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u00107\"\u0004\bS\u00109R\u001e\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u00107\"\u0004\bU\u00109R\u001e\u0010\u0015\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bV\u00107\"\u0004\bW\u00109R\u001e\u0010\u0016\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bX\u00107\"\u0004\bY\u00109R\u001e\u0010\u0017\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u00101\"\u0004\b[\u00103R\u001e\u0010\u0018\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\\\u00107\"\u0004\b]\u00109R\u001e\u0010\u0019\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b^\u00107\"\u0004\b_\u00109R\u001e\u0010\u001a\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u00107\"\u0004\ba\u00109R\u001e\u0010\u001b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u00107\"\u0004\bc\u00109R\u001e\u0010\u001c\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u00107\"\u0004\be\u00109R\u001e\u0010\u001d\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u00107\"\u0004\bg\u00109R\u001e\u0010\u001e\u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\u001e\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010i\"\u0004\bm\u0010kR\u001e\u0010!\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u00107\"\u0004\bo\u00109R\u001e\u0010\"\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u00101\"\u0004\bq\u00103R\u001e\u0010#\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u00101\"\u0004\bs\u00103R\u001e\u0010$\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u00107\"\u0004\bu\u00109R\u001e\u0010%\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u00107\"\u0004\bw\u00109R\u001e\u0010&\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u00107\"\u0004\by\u00109R\u001e\u0010'\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u00101\"\u0004\b{\u00103R\u001e\u0010(\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u00107\"\u0004\b}\u00109R\u001e\u0010)\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u00107\"\u0004\b\u007f\u00109R \u0010*\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u00107\"\u0005\b\u0081\u0001\u00109R \u0010+\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u00107\"\u0005\b\u0083\u0001\u00109R \u0010,\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u00107\"\u0005\b\u0085\u0001\u00109R \u0010-\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u00107\"\u0005\b\u0087\u0001\u00109R\u0013\u0010\u0088\u0001\u001a\u00020\u00038F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u00101¨\u0006º\u0001"}, d2 = {"Lcom/motorola/buds/core/database/entities/BudsEntity;", "", "brEdrAddress", "", "bleAddress", "primaryBud", "", "modelId", "personalizedName", "adaptionStatus", "adaptionSchemeStatus", "ancMode", "ancType", "hardwareInfo", "batteryInfo", "equaliserConfig", "equaliserCustom", "inEarConfig", "hiRes", "gamingMode", "leAudio", "dualConnection", "volumeBoost", "colourCode", "crystalTalkConfig", "autoVolume", "bassEnhancement", "caseRecording", "sideToSide", "upAndDown", "sideToSideToggle", "", "upAndDownToggle", "channelId", "firmwareVersion", "budsSerial", "audioSharing", "liveTranslation", "soundRecognition", "deviceUuid", "setCmp", "convAware", "boostVoice", "maxVolProt", "leakComp", "onbStep", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;IIIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIIIILjava/lang/String;IIIIIIZZILjava/lang/String;Ljava/lang/String;IIILjava/lang/String;IIIIII)V", "getBrEdrAddress", "()Ljava/lang/String;", "setBrEdrAddress", "(Ljava/lang/String;)V", "getBleAddress", "setBleAddress", "getPrimaryBud", "()I", "setPrimaryBud", "(I)V", "getModelId", "setModelId", "getPersonalizedName", "setPersonalizedName", "getAdaptionStatus", "setAdaptionStatus", "getAdaptionSchemeStatus", "setAdaptionSchemeStatus", "getAncMode", "setAncMode", "getAncType", "setAncType", "getHardwareInfo", "setHardwareInfo", "getBatteryInfo", "setBatteryInfo", "getEqualiserConfig", "setEqualiserConfig", "getEqualiserCustom", "setEqualiserCustom", "getInEarConfig", "setInEarConfig", "getHiRes", "setHiRes", "getGamingMode", "setGamingMode", "getLeAudio", "setLeAudio", "getDualConnection", "setDualConnection", "getVolumeBoost", "setVolumeBoost", "getColourCode", "setColourCode", "getCrystalTalkConfig", "setCrystalTalkConfig", "getAutoVolume", "setAutoVolume", "getBassEnhancement", "setBassEnhancement", "getCaseRecording", "setCaseRecording", "getSideToSide", "setSideToSide", "getUpAndDown", "setUpAndDown", "getSideToSideToggle", "()Z", "setSideToSideToggle", "(Z)V", "getUpAndDownToggle", "setUpAndDownToggle", "getChannelId", "setChannelId", "getFirmwareVersion", "setFirmwareVersion", "getBudsSerial", "setBudsSerial", "getAudioSharing", "setAudioSharing", "getLiveTranslation", "setLiveTranslation", "getSoundRecognition", "setSoundRecognition", "getDeviceUuid", "setDeviceUuid", "getSetCmp", "setSetCmp", "getConvAware", "setConvAware", "getBoostVoice", "setBoostVoice", "getMaxVolProt", "setMaxVolProt", "getLeakComp", "setLeakComp", "getOnbStep", "setOnbStep", "deviceName", "getDeviceName", "getBudsSerialFromHardwareInfo", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "copy", "equals", "other", "hashCode", "toString", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final /* data */ class BudsEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @ColumnInfo
    private int adaptionSchemeStatus;

    @ColumnInfo
    private int adaptionStatus;

    @ColumnInfo
    private int ancMode;

    @ColumnInfo
    private int ancType;

    @ColumnInfo
    private int audioSharing;

    @ColumnInfo
    private int autoVolume;

    @ColumnInfo
    private int bassEnhancement;

    @ColumnInfo
    @NotNull
    private String batteryInfo;

    @ColumnInfo
    @NotNull
    private String bleAddress;

    @ColumnInfo
    private int boostVoice;

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private String brEdrAddress;

    @ColumnInfo
    @NotNull
    private String budsSerial;

    @ColumnInfo
    private int caseRecording;

    @ColumnInfo
    private int channelId;

    @ColumnInfo
    @NotNull
    private String colourCode;

    @ColumnInfo
    private int convAware;

    @ColumnInfo
    private int crystalTalkConfig;

    @ColumnInfo
    @NotNull
    private String deviceUuid;

    @ColumnInfo
    private int dualConnection;

    @ColumnInfo
    @NotNull
    private String equaliserConfig;

    @ColumnInfo
    @NotNull
    private String equaliserCustom;

    @ColumnInfo
    @NotNull
    private String firmwareVersion;

    @ColumnInfo
    private int gamingMode;

    @ColumnInfo
    @NotNull
    private String hardwareInfo;

    @ColumnInfo
    private int hiRes;

    @ColumnInfo
    private int inEarConfig;

    @ColumnInfo
    private int leAudio;

    @ColumnInfo
    private int leakComp;

    @ColumnInfo
    private int liveTranslation;

    @ColumnInfo
    private int maxVolProt;

    @ColumnInfo
    @NotNull
    private String modelId;

    @ColumnInfo
    private int onbStep;

    @ColumnInfo
    @NotNull
    private String personalizedName;

    @ColumnInfo
    private int primaryBud;

    @ColumnInfo
    private int setCmp;

    @ColumnInfo
    private int sideToSide;

    @ColumnInfo
    private boolean sideToSideToggle;

    @ColumnInfo
    private int soundRecognition;

    @ColumnInfo
    private int upAndDown;

    @ColumnInfo
    private boolean upAndDownToggle;

    @ColumnInfo
    private int volumeBoost;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/entities/BudsEntity$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static BudsEntity a() {
            return new BudsEntity("", "", -1, "", "", -1, -1, -1, -1, "", "", "", "", -1, -1, -1, -1, -1, -1, "", -1, -1, -1, -1, 6, 5, false, false, -1, "", "", -1, -1, -1, "", -1, -1, -1, -1, -1, -1);
        }
    }

    public BudsEntity(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @NotNull String str4, int i2, int i3, int i4, int i5, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, int i6, int i7, int i8, int i9, int i10, int i11, @NotNull String str9, int i12, int i13, int i14, int i15, int i16, int i17, boolean z, boolean z2, int i18, @NotNull String str10, @NotNull String str11, int i19, int i20, int i21, @NotNull String str12, int i22, int i23, int i24, int i25, int i26, int i27) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        str5.getClass();
        str6.getClass();
        str7.getClass();
        str8.getClass();
        str9.getClass();
        str10.getClass();
        str11.getClass();
        str12.getClass();
        this.brEdrAddress = str;
        this.bleAddress = str2;
        this.primaryBud = i;
        this.modelId = str3;
        this.personalizedName = str4;
        this.adaptionStatus = i2;
        this.adaptionSchemeStatus = i3;
        this.ancMode = i4;
        this.ancType = i5;
        this.hardwareInfo = str5;
        this.batteryInfo = str6;
        this.equaliserConfig = str7;
        this.equaliserCustom = str8;
        this.inEarConfig = i6;
        this.hiRes = i7;
        this.gamingMode = i8;
        this.leAudio = i9;
        this.dualConnection = i10;
        this.volumeBoost = i11;
        this.colourCode = str9;
        this.crystalTalkConfig = i12;
        this.autoVolume = i13;
        this.bassEnhancement = i14;
        this.caseRecording = i15;
        this.sideToSide = i16;
        this.upAndDown = i17;
        this.sideToSideToggle = z;
        this.upAndDownToggle = z2;
        this.channelId = i18;
        this.firmwareVersion = str10;
        this.budsSerial = str11;
        this.audioSharing = i19;
        this.liveTranslation = i20;
        this.soundRecognition = i21;
        this.deviceUuid = str12;
        this.setCmp = i22;
        this.convAware = i23;
        this.boostVoice = i24;
        this.maxVolProt = i25;
        this.leakComp = i26;
        this.onbStep = i27;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getHardwareInfo() {
        return this.hardwareInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getBatteryInfo() {
        return this.batteryInfo;
    }

    @NotNull
    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getEqualiserConfig() {
        return this.equaliserConfig;
    }

    @NotNull
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getEqualiserCustom() {
        return this.equaliserCustom;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final int getInEarConfig() {
        return this.inEarConfig;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final int getHiRes() {
        return this.hiRes;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final int getGamingMode() {
        return this.gamingMode;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final int getLeAudio() {
        return this.leAudio;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getDualConnection() {
        return this.dualConnection;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getVolumeBoost() {
        return this.volumeBoost;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBleAddress() {
        return this.bleAddress;
    }

    @NotNull
    /* JADX INFO: renamed from: component20, reason: from getter */
    public final String getColourCode() {
        return this.colourCode;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getCrystalTalkConfig() {
        return this.crystalTalkConfig;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getAutoVolume() {
        return this.autoVolume;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getBassEnhancement() {
        return this.bassEnhancement;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getCaseRecording() {
        return this.caseRecording;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getSideToSide() {
        return this.sideToSide;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getUpAndDown() {
        return this.upAndDown;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final boolean getSideToSideToggle() {
        return this.sideToSideToggle;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final boolean getUpAndDownToggle() {
        return this.upAndDownToggle;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getPrimaryBud() {
        return this.primaryBud;
    }

    @NotNull
    /* JADX INFO: renamed from: component30, reason: from getter */
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    @NotNull
    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getBudsSerial() {
        return this.budsSerial;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getAudioSharing() {
        return this.audioSharing;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getLiveTranslation() {
        return this.liveTranslation;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getSoundRecognition() {
        return this.soundRecognition;
    }

    @NotNull
    /* JADX INFO: renamed from: component35, reason: from getter */
    public final String getDeviceUuid() {
        return this.deviceUuid;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final int getSetCmp() {
        return this.setCmp;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getConvAware() {
        return this.convAware;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final int getBoostVoice() {
        return this.boostVoice;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final int getMaxVolProt() {
        return this.maxVolProt;
    }

    @NotNull
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getModelId() {
        return this.modelId;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getLeakComp() {
        return this.leakComp;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final int getOnbStep() {
        return this.onbStep;
    }

    @NotNull
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getPersonalizedName() {
        return this.personalizedName;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getAdaptionStatus() {
        return this.adaptionStatus;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getAdaptionSchemeStatus() {
        return this.adaptionSchemeStatus;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getAncMode() {
        return this.ancMode;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getAncType() {
        return this.ancType;
    }

    @NotNull
    public final BudsEntity copy(@NotNull String brEdrAddress, @NotNull String bleAddress, int primaryBud, @NotNull String modelId, @NotNull String personalizedName, int adaptionStatus, int adaptionSchemeStatus, int ancMode, int ancType, @NotNull String hardwareInfo, @NotNull String batteryInfo, @NotNull String equaliserConfig, @NotNull String equaliserCustom, int inEarConfig, int hiRes, int gamingMode, int leAudio, int dualConnection, int volumeBoost, @NotNull String colourCode, int crystalTalkConfig, int autoVolume, int bassEnhancement, int caseRecording, int sideToSide, int upAndDown, boolean sideToSideToggle, boolean upAndDownToggle, int channelId, @NotNull String firmwareVersion, @NotNull String budsSerial, int audioSharing, int liveTranslation, int soundRecognition, @NotNull String deviceUuid, int setCmp, int convAware, int boostVoice, int maxVolProt, int leakComp, int onbStep) {
        brEdrAddress.getClass();
        bleAddress.getClass();
        modelId.getClass();
        personalizedName.getClass();
        hardwareInfo.getClass();
        batteryInfo.getClass();
        equaliserConfig.getClass();
        equaliserCustom.getClass();
        colourCode.getClass();
        firmwareVersion.getClass();
        budsSerial.getClass();
        deviceUuid.getClass();
        return new BudsEntity(brEdrAddress, bleAddress, primaryBud, modelId, personalizedName, adaptionStatus, adaptionSchemeStatus, ancMode, ancType, hardwareInfo, batteryInfo, equaliserConfig, equaliserCustom, inEarConfig, hiRes, gamingMode, leAudio, dualConnection, volumeBoost, colourCode, crystalTalkConfig, autoVolume, bassEnhancement, caseRecording, sideToSide, upAndDown, sideToSideToggle, upAndDownToggle, channelId, firmwareVersion, budsSerial, audioSharing, liveTranslation, soundRecognition, deviceUuid, setCmp, convAware, boostVoice, maxVolProt, leakComp, onbStep);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudsEntity)) {
            return false;
        }
        BudsEntity budsEntity = (BudsEntity) other;
        return Intrinsics.a(this.brEdrAddress, budsEntity.brEdrAddress) && Intrinsics.a(this.bleAddress, budsEntity.bleAddress) && this.primaryBud == budsEntity.primaryBud && Intrinsics.a(this.modelId, budsEntity.modelId) && Intrinsics.a(this.personalizedName, budsEntity.personalizedName) && this.adaptionStatus == budsEntity.adaptionStatus && this.adaptionSchemeStatus == budsEntity.adaptionSchemeStatus && this.ancMode == budsEntity.ancMode && this.ancType == budsEntity.ancType && Intrinsics.a(this.hardwareInfo, budsEntity.hardwareInfo) && Intrinsics.a(this.batteryInfo, budsEntity.batteryInfo) && Intrinsics.a(this.equaliserConfig, budsEntity.equaliserConfig) && Intrinsics.a(this.equaliserCustom, budsEntity.equaliserCustom) && this.inEarConfig == budsEntity.inEarConfig && this.hiRes == budsEntity.hiRes && this.gamingMode == budsEntity.gamingMode && this.leAudio == budsEntity.leAudio && this.dualConnection == budsEntity.dualConnection && this.volumeBoost == budsEntity.volumeBoost && Intrinsics.a(this.colourCode, budsEntity.colourCode) && this.crystalTalkConfig == budsEntity.crystalTalkConfig && this.autoVolume == budsEntity.autoVolume && this.bassEnhancement == budsEntity.bassEnhancement && this.caseRecording == budsEntity.caseRecording && this.sideToSide == budsEntity.sideToSide && this.upAndDown == budsEntity.upAndDown && this.sideToSideToggle == budsEntity.sideToSideToggle && this.upAndDownToggle == budsEntity.upAndDownToggle && this.channelId == budsEntity.channelId && Intrinsics.a(this.firmwareVersion, budsEntity.firmwareVersion) && Intrinsics.a(this.budsSerial, budsEntity.budsSerial) && this.audioSharing == budsEntity.audioSharing && this.liveTranslation == budsEntity.liveTranslation && this.soundRecognition == budsEntity.soundRecognition && Intrinsics.a(this.deviceUuid, budsEntity.deviceUuid) && this.setCmp == budsEntity.setCmp && this.convAware == budsEntity.convAware && this.boostVoice == budsEntity.boostVoice && this.maxVolProt == budsEntity.maxVolProt && this.leakComp == budsEntity.leakComp && this.onbStep == budsEntity.onbStep;
    }

    public final int getAdaptionSchemeStatus() {
        return this.adaptionSchemeStatus;
    }

    public final int getAdaptionStatus() {
        return this.adaptionStatus;
    }

    public final int getAncMode() {
        return this.ancMode;
    }

    public final int getAncType() {
        return this.ancType;
    }

    public final int getAudioSharing() {
        return this.audioSharing;
    }

    public final int getAutoVolume() {
        return this.autoVolume;
    }

    public final int getBassEnhancement() {
        return this.bassEnhancement;
    }

    @NotNull
    public final String getBatteryInfo() {
        return this.batteryInfo;
    }

    @NotNull
    public final String getBleAddress() {
        return this.bleAddress;
    }

    public final int getBoostVoice() {
        return this.boostVoice;
    }

    @NotNull
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    @NotNull
    public final String getBudsSerial() {
        return this.budsSerial;
    }

    @NotNull
    public final String getBudsSerialFromHardwareInfo() {
        try {
            Json.Default r1 = Json.d;
            String str = this.hardwareInfo;
            r1.getClass();
            HardwareDetails hardwareDetails = (HardwareDetails) r1.a(HardwareDetails.INSTANCE.serializer(), str);
            String leftSerialNum = hardwareDetails.getLeftSerialNum();
            String rightSerialNum = hardwareDetails.getRightSerialNum();
            if (leftSerialNum != null && !StringsKt.B(leftSerialNum) && rightSerialNum != null && !StringsKt.B(rightSerialNum)) {
                return leftSerialNum + "|" + rightSerialNum;
            }
            if (leftSerialNum != null) {
                if (StringsKt.B(leftSerialNum)) {
                    leftSerialNum = null;
                }
                if (leftSerialNum != null) {
                    return leftSerialNum;
                }
            }
            return rightSerialNum == null ? "" : rightSerialNum;
        } catch (Exception unused) {
            return "";
        }
    }

    public final int getCaseRecording() {
        return this.caseRecording;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    @NotNull
    public final String getColourCode() {
        return this.colourCode;
    }

    public final int getConvAware() {
        return this.convAware;
    }

    public final int getCrystalTalkConfig() {
        return this.crystalTalkConfig;
    }

    @NotNull
    public final String getDeviceName() {
        return this.personalizedName;
    }

    @NotNull
    public final String getDeviceUuid() {
        return this.deviceUuid;
    }

    public final int getDualConnection() {
        return this.dualConnection;
    }

    @NotNull
    public final String getEqualiserConfig() {
        return this.equaliserConfig;
    }

    @NotNull
    public final String getEqualiserCustom() {
        return this.equaliserCustom;
    }

    @NotNull
    public final String getFirmwareVersion() {
        return this.firmwareVersion;
    }

    public final int getGamingMode() {
        return this.gamingMode;
    }

    @NotNull
    public final String getHardwareInfo() {
        return this.hardwareInfo;
    }

    public final int getHiRes() {
        return this.hiRes;
    }

    public final int getInEarConfig() {
        return this.inEarConfig;
    }

    public final int getLeAudio() {
        return this.leAudio;
    }

    public final int getLeakComp() {
        return this.leakComp;
    }

    public final int getLiveTranslation() {
        return this.liveTranslation;
    }

    public final int getMaxVolProt() {
        return this.maxVolProt;
    }

    @NotNull
    public final String getModelId() {
        return this.modelId;
    }

    public final int getOnbStep() {
        return this.onbStep;
    }

    @NotNull
    public final String getPersonalizedName() {
        return this.personalizedName;
    }

    public final int getPrimaryBud() {
        return this.primaryBud;
    }

    public final int getSetCmp() {
        return this.setCmp;
    }

    public final int getSideToSide() {
        return this.sideToSide;
    }

    public final boolean getSideToSideToggle() {
        return this.sideToSideToggle;
    }

    public final int getSoundRecognition() {
        return this.soundRecognition;
    }

    public final int getUpAndDown() {
        return this.upAndDown;
    }

    public final boolean getUpAndDownToggle() {
        return this.upAndDownToggle;
    }

    public final int getVolumeBoost() {
        return this.volumeBoost;
    }

    public int hashCode() {
        return Integer.hashCode(this.onbStep) + l.a(this.leakComp, l.a(this.maxVolProt, l.a(this.boostVoice, l.a(this.convAware, l.a(this.setCmp, l.e(this.deviceUuid, l.a(this.soundRecognition, l.a(this.liveTranslation, l.a(this.audioSharing, l.e(this.budsSerial, l.e(this.firmwareVersion, l.a(this.channelId, l.c(l.c(l.a(this.upAndDown, l.a(this.sideToSide, l.a(this.caseRecording, l.a(this.bassEnhancement, l.a(this.autoVolume, l.a(this.crystalTalkConfig, l.e(this.colourCode, l.a(this.volumeBoost, l.a(this.dualConnection, l.a(this.leAudio, l.a(this.gamingMode, l.a(this.hiRes, l.a(this.inEarConfig, l.e(this.equaliserCustom, l.e(this.equaliserConfig, l.e(this.batteryInfo, l.e(this.hardwareInfo, l.a(this.ancType, l.a(this.ancMode, l.a(this.adaptionSchemeStatus, l.a(this.adaptionStatus, l.e(this.personalizedName, l.e(this.modelId, l.a(this.primaryBud, l.e(this.bleAddress, this.brEdrAddress.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.sideToSideToggle), 31, this.upAndDownToggle), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAdaptionSchemeStatus(int i) {
        this.adaptionSchemeStatus = i;
    }

    public final void setAdaptionStatus(int i) {
        this.adaptionStatus = i;
    }

    public final void setAncMode(int i) {
        this.ancMode = i;
    }

    public final void setAncType(int i) {
        this.ancType = i;
    }

    public final void setAudioSharing(int i) {
        this.audioSharing = i;
    }

    public final void setAutoVolume(int i) {
        this.autoVolume = i;
    }

    public final void setBassEnhancement(int i) {
        this.bassEnhancement = i;
    }

    public final void setBatteryInfo(@NotNull String str) {
        str.getClass();
        this.batteryInfo = str;
    }

    public final void setBleAddress(@NotNull String str) {
        str.getClass();
        this.bleAddress = str;
    }

    public final void setBoostVoice(int i) {
        this.boostVoice = i;
    }

    public final void setBrEdrAddress(@NotNull String str) {
        str.getClass();
        this.brEdrAddress = str;
    }

    public final void setBudsSerial(@NotNull String str) {
        str.getClass();
        this.budsSerial = str;
    }

    public final void setCaseRecording(int i) {
        this.caseRecording = i;
    }

    public final void setChannelId(int i) {
        this.channelId = i;
    }

    public final void setColourCode(@NotNull String str) {
        str.getClass();
        this.colourCode = str;
    }

    public final void setConvAware(int i) {
        this.convAware = i;
    }

    public final void setCrystalTalkConfig(int i) {
        this.crystalTalkConfig = i;
    }

    public final void setDeviceUuid(@NotNull String str) {
        str.getClass();
        this.deviceUuid = str;
    }

    public final void setDualConnection(int i) {
        this.dualConnection = i;
    }

    public final void setEqualiserConfig(@NotNull String str) {
        str.getClass();
        this.equaliserConfig = str;
    }

    public final void setEqualiserCustom(@NotNull String str) {
        str.getClass();
        this.equaliserCustom = str;
    }

    public final void setFirmwareVersion(@NotNull String str) {
        str.getClass();
        this.firmwareVersion = str;
    }

    public final void setGamingMode(int i) {
        this.gamingMode = i;
    }

    public final void setHardwareInfo(@NotNull String str) {
        str.getClass();
        this.hardwareInfo = str;
    }

    public final void setHiRes(int i) {
        this.hiRes = i;
    }

    public final void setInEarConfig(int i) {
        this.inEarConfig = i;
    }

    public final void setLeAudio(int i) {
        this.leAudio = i;
    }

    public final void setLeakComp(int i) {
        this.leakComp = i;
    }

    public final void setLiveTranslation(int i) {
        this.liveTranslation = i;
    }

    public final void setMaxVolProt(int i) {
        this.maxVolProt = i;
    }

    public final void setModelId(@NotNull String str) {
        str.getClass();
        this.modelId = str;
    }

    public final void setOnbStep(int i) {
        this.onbStep = i;
    }

    public final void setPersonalizedName(@NotNull String str) {
        str.getClass();
        this.personalizedName = str;
    }

    public final void setPrimaryBud(int i) {
        this.primaryBud = i;
    }

    public final void setSetCmp(int i) {
        this.setCmp = i;
    }

    public final void setSideToSide(int i) {
        this.sideToSide = i;
    }

    public final void setSideToSideToggle(boolean z) {
        this.sideToSideToggle = z;
    }

    public final void setSoundRecognition(int i) {
        this.soundRecognition = i;
    }

    public final void setUpAndDown(int i) {
        this.upAndDown = i;
    }

    public final void setUpAndDownToggle(boolean z) {
        this.upAndDownToggle = z;
    }

    public final void setVolumeBoost(int i) {
        this.volumeBoost = i;
    }

    @NotNull
    public String toString() {
        String str = this.brEdrAddress;
        String str2 = this.bleAddress;
        int i = this.primaryBud;
        String str3 = this.modelId;
        String str4 = this.personalizedName;
        int i2 = this.adaptionStatus;
        int i3 = this.adaptionSchemeStatus;
        int i4 = this.ancMode;
        int i5 = this.ancType;
        String str5 = this.hardwareInfo;
        String str6 = this.batteryInfo;
        String str7 = this.equaliserConfig;
        String str8 = this.equaliserCustom;
        int i6 = this.inEarConfig;
        int i7 = this.hiRes;
        int i8 = this.gamingMode;
        int i9 = this.leAudio;
        int i10 = this.dualConnection;
        int i11 = this.volumeBoost;
        String str9 = this.colourCode;
        int i12 = this.crystalTalkConfig;
        int i13 = this.autoVolume;
        int i14 = this.bassEnhancement;
        int i15 = this.caseRecording;
        int i16 = this.sideToSide;
        int i17 = this.upAndDown;
        boolean z = this.sideToSideToggle;
        boolean z2 = this.upAndDownToggle;
        int i18 = this.channelId;
        String str10 = this.firmwareVersion;
        String str11 = this.budsSerial;
        int i19 = this.audioSharing;
        int i20 = this.liveTranslation;
        int i21 = this.soundRecognition;
        String str12 = this.deviceUuid;
        int i22 = this.setCmp;
        int i23 = this.convAware;
        int i24 = this.boostVoice;
        int i25 = this.maxVolProt;
        int i26 = this.leakComp;
        int i27 = this.onbStep;
        StringBuilder sbT = l.t("BudsEntity(brEdrAddress=", str, ", bleAddress=", str2, ", primaryBud=");
        sbT.append(i);
        sbT.append(", modelId=");
        sbT.append(str3);
        sbT.append(", personalizedName=");
        e3.B(sbT, str4, ", adaptionStatus=", i2, ", adaptionSchemeStatus=");
        wa.n(sbT, i3, ", ancMode=", i4, ", ancType=");
        sbT.append(i5);
        sbT.append(", hardwareInfo=");
        sbT.append(str5);
        sbT.append(", batteryInfo=");
        wa.o(sbT, str6, ", equaliserConfig=", str7, ", equaliserCustom=");
        e3.B(sbT, str8, ", inEarConfig=", i6, ", hiRes=");
        wa.n(sbT, i7, ", gamingMode=", i8, ", leAudio=");
        wa.n(sbT, i9, ", dualConnection=", i10, ", volumeBoost=");
        sbT.append(i11);
        sbT.append(", colourCode=");
        sbT.append(str9);
        sbT.append(", crystalTalkConfig=");
        wa.n(sbT, i12, ", autoVolume=", i13, ", bassEnhancement=");
        wa.n(sbT, i14, ", caseRecording=", i15, ", sideToSide=");
        wa.n(sbT, i16, ", upAndDown=", i17, ", sideToSideToggle=");
        e3.C(sbT, z, ", upAndDownToggle=", z2, ", channelId=");
        sbT.append(i18);
        sbT.append(", firmwareVersion=");
        sbT.append(str10);
        sbT.append(", budsSerial=");
        e3.B(sbT, str11, ", audioSharing=", i19, ", liveTranslation=");
        wa.n(sbT, i20, ", soundRecognition=", i21, ", deviceUuid=");
        e3.B(sbT, str12, ", setCmp=", i22, ", convAware=");
        wa.n(sbT, i23, ", boostVoice=", i24, ", maxVolProt=");
        wa.n(sbT, i25, ", leakComp=", i26, ", onbStep=");
        return wa.g(sbT, i27, ")");
    }

    public /* synthetic */ BudsEntity(String str, String str2, int i, String str3, String str4, int i2, int i3, int i4, int i5, String str5, String str6, String str7, String str8, int i6, int i7, int i8, int i9, int i10, int i11, String str9, int i12, int i13, int i14, int i15, int i16, int i17, boolean z, boolean z2, int i18, String str10, String str11, int i19, int i20, int i21, String str12, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, i, str3, str4, i2, i3, i4, i5, str5, str6, str7, str8, i6, i7, i8, i9, i10, i11, str9, i12, i13, i14, i15, i16, i17, z, z2, i18, str10, str11, i19, i20, i21, str12, (i29 & 8) != 0 ? -1 : i22, (i29 & 16) != 0 ? -1 : i23, (i29 & 32) != 0 ? -1 : i24, (i29 & 64) != 0 ? -1 : i25, (i29 & 128) != 0 ? -1 : i26, (i29 & 256) != 0 ? -1 : i27);
    }
}
