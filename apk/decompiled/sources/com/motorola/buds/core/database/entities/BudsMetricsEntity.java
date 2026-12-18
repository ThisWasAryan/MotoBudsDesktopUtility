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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Entity
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\by\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b:\b\u0087\b\u0018\u0000 â\u00012\u00020\u0001:\u0002â\u0001B«\u0003\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0005\u0012\b\b\u0002\u0010\f\u001a\u00020\u0005\u0012\b\b\u0002\u0010\r\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0005\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0015\u001a\u00020\u0005\u0012\u0006\u0010\u0016\u001a\u00020\u0005\u0012\u0006\u0010\u0017\u001a\u00020\u0005\u0012\u0006\u0010\u0018\u001a\u00020\u0005\u0012\u0006\u0010\u0019\u001a\u00020\u0005\u0012\u0006\u0010\u001a\u001a\u00020\u0005\u0012\u0006\u0010\u001b\u001a\u00020\u0005\u0012\u0006\u0010\u001c\u001a\u00020\u0005\u0012\u0006\u0010\u001d\u001a\u00020\u0005\u0012\u0006\u0010\u001e\u001a\u00020\u0005\u0012\u0006\u0010\u001f\u001a\u00020\u0005\u0012\u0006\u0010 \u001a\u00020\u0005\u0012\u0006\u0010!\u001a\u00020\u0005\u0012\u0006\u0010\"\u001a\u00020\u0005\u0012\u0006\u0010#\u001a\u00020\u0005\u0012\u0006\u0010$\u001a\u00020\u0005\u0012\u0006\u0010%\u001a\u00020\u0005\u0012\u0006\u0010&\u001a\u00020\u0005\u0012\u0006\u0010'\u001a\u00020\u0005\u0012\u0006\u0010(\u001a\u00020\u0005\u0012\u0006\u0010)\u001a\u00020\u0005\u0012\u0006\u0010*\u001a\u00020\u0005\u0012\u0006\u0010+\u001a\u00020\u0005\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020-\u0012\u0006\u0010/\u001a\u00020\u0005\u0012\u0006\u00100\u001a\u00020\u0005\u0012\u0006\u00101\u001a\u00020\u0005\u0012\u0006\u00102\u001a\u00020\u0005\u0012\u0006\u00103\u001a\u00020\u0005\u0012\u0006\u00104\u001a\u00020\u0005\u0012\u0006\u00105\u001a\u00020\u0005\u0012\u0006\u00106\u001a\u00020\u0003¢\u0006\u0004\b7\u00108J\u0012\u0010¦\u0001\u001a\u00030§\u00012\b\u0010¨\u0001\u001a\u00030©\u0001J\n\u0010ª\u0001\u001a\u00020\u0003HÆ\u0003J\n\u0010«\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¬\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010\u00ad\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010®\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¯\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010°\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010±\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010²\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010³\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010´\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010µ\u0001\u001a\u00020\u0005HÆ\u0003J\u0011\u0010¶\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010VJ\u0011\u0010·\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010VJ\u0011\u0010¸\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010VJ\u0011\u0010¹\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010VJ\u0011\u0010º\u0001\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010VJ\n\u0010»\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¼\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010½\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¾\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010¿\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010À\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Á\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Â\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ã\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ä\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Å\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Æ\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ç\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010È\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010É\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ê\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ë\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ì\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Í\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Î\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ï\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ð\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ñ\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ò\u0001\u001a\u00020-HÆ\u0003J\n\u0010Ó\u0001\u001a\u00020-HÆ\u0003J\n\u0010Ô\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Õ\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ö\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010×\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ø\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ù\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Ú\u0001\u001a\u00020\u0005HÆ\u0003J\n\u0010Û\u0001\u001a\u00020\u0003HÆ\u0003J\u008e\u0004\u0010Ü\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\u00052\b\b\u0002\u0010\f\u001a\u00020\u00052\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\b\b\u0002\u0010\u0019\u001a\u00020\u00052\b\b\u0002\u0010\u001a\u001a\u00020\u00052\b\b\u0002\u0010\u001b\u001a\u00020\u00052\b\b\u0002\u0010\u001c\u001a\u00020\u00052\b\b\u0002\u0010\u001d\u001a\u00020\u00052\b\b\u0002\u0010\u001e\u001a\u00020\u00052\b\b\u0002\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020\u00052\b\b\u0002\u0010!\u001a\u00020\u00052\b\b\u0002\u0010\"\u001a\u00020\u00052\b\b\u0002\u0010#\u001a\u00020\u00052\b\b\u0002\u0010$\u001a\u00020\u00052\b\b\u0002\u0010%\u001a\u00020\u00052\b\b\u0002\u0010&\u001a\u00020\u00052\b\b\u0002\u0010'\u001a\u00020\u00052\b\b\u0002\u0010(\u001a\u00020\u00052\b\b\u0002\u0010)\u001a\u00020\u00052\b\b\u0002\u0010*\u001a\u00020\u00052\b\b\u0002\u0010+\u001a\u00020\u00052\b\b\u0002\u0010,\u001a\u00020-2\b\b\u0002\u0010.\u001a\u00020-2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\u00052\b\b\u0002\u00101\u001a\u00020\u00052\b\b\u0002\u00102\u001a\u00020\u00052\b\b\u0002\u00103\u001a\u00020\u00052\b\b\u0002\u00104\u001a\u00020\u00052\b\b\u0002\u00105\u001a\u00020\u00052\b\b\u0002\u00106\u001a\u00020\u0003HÆ\u0001¢\u0006\u0003\u0010Ý\u0001J\u0016\u0010Þ\u0001\u001a\u00020-2\t\u0010ß\u0001\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\u000b\u0010à\u0001\u001a\u00020\u0005HÖ\u0081\u0004J\u000b\u0010á\u0001\u001a\u00020\u0003HÖ\u0081\u0004R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010>\"\u0004\bB\u0010@R\u001e\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bC\u0010>\"\u0004\bD\u0010@R\u001e\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010>\"\u0004\bF\u0010@R\u001e\u0010\t\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bG\u0010>\"\u0004\bH\u0010@R\u001e\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010>\"\u0004\bJ\u0010@R\u001e\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bK\u0010>\"\u0004\bL\u0010@R\u001e\u0010\f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bM\u0010>\"\u0004\bN\u0010@R\u001e\u0010\r\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010>\"\u0004\bP\u0010@R\u001e\u0010\u000e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010>\"\u0004\bR\u0010@R\u001e\u0010\u000f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bS\u0010>\"\u0004\bT\u0010@R\"\u0010\u0010\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010\u0011\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\bZ\u0010V\"\u0004\b[\u0010XR\"\u0010\u0012\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\b\\\u0010V\"\u0004\b]\u0010XR\"\u0010\u0013\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\b^\u0010V\"\u0004\b_\u0010XR\"\u0010\u0014\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010Y\u001a\u0004\b`\u0010V\"\u0004\ba\u0010XR\u001e\u0010\u0015\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bb\u0010>\"\u0004\bc\u0010@R\u001e\u0010\u0016\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bd\u0010>\"\u0004\be\u0010@R\u001e\u0010\u0017\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010>\"\u0004\bg\u0010@R\u001e\u0010\u0018\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bh\u0010>\"\u0004\bi\u0010@R\u001e\u0010\u0019\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bj\u0010>\"\u0004\bk\u0010@R\u001e\u0010\u001a\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010>\"\u0004\bm\u0010@R\u001e\u0010\u001b\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bn\u0010>\"\u0004\bo\u0010@R\u001e\u0010\u001c\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bp\u0010>\"\u0004\bq\u0010@R\u001e\u0010\u001d\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010>\"\u0004\bs\u0010@R\u001e\u0010\u001e\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bt\u0010>\"\u0004\bu\u0010@R\u001e\u0010\u001f\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bv\u0010>\"\u0004\bw\u0010@R\u001e\u0010 \u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bx\u0010>\"\u0004\by\u0010@R\u001e\u0010!\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bz\u0010>\"\u0004\b{\u0010@R\u001e\u0010\"\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b|\u0010>\"\u0004\b}\u0010@R\u001e\u0010#\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b~\u0010>\"\u0004\b\u007f\u0010@R \u0010$\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010>\"\u0005\b\u0081\u0001\u0010@R \u0010%\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0082\u0001\u0010>\"\u0005\b\u0083\u0001\u0010@R \u0010&\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0084\u0001\u0010>\"\u0005\b\u0085\u0001\u0010@R \u0010'\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0086\u0001\u0010>\"\u0005\b\u0087\u0001\u0010@R \u0010(\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0088\u0001\u0010>\"\u0005\b\u0089\u0001\u0010@R \u0010)\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008a\u0001\u0010>\"\u0005\b\u008b\u0001\u0010@R \u0010*\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008c\u0001\u0010>\"\u0005\b\u008d\u0001\u0010@R \u0010+\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u008e\u0001\u0010>\"\u0005\b\u008f\u0001\u0010@R\"\u0010,\u001a\u00020-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0000\u001a\u0006\b\u0094\u0001\u0010\u0091\u0001\"\u0006\b\u0095\u0001\u0010\u0093\u0001R \u0010/\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0096\u0001\u0010>\"\u0005\b\u0097\u0001\u0010@R \u00100\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u0098\u0001\u0010>\"\u0005\b\u0099\u0001\u0010@R \u00101\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009a\u0001\u0010>\"\u0005\b\u009b\u0001\u0010@R \u00102\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009c\u0001\u0010>\"\u0005\b\u009d\u0001\u0010@R \u00103\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b\u009e\u0001\u0010>\"\u0005\b\u009f\u0001\u0010@R \u00104\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b \u0001\u0010>\"\u0005\b¡\u0001\u0010@R \u00105\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¢\u0001\u0010>\"\u0005\b£\u0001\u0010@R \u00106\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0000\u001a\u0005\b¤\u0001\u0010:\"\u0005\b¥\u0001\u0010<¨\u0006ã\u0001"}, d2 = {"Lcom/motorola/buds/core/database/entities/BudsMetricsEntity;", "", "brEdrAddress", "", "leftDoubleTapAction", "", "rightDoubleTapAction", "leftTripleTapAction", "rightTripleTapAction", "leftLongTapAction", "rightLongTapAction", "fitTest", "ring", "tutorial", "homeWgtUses", "cliWgtUses", "spatialAudio", "spatialAudioSupport", "leAudioSupport", "crystalTalk", "crystalTalkSup", "leftSingleTapAction", "rightSingleTapAction", "leftDoubleTapCount", "rightDoubleTapCount", "leftTripleTapCount", "rightTripleTapCount", "leftLongTapCount", "rightLongTapCount", "leftSingleTapCount", "rightSingleTapCount", "caseRecordingCount", "dualConnectionUsage", "connectedDeviceType", "fmdDeeplinkCount", "inAppPairing", "oboePairingCount", "nodGestureCount", "shakeGestureCount", "musicPlayLeft", "musicPlayRight", "callPlayLeft", "callPlayRight", "channelId", "sideToSideToggle", "", "upAndDownToggle", "audioSharingHostCount", "audioSharingJoinCount", "liveTranslation", "soundRecognition", "ambientSnd", "sessCnt", "sessDur", "scrnView", "<init>", "(Ljava/lang/String;IIIIIIIIIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;IIIIIIIIIIIIIIIIIIIIIIIZZIIIIIIILjava/lang/String;)V", "getBrEdrAddress", "()Ljava/lang/String;", "setBrEdrAddress", "(Ljava/lang/String;)V", "getLeftDoubleTapAction", "()I", "setLeftDoubleTapAction", "(I)V", "getRightDoubleTapAction", "setRightDoubleTapAction", "getLeftTripleTapAction", "setLeftTripleTapAction", "getRightTripleTapAction", "setRightTripleTapAction", "getLeftLongTapAction", "setLeftLongTapAction", "getRightLongTapAction", "setRightLongTapAction", "getFitTest", "setFitTest", "getRing", "setRing", "getTutorial", "setTutorial", "getHomeWgtUses", "setHomeWgtUses", "getCliWgtUses", "setCliWgtUses", "getSpatialAudio", "()Ljava/lang/Integer;", "setSpatialAudio", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSpatialAudioSupport", "setSpatialAudioSupport", "getLeAudioSupport", "setLeAudioSupport", "getCrystalTalk", "setCrystalTalk", "getCrystalTalkSup", "setCrystalTalkSup", "getLeftSingleTapAction", "setLeftSingleTapAction", "getRightSingleTapAction", "setRightSingleTapAction", "getLeftDoubleTapCount", "setLeftDoubleTapCount", "getRightDoubleTapCount", "setRightDoubleTapCount", "getLeftTripleTapCount", "setLeftTripleTapCount", "getRightTripleTapCount", "setRightTripleTapCount", "getLeftLongTapCount", "setLeftLongTapCount", "getRightLongTapCount", "setRightLongTapCount", "getLeftSingleTapCount", "setLeftSingleTapCount", "getRightSingleTapCount", "setRightSingleTapCount", "getCaseRecordingCount", "setCaseRecordingCount", "getDualConnectionUsage", "setDualConnectionUsage", "getConnectedDeviceType", "setConnectedDeviceType", "getFmdDeeplinkCount", "setFmdDeeplinkCount", "getInAppPairing", "setInAppPairing", "getOboePairingCount", "setOboePairingCount", "getNodGestureCount", "setNodGestureCount", "getShakeGestureCount", "setShakeGestureCount", "getMusicPlayLeft", "setMusicPlayLeft", "getMusicPlayRight", "setMusicPlayRight", "getCallPlayLeft", "setCallPlayLeft", "getCallPlayRight", "setCallPlayRight", "getChannelId", "setChannelId", "getSideToSideToggle", "()Z", "setSideToSideToggle", "(Z)V", "getUpAndDownToggle", "setUpAndDownToggle", "getAudioSharingHostCount", "setAudioSharingHostCount", "getAudioSharingJoinCount", "setAudioSharingJoinCount", "getLiveTranslation", "setLiveTranslation", "getSoundRecognition", "setSoundRecognition", "getAmbientSnd", "setAmbientSnd", "getSessCnt", "setSessCnt", "getSessDur", "setSessDur", "getScrnView", "setScrnView", "updateFromBudsEntity", "", "budsEntity", "Lcom/motorola/buds/core/database/entities/BudsEntity;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "component35", "component36", "component37", "component38", "component39", "component40", "component41", "component42", "component43", "component44", "component45", "component46", "component47", "component48", "component49", "component50", "copy", "(Ljava/lang/String;IIIIIIIIIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;IIIIIIIIIIIIIIIIIIIIIIIZZIIIIIIILjava/lang/String;)Lcom/motorola/buds/core/database/entities/BudsMetricsEntity;", "equals", "other", "hashCode", "toString", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final /* data */ class BudsMetricsEntity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion();

    @ColumnInfo
    private int ambientSnd;

    @ColumnInfo
    private int audioSharingHostCount;

    @ColumnInfo
    private int audioSharingJoinCount;

    @PrimaryKey
    @ColumnInfo
    @NotNull
    private String brEdrAddress;

    @ColumnInfo
    private int callPlayLeft;

    @ColumnInfo
    private int callPlayRight;

    @ColumnInfo
    private int caseRecordingCount;

    @ColumnInfo
    private int channelId;

    @ColumnInfo
    private int cliWgtUses;

    @ColumnInfo
    private int connectedDeviceType;

    @ColumnInfo
    @Nullable
    private Integer crystalTalk;

    @ColumnInfo
    @Nullable
    private Integer crystalTalkSup;

    @ColumnInfo
    private int dualConnectionUsage;

    @ColumnInfo
    private int fitTest;

    @ColumnInfo
    private int fmdDeeplinkCount;

    @ColumnInfo
    private int homeWgtUses;

    @ColumnInfo
    private int inAppPairing;

    @ColumnInfo
    @Nullable
    private Integer leAudioSupport;

    @ColumnInfo
    private int leftDoubleTapAction;

    @ColumnInfo
    private int leftDoubleTapCount;

    @ColumnInfo
    private int leftLongTapAction;

    @ColumnInfo
    private int leftLongTapCount;

    @ColumnInfo
    private int leftSingleTapAction;

    @ColumnInfo
    private int leftSingleTapCount;

    @ColumnInfo
    private int leftTripleTapAction;

    @ColumnInfo
    private int leftTripleTapCount;

    @ColumnInfo
    private int liveTranslation;

    @ColumnInfo
    private int musicPlayLeft;

    @ColumnInfo
    private int musicPlayRight;

    @ColumnInfo
    private int nodGestureCount;

    @ColumnInfo
    private int oboePairingCount;

    @ColumnInfo
    private int rightDoubleTapAction;

    @ColumnInfo
    private int rightDoubleTapCount;

    @ColumnInfo
    private int rightLongTapAction;

    @ColumnInfo
    private int rightLongTapCount;

    @ColumnInfo
    private int rightSingleTapAction;

    @ColumnInfo
    private int rightSingleTapCount;

    @ColumnInfo
    private int rightTripleTapAction;

    @ColumnInfo
    private int rightTripleTapCount;

    @ColumnInfo
    private int ring;

    @ColumnInfo
    @NotNull
    private String scrnView;

    @ColumnInfo
    private int sessCnt;

    @ColumnInfo
    private int sessDur;

    @ColumnInfo
    private int shakeGestureCount;

    @ColumnInfo
    private boolean sideToSideToggle;

    @ColumnInfo
    private int soundRecognition;

    @ColumnInfo
    @Nullable
    private Integer spatialAudio;

    @ColumnInfo
    @Nullable
    private Integer spatialAudioSupport;

    @ColumnInfo
    private int tutorial;

    @ColumnInfo
    private boolean upAndDownToggle;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/entities/BudsMetricsEntity$Companion;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static BudsMetricsEntity a(String str) {
            str.getClass();
            return new BudsMetricsEntity(str, -1, -1, -1, -1, -1, -1, 0, 0, 0, 0, 0, -1, 0, 0, -1, -1, -1, -1, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1, 0, 0, 0, 0, 0, -1, -1, -1, -1, -1, false, false, -1, -1, -1, -1, -1, -1, -1, "");
        }
    }

    public BudsMetricsEntity(@NotNull String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, @Nullable Integer num, @Nullable Integer num2, @Nullable Integer num3, @Nullable Integer num4, @Nullable Integer num5, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, boolean z, boolean z2, int i35, int i36, int i37, int i38, int i39, int i40, int i41, @NotNull String str2) {
        str.getClass();
        str2.getClass();
        this.brEdrAddress = str;
        this.leftDoubleTapAction = i;
        this.rightDoubleTapAction = i2;
        this.leftTripleTapAction = i3;
        this.rightTripleTapAction = i4;
        this.leftLongTapAction = i5;
        this.rightLongTapAction = i6;
        this.fitTest = i7;
        this.ring = i8;
        this.tutorial = i9;
        this.homeWgtUses = i10;
        this.cliWgtUses = i11;
        this.spatialAudio = num;
        this.spatialAudioSupport = num2;
        this.leAudioSupport = num3;
        this.crystalTalk = num4;
        this.crystalTalkSup = num5;
        this.leftSingleTapAction = i12;
        this.rightSingleTapAction = i13;
        this.leftDoubleTapCount = i14;
        this.rightDoubleTapCount = i15;
        this.leftTripleTapCount = i16;
        this.rightTripleTapCount = i17;
        this.leftLongTapCount = i18;
        this.rightLongTapCount = i19;
        this.leftSingleTapCount = i20;
        this.rightSingleTapCount = i21;
        this.caseRecordingCount = i22;
        this.dualConnectionUsage = i23;
        this.connectedDeviceType = i24;
        this.fmdDeeplinkCount = i25;
        this.inAppPairing = i26;
        this.oboePairingCount = i27;
        this.nodGestureCount = i28;
        this.shakeGestureCount = i29;
        this.musicPlayLeft = i30;
        this.musicPlayRight = i31;
        this.callPlayLeft = i32;
        this.callPlayRight = i33;
        this.channelId = i34;
        this.sideToSideToggle = z;
        this.upAndDownToggle = z2;
        this.audioSharingHostCount = i35;
        this.audioSharingJoinCount = i36;
        this.liveTranslation = i37;
        this.soundRecognition = i38;
        this.ambientSnd = i39;
        this.sessCnt = i40;
        this.sessDur = i41;
        this.scrnView = str2;
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final int getTutorial() {
        return this.tutorial;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final int getHomeWgtUses() {
        return this.homeWgtUses;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final int getCliWgtUses() {
        return this.cliWgtUses;
    }

    @Nullable
    /* JADX INFO: renamed from: component13, reason: from getter */
    public final Integer getSpatialAudio() {
        return this.spatialAudio;
    }

    @Nullable
    /* JADX INFO: renamed from: component14, reason: from getter */
    public final Integer getSpatialAudioSupport() {
        return this.spatialAudioSupport;
    }

    @Nullable
    /* JADX INFO: renamed from: component15, reason: from getter */
    public final Integer getLeAudioSupport() {
        return this.leAudioSupport;
    }

    @Nullable
    /* JADX INFO: renamed from: component16, reason: from getter */
    public final Integer getCrystalTalk() {
        return this.crystalTalk;
    }

    @Nullable
    /* JADX INFO: renamed from: component17, reason: from getter */
    public final Integer getCrystalTalkSup() {
        return this.crystalTalkSup;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final int getLeftSingleTapAction() {
        return this.leftSingleTapAction;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final int getRightSingleTapAction() {
        return this.rightSingleTapAction;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getLeftDoubleTapAction() {
        return this.leftDoubleTapAction;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final int getLeftDoubleTapCount() {
        return this.leftDoubleTapCount;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final int getRightDoubleTapCount() {
        return this.rightDoubleTapCount;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final int getLeftTripleTapCount() {
        return this.leftTripleTapCount;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final int getRightTripleTapCount() {
        return this.rightTripleTapCount;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getLeftLongTapCount() {
        return this.leftLongTapCount;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getRightLongTapCount() {
        return this.rightLongTapCount;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getLeftSingleTapCount() {
        return this.leftSingleTapCount;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getRightSingleTapCount() {
        return this.rightSingleTapCount;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getCaseRecordingCount() {
        return this.caseRecordingCount;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final int getDualConnectionUsage() {
        return this.dualConnectionUsage;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getRightDoubleTapAction() {
        return this.rightDoubleTapAction;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getConnectedDeviceType() {
        return this.connectedDeviceType;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final int getFmdDeeplinkCount() {
        return this.fmdDeeplinkCount;
    }

    /* JADX INFO: renamed from: component32, reason: from getter */
    public final int getInAppPairing() {
        return this.inAppPairing;
    }

    /* JADX INFO: renamed from: component33, reason: from getter */
    public final int getOboePairingCount() {
        return this.oboePairingCount;
    }

    /* JADX INFO: renamed from: component34, reason: from getter */
    public final int getNodGestureCount() {
        return this.nodGestureCount;
    }

    /* JADX INFO: renamed from: component35, reason: from getter */
    public final int getShakeGestureCount() {
        return this.shakeGestureCount;
    }

    /* JADX INFO: renamed from: component36, reason: from getter */
    public final int getMusicPlayLeft() {
        return this.musicPlayLeft;
    }

    /* JADX INFO: renamed from: component37, reason: from getter */
    public final int getMusicPlayRight() {
        return this.musicPlayRight;
    }

    /* JADX INFO: renamed from: component38, reason: from getter */
    public final int getCallPlayLeft() {
        return this.callPlayLeft;
    }

    /* JADX INFO: renamed from: component39, reason: from getter */
    public final int getCallPlayRight() {
        return this.callPlayRight;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getLeftTripleTapAction() {
        return this.leftTripleTapAction;
    }

    /* JADX INFO: renamed from: component40, reason: from getter */
    public final int getChannelId() {
        return this.channelId;
    }

    /* JADX INFO: renamed from: component41, reason: from getter */
    public final boolean getSideToSideToggle() {
        return this.sideToSideToggle;
    }

    /* JADX INFO: renamed from: component42, reason: from getter */
    public final boolean getUpAndDownToggle() {
        return this.upAndDownToggle;
    }

    /* JADX INFO: renamed from: component43, reason: from getter */
    public final int getAudioSharingHostCount() {
        return this.audioSharingHostCount;
    }

    /* JADX INFO: renamed from: component44, reason: from getter */
    public final int getAudioSharingJoinCount() {
        return this.audioSharingJoinCount;
    }

    /* JADX INFO: renamed from: component45, reason: from getter */
    public final int getLiveTranslation() {
        return this.liveTranslation;
    }

    /* JADX INFO: renamed from: component46, reason: from getter */
    public final int getSoundRecognition() {
        return this.soundRecognition;
    }

    /* JADX INFO: renamed from: component47, reason: from getter */
    public final int getAmbientSnd() {
        return this.ambientSnd;
    }

    /* JADX INFO: renamed from: component48, reason: from getter */
    public final int getSessCnt() {
        return this.sessCnt;
    }

    /* JADX INFO: renamed from: component49, reason: from getter */
    public final int getSessDur() {
        return this.sessDur;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getRightTripleTapAction() {
        return this.rightTripleTapAction;
    }

    @NotNull
    /* JADX INFO: renamed from: component50, reason: from getter */
    public final String getScrnView() {
        return this.scrnView;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final int getLeftLongTapAction() {
        return this.leftLongTapAction;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final int getRightLongTapAction() {
        return this.rightLongTapAction;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final int getFitTest() {
        return this.fitTest;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final int getRing() {
        return this.ring;
    }

    @NotNull
    public final BudsMetricsEntity copy(@NotNull String brEdrAddress, int leftDoubleTapAction, int rightDoubleTapAction, int leftTripleTapAction, int rightTripleTapAction, int leftLongTapAction, int rightLongTapAction, int fitTest, int ring, int tutorial, int homeWgtUses, int cliWgtUses, @Nullable Integer spatialAudio, @Nullable Integer spatialAudioSupport, @Nullable Integer leAudioSupport, @Nullable Integer crystalTalk, @Nullable Integer crystalTalkSup, int leftSingleTapAction, int rightSingleTapAction, int leftDoubleTapCount, int rightDoubleTapCount, int leftTripleTapCount, int rightTripleTapCount, int leftLongTapCount, int rightLongTapCount, int leftSingleTapCount, int rightSingleTapCount, int caseRecordingCount, int dualConnectionUsage, int connectedDeviceType, int fmdDeeplinkCount, int inAppPairing, int oboePairingCount, int nodGestureCount, int shakeGestureCount, int musicPlayLeft, int musicPlayRight, int callPlayLeft, int callPlayRight, int channelId, boolean sideToSideToggle, boolean upAndDownToggle, int audioSharingHostCount, int audioSharingJoinCount, int liveTranslation, int soundRecognition, int ambientSnd, int sessCnt, int sessDur, @NotNull String scrnView) {
        brEdrAddress.getClass();
        scrnView.getClass();
        return new BudsMetricsEntity(brEdrAddress, leftDoubleTapAction, rightDoubleTapAction, leftTripleTapAction, rightTripleTapAction, leftLongTapAction, rightLongTapAction, fitTest, ring, tutorial, homeWgtUses, cliWgtUses, spatialAudio, spatialAudioSupport, leAudioSupport, crystalTalk, crystalTalkSup, leftSingleTapAction, rightSingleTapAction, leftDoubleTapCount, rightDoubleTapCount, leftTripleTapCount, rightTripleTapCount, leftLongTapCount, rightLongTapCount, leftSingleTapCount, rightSingleTapCount, caseRecordingCount, dualConnectionUsage, connectedDeviceType, fmdDeeplinkCount, inAppPairing, oboePairingCount, nodGestureCount, shakeGestureCount, musicPlayLeft, musicPlayRight, callPlayLeft, callPlayRight, channelId, sideToSideToggle, upAndDownToggle, audioSharingHostCount, audioSharingJoinCount, liveTranslation, soundRecognition, ambientSnd, sessCnt, sessDur, scrnView);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudsMetricsEntity)) {
            return false;
        }
        BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) other;
        return Intrinsics.a(this.brEdrAddress, budsMetricsEntity.brEdrAddress) && this.leftDoubleTapAction == budsMetricsEntity.leftDoubleTapAction && this.rightDoubleTapAction == budsMetricsEntity.rightDoubleTapAction && this.leftTripleTapAction == budsMetricsEntity.leftTripleTapAction && this.rightTripleTapAction == budsMetricsEntity.rightTripleTapAction && this.leftLongTapAction == budsMetricsEntity.leftLongTapAction && this.rightLongTapAction == budsMetricsEntity.rightLongTapAction && this.fitTest == budsMetricsEntity.fitTest && this.ring == budsMetricsEntity.ring && this.tutorial == budsMetricsEntity.tutorial && this.homeWgtUses == budsMetricsEntity.homeWgtUses && this.cliWgtUses == budsMetricsEntity.cliWgtUses && Intrinsics.a(this.spatialAudio, budsMetricsEntity.spatialAudio) && Intrinsics.a(this.spatialAudioSupport, budsMetricsEntity.spatialAudioSupport) && Intrinsics.a(this.leAudioSupport, budsMetricsEntity.leAudioSupport) && Intrinsics.a(this.crystalTalk, budsMetricsEntity.crystalTalk) && Intrinsics.a(this.crystalTalkSup, budsMetricsEntity.crystalTalkSup) && this.leftSingleTapAction == budsMetricsEntity.leftSingleTapAction && this.rightSingleTapAction == budsMetricsEntity.rightSingleTapAction && this.leftDoubleTapCount == budsMetricsEntity.leftDoubleTapCount && this.rightDoubleTapCount == budsMetricsEntity.rightDoubleTapCount && this.leftTripleTapCount == budsMetricsEntity.leftTripleTapCount && this.rightTripleTapCount == budsMetricsEntity.rightTripleTapCount && this.leftLongTapCount == budsMetricsEntity.leftLongTapCount && this.rightLongTapCount == budsMetricsEntity.rightLongTapCount && this.leftSingleTapCount == budsMetricsEntity.leftSingleTapCount && this.rightSingleTapCount == budsMetricsEntity.rightSingleTapCount && this.caseRecordingCount == budsMetricsEntity.caseRecordingCount && this.dualConnectionUsage == budsMetricsEntity.dualConnectionUsage && this.connectedDeviceType == budsMetricsEntity.connectedDeviceType && this.fmdDeeplinkCount == budsMetricsEntity.fmdDeeplinkCount && this.inAppPairing == budsMetricsEntity.inAppPairing && this.oboePairingCount == budsMetricsEntity.oboePairingCount && this.nodGestureCount == budsMetricsEntity.nodGestureCount && this.shakeGestureCount == budsMetricsEntity.shakeGestureCount && this.musicPlayLeft == budsMetricsEntity.musicPlayLeft && this.musicPlayRight == budsMetricsEntity.musicPlayRight && this.callPlayLeft == budsMetricsEntity.callPlayLeft && this.callPlayRight == budsMetricsEntity.callPlayRight && this.channelId == budsMetricsEntity.channelId && this.sideToSideToggle == budsMetricsEntity.sideToSideToggle && this.upAndDownToggle == budsMetricsEntity.upAndDownToggle && this.audioSharingHostCount == budsMetricsEntity.audioSharingHostCount && this.audioSharingJoinCount == budsMetricsEntity.audioSharingJoinCount && this.liveTranslation == budsMetricsEntity.liveTranslation && this.soundRecognition == budsMetricsEntity.soundRecognition && this.ambientSnd == budsMetricsEntity.ambientSnd && this.sessCnt == budsMetricsEntity.sessCnt && this.sessDur == budsMetricsEntity.sessDur && Intrinsics.a(this.scrnView, budsMetricsEntity.scrnView);
    }

    public final int getAmbientSnd() {
        return this.ambientSnd;
    }

    public final int getAudioSharingHostCount() {
        return this.audioSharingHostCount;
    }

    public final int getAudioSharingJoinCount() {
        return this.audioSharingJoinCount;
    }

    @NotNull
    public final String getBrEdrAddress() {
        return this.brEdrAddress;
    }

    public final int getCallPlayLeft() {
        return this.callPlayLeft;
    }

    public final int getCallPlayRight() {
        return this.callPlayRight;
    }

    public final int getCaseRecordingCount() {
        return this.caseRecordingCount;
    }

    public final int getChannelId() {
        return this.channelId;
    }

    public final int getCliWgtUses() {
        return this.cliWgtUses;
    }

    public final int getConnectedDeviceType() {
        return this.connectedDeviceType;
    }

    @Nullable
    public final Integer getCrystalTalk() {
        return this.crystalTalk;
    }

    @Nullable
    public final Integer getCrystalTalkSup() {
        return this.crystalTalkSup;
    }

    public final int getDualConnectionUsage() {
        return this.dualConnectionUsage;
    }

    public final int getFitTest() {
        return this.fitTest;
    }

    public final int getFmdDeeplinkCount() {
        return this.fmdDeeplinkCount;
    }

    public final int getHomeWgtUses() {
        return this.homeWgtUses;
    }

    public final int getInAppPairing() {
        return this.inAppPairing;
    }

    @Nullable
    public final Integer getLeAudioSupport() {
        return this.leAudioSupport;
    }

    public final int getLeftDoubleTapAction() {
        return this.leftDoubleTapAction;
    }

    public final int getLeftDoubleTapCount() {
        return this.leftDoubleTapCount;
    }

    public final int getLeftLongTapAction() {
        return this.leftLongTapAction;
    }

    public final int getLeftLongTapCount() {
        return this.leftLongTapCount;
    }

    public final int getLeftSingleTapAction() {
        return this.leftSingleTapAction;
    }

    public final int getLeftSingleTapCount() {
        return this.leftSingleTapCount;
    }

    public final int getLeftTripleTapAction() {
        return this.leftTripleTapAction;
    }

    public final int getLeftTripleTapCount() {
        return this.leftTripleTapCount;
    }

    public final int getLiveTranslation() {
        return this.liveTranslation;
    }

    public final int getMusicPlayLeft() {
        return this.musicPlayLeft;
    }

    public final int getMusicPlayRight() {
        return this.musicPlayRight;
    }

    public final int getNodGestureCount() {
        return this.nodGestureCount;
    }

    public final int getOboePairingCount() {
        return this.oboePairingCount;
    }

    public final int getRightDoubleTapAction() {
        return this.rightDoubleTapAction;
    }

    public final int getRightDoubleTapCount() {
        return this.rightDoubleTapCount;
    }

    public final int getRightLongTapAction() {
        return this.rightLongTapAction;
    }

    public final int getRightLongTapCount() {
        return this.rightLongTapCount;
    }

    public final int getRightSingleTapAction() {
        return this.rightSingleTapAction;
    }

    public final int getRightSingleTapCount() {
        return this.rightSingleTapCount;
    }

    public final int getRightTripleTapAction() {
        return this.rightTripleTapAction;
    }

    public final int getRightTripleTapCount() {
        return this.rightTripleTapCount;
    }

    public final int getRing() {
        return this.ring;
    }

    @NotNull
    public final String getScrnView() {
        return this.scrnView;
    }

    public final int getSessCnt() {
        return this.sessCnt;
    }

    public final int getSessDur() {
        return this.sessDur;
    }

    public final int getShakeGestureCount() {
        return this.shakeGestureCount;
    }

    public final boolean getSideToSideToggle() {
        return this.sideToSideToggle;
    }

    public final int getSoundRecognition() {
        return this.soundRecognition;
    }

    @Nullable
    public final Integer getSpatialAudio() {
        return this.spatialAudio;
    }

    @Nullable
    public final Integer getSpatialAudioSupport() {
        return this.spatialAudioSupport;
    }

    public final int getTutorial() {
        return this.tutorial;
    }

    public final boolean getUpAndDownToggle() {
        return this.upAndDownToggle;
    }

    public int hashCode() {
        int iA = l.a(this.cliWgtUses, l.a(this.homeWgtUses, l.a(this.tutorial, l.a(this.ring, l.a(this.fitTest, l.a(this.rightLongTapAction, l.a(this.leftLongTapAction, l.a(this.rightTripleTapAction, l.a(this.leftTripleTapAction, l.a(this.rightDoubleTapAction, l.a(this.leftDoubleTapAction, this.brEdrAddress.hashCode() * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        Integer num = this.spatialAudio;
        int iHashCode = (iA + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.spatialAudioSupport;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.leAudioSupport;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.crystalTalk;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.crystalTalkSup;
        return this.scrnView.hashCode() + l.a(this.sessDur, l.a(this.sessCnt, l.a(this.ambientSnd, l.a(this.soundRecognition, l.a(this.liveTranslation, l.a(this.audioSharingJoinCount, l.a(this.audioSharingHostCount, l.c(l.c(l.a(this.channelId, l.a(this.callPlayRight, l.a(this.callPlayLeft, l.a(this.musicPlayRight, l.a(this.musicPlayLeft, l.a(this.shakeGestureCount, l.a(this.nodGestureCount, l.a(this.oboePairingCount, l.a(this.inAppPairing, l.a(this.fmdDeeplinkCount, l.a(this.connectedDeviceType, l.a(this.dualConnectionUsage, l.a(this.caseRecordingCount, l.a(this.rightSingleTapCount, l.a(this.leftSingleTapCount, l.a(this.rightLongTapCount, l.a(this.leftLongTapCount, l.a(this.rightTripleTapCount, l.a(this.leftTripleTapCount, l.a(this.rightDoubleTapCount, l.a(this.leftDoubleTapCount, l.a(this.rightSingleTapAction, l.a(this.leftSingleTapAction, (iHashCode4 + (num5 != null ? num5.hashCode() : 0)) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31, this.sideToSideToggle), 31, this.upAndDownToggle), 31), 31), 31), 31), 31), 31), 31);
    }

    public final void setAmbientSnd(int i) {
        this.ambientSnd = i;
    }

    public final void setAudioSharingHostCount(int i) {
        this.audioSharingHostCount = i;
    }

    public final void setAudioSharingJoinCount(int i) {
        this.audioSharingJoinCount = i;
    }

    public final void setBrEdrAddress(@NotNull String str) {
        str.getClass();
        this.brEdrAddress = str;
    }

    public final void setCallPlayLeft(int i) {
        this.callPlayLeft = i;
    }

    public final void setCallPlayRight(int i) {
        this.callPlayRight = i;
    }

    public final void setCaseRecordingCount(int i) {
        this.caseRecordingCount = i;
    }

    public final void setChannelId(int i) {
        this.channelId = i;
    }

    public final void setCliWgtUses(int i) {
        this.cliWgtUses = i;
    }

    public final void setConnectedDeviceType(int i) {
        this.connectedDeviceType = i;
    }

    public final void setCrystalTalk(@Nullable Integer num) {
        this.crystalTalk = num;
    }

    public final void setCrystalTalkSup(@Nullable Integer num) {
        this.crystalTalkSup = num;
    }

    public final void setDualConnectionUsage(int i) {
        this.dualConnectionUsage = i;
    }

    public final void setFitTest(int i) {
        this.fitTest = i;
    }

    public final void setFmdDeeplinkCount(int i) {
        this.fmdDeeplinkCount = i;
    }

    public final void setHomeWgtUses(int i) {
        this.homeWgtUses = i;
    }

    public final void setInAppPairing(int i) {
        this.inAppPairing = i;
    }

    public final void setLeAudioSupport(@Nullable Integer num) {
        this.leAudioSupport = num;
    }

    public final void setLeftDoubleTapAction(int i) {
        this.leftDoubleTapAction = i;
    }

    public final void setLeftDoubleTapCount(int i) {
        this.leftDoubleTapCount = i;
    }

    public final void setLeftLongTapAction(int i) {
        this.leftLongTapAction = i;
    }

    public final void setLeftLongTapCount(int i) {
        this.leftLongTapCount = i;
    }

    public final void setLeftSingleTapAction(int i) {
        this.leftSingleTapAction = i;
    }

    public final void setLeftSingleTapCount(int i) {
        this.leftSingleTapCount = i;
    }

    public final void setLeftTripleTapAction(int i) {
        this.leftTripleTapAction = i;
    }

    public final void setLeftTripleTapCount(int i) {
        this.leftTripleTapCount = i;
    }

    public final void setLiveTranslation(int i) {
        this.liveTranslation = i;
    }

    public final void setMusicPlayLeft(int i) {
        this.musicPlayLeft = i;
    }

    public final void setMusicPlayRight(int i) {
        this.musicPlayRight = i;
    }

    public final void setNodGestureCount(int i) {
        this.nodGestureCount = i;
    }

    public final void setOboePairingCount(int i) {
        this.oboePairingCount = i;
    }

    public final void setRightDoubleTapAction(int i) {
        this.rightDoubleTapAction = i;
    }

    public final void setRightDoubleTapCount(int i) {
        this.rightDoubleTapCount = i;
    }

    public final void setRightLongTapAction(int i) {
        this.rightLongTapAction = i;
    }

    public final void setRightLongTapCount(int i) {
        this.rightLongTapCount = i;
    }

    public final void setRightSingleTapAction(int i) {
        this.rightSingleTapAction = i;
    }

    public final void setRightSingleTapCount(int i) {
        this.rightSingleTapCount = i;
    }

    public final void setRightTripleTapAction(int i) {
        this.rightTripleTapAction = i;
    }

    public final void setRightTripleTapCount(int i) {
        this.rightTripleTapCount = i;
    }

    public final void setRing(int i) {
        this.ring = i;
    }

    public final void setScrnView(@NotNull String str) {
        str.getClass();
        this.scrnView = str;
    }

    public final void setSessCnt(int i) {
        this.sessCnt = i;
    }

    public final void setSessDur(int i) {
        this.sessDur = i;
    }

    public final void setShakeGestureCount(int i) {
        this.shakeGestureCount = i;
    }

    public final void setSideToSideToggle(boolean z) {
        this.sideToSideToggle = z;
    }

    public final void setSoundRecognition(int i) {
        this.soundRecognition = i;
    }

    public final void setSpatialAudio(@Nullable Integer num) {
        this.spatialAudio = num;
    }

    public final void setSpatialAudioSupport(@Nullable Integer num) {
        this.spatialAudioSupport = num;
    }

    public final void setTutorial(int i) {
        this.tutorial = i;
    }

    public final void setUpAndDownToggle(boolean z) {
        this.upAndDownToggle = z;
    }

    @NotNull
    public String toString() {
        String str = this.brEdrAddress;
        int i = this.leftDoubleTapAction;
        int i2 = this.rightDoubleTapAction;
        int i3 = this.leftTripleTapAction;
        int i4 = this.rightTripleTapAction;
        int i5 = this.leftLongTapAction;
        int i6 = this.rightLongTapAction;
        int i7 = this.fitTest;
        int i8 = this.ring;
        int i9 = this.tutorial;
        int i10 = this.homeWgtUses;
        int i11 = this.cliWgtUses;
        Integer num = this.spatialAudio;
        Integer num2 = this.spatialAudioSupport;
        Integer num3 = this.leAudioSupport;
        Integer num4 = this.crystalTalk;
        Integer num5 = this.crystalTalkSup;
        int i12 = this.leftSingleTapAction;
        int i13 = this.rightSingleTapAction;
        int i14 = this.leftDoubleTapCount;
        int i15 = this.rightDoubleTapCount;
        int i16 = this.leftTripleTapCount;
        int i17 = this.rightTripleTapCount;
        int i18 = this.leftLongTapCount;
        int i19 = this.rightLongTapCount;
        int i20 = this.leftSingleTapCount;
        int i21 = this.rightSingleTapCount;
        int i22 = this.caseRecordingCount;
        int i23 = this.dualConnectionUsage;
        int i24 = this.connectedDeviceType;
        int i25 = this.fmdDeeplinkCount;
        int i26 = this.inAppPairing;
        int i27 = this.oboePairingCount;
        int i28 = this.nodGestureCount;
        int i29 = this.shakeGestureCount;
        int i30 = this.musicPlayLeft;
        int i31 = this.musicPlayRight;
        int i32 = this.callPlayLeft;
        int i33 = this.callPlayRight;
        int i34 = this.channelId;
        boolean z = this.sideToSideToggle;
        boolean z2 = this.upAndDownToggle;
        int i35 = this.audioSharingHostCount;
        int i36 = this.audioSharingJoinCount;
        int i37 = this.liveTranslation;
        int i38 = this.soundRecognition;
        int i39 = this.ambientSnd;
        int i40 = this.sessCnt;
        int i41 = this.sessDur;
        String str2 = this.scrnView;
        StringBuilder sbQ = e3.q("BudsMetricsEntity(brEdrAddress=", i, str, ", leftDoubleTapAction=", ", rightDoubleTapAction=");
        wa.n(sbQ, i2, ", leftTripleTapAction=", i3, ", rightTripleTapAction=");
        wa.n(sbQ, i4, ", leftLongTapAction=", i5, ", rightLongTapAction=");
        wa.n(sbQ, i6, ", fitTest=", i7, ", ring=");
        wa.n(sbQ, i8, ", tutorial=", i9, ", homeWgtUses=");
        wa.n(sbQ, i10, ", cliWgtUses=", i11, ", spatialAudio=");
        sbQ.append(num);
        sbQ.append(", spatialAudioSupport=");
        sbQ.append(num2);
        sbQ.append(", leAudioSupport=");
        sbQ.append(num3);
        sbQ.append(", crystalTalk=");
        sbQ.append(num4);
        sbQ.append(", crystalTalkSup=");
        sbQ.append(num5);
        sbQ.append(", leftSingleTapAction=");
        sbQ.append(i12);
        sbQ.append(", rightSingleTapAction=");
        wa.n(sbQ, i13, ", leftDoubleTapCount=", i14, ", rightDoubleTapCount=");
        wa.n(sbQ, i15, ", leftTripleTapCount=", i16, ", rightTripleTapCount=");
        wa.n(sbQ, i17, ", leftLongTapCount=", i18, ", rightLongTapCount=");
        wa.n(sbQ, i19, ", leftSingleTapCount=", i20, ", rightSingleTapCount=");
        wa.n(sbQ, i21, ", caseRecordingCount=", i22, ", dualConnectionUsage=");
        wa.n(sbQ, i23, ", connectedDeviceType=", i24, ", fmdDeeplinkCount=");
        wa.n(sbQ, i25, ", inAppPairing=", i26, ", oboePairingCount=");
        wa.n(sbQ, i27, ", nodGestureCount=", i28, ", shakeGestureCount=");
        wa.n(sbQ, i29, ", musicPlayLeft=", i30, ", musicPlayRight=");
        wa.n(sbQ, i31, ", callPlayLeft=", i32, ", callPlayRight=");
        wa.n(sbQ, i33, ", channelId=", i34, ", sideToSideToggle=");
        e3.C(sbQ, z, ", upAndDownToggle=", z2, ", audioSharingHostCount=");
        wa.n(sbQ, i35, ", audioSharingJoinCount=", i36, ", liveTranslation=");
        wa.n(sbQ, i37, ", soundRecognition=", i38, ", ambientSnd=");
        wa.n(sbQ, i39, ", sessCnt=", i40, ", sessDur=");
        sbQ.append(i41);
        sbQ.append(", scrnView=");
        sbQ.append(str2);
        sbQ.append(")");
        return sbQ.toString();
    }

    public final void updateFromBudsEntity(@NotNull BudsEntity budsEntity) {
        budsEntity.getClass();
        this.brEdrAddress = budsEntity.getBrEdrAddress();
        if (budsEntity.getCrystalTalkConfig() != -1) {
            this.crystalTalk = Integer.valueOf(budsEntity.getCrystalTalkConfig());
        }
    }

    public /* synthetic */ BudsMetricsEntity(String str, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19, int i20, int i21, int i22, int i23, int i24, int i25, int i26, int i27, int i28, int i29, int i30, int i31, int i32, int i33, int i34, boolean z, boolean z2, int i35, int i36, int i37, int i38, int i39, int i40, int i41, String str2, int i42, int i43, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, i, i2, i3, i4, i5, i6, (i42 & 128) != 0 ? 0 : i7, (i42 & 256) != 0 ? 0 : i8, (i42 & 512) != 0 ? 0 : i9, (i42 & 1024) != 0 ? 0 : i10, (i42 & 2048) != 0 ? 0 : i11, num, num2, num3, num4, num5, i12, i13, i14, i15, i16, i17, i18, i19, i20, i21, i22, i23, i24, i25, i26, i27, i28, i29, i30, i31, i32, i33, i34, z, z2, i35, i36, i37, i38, i39, i40, i41, str2);
    }
}
