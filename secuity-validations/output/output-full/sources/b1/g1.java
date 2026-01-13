package b1;

import java.util.HashSet;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final k0 f376a;

    /* renamed from: b, reason: collision with root package name */
    public final f1 f377b;

    /* renamed from: c, reason: collision with root package name */
    public final s f378c;

    /* renamed from: d, reason: collision with root package name */
    public k1 f379d;

    /* renamed from: e, reason: collision with root package name */
    public final b2 f380e;

    /* renamed from: f, reason: collision with root package name */
    public h0.l f381f;

    /* renamed from: g, reason: collision with root package name */
    public x.e f382g;

    /* renamed from: h, reason: collision with root package name */
    public x.e f383h;

    /* renamed from: i, reason: collision with root package name */
    public final x.e f384i;

    /* renamed from: j, reason: collision with root package name */
    public e1 f385j;

    public g1(k0 k0Var) {
        this.f376a = k0Var;
        f1 f1Var = new f1();
        f1Var.f1357g = -1;
        this.f377b = f1Var;
        s sVar = new s(k0Var);
        this.f378c = sVar;
        this.f379d = sVar;
        b2 b2Var = sVar.P;
        this.f380e = b2Var;
        this.f381f = b2Var;
        this.f384i = new x.e(new h0.m[16]);
    }

    public static final void a(g1 g1Var, h0.l lVar, k1 k1Var) {
        for (h0.l lVar2 = lVar.f1358h; lVar2 != null; lVar2 = lVar2.f1358h) {
            if (lVar2 == g1Var.f377b) {
                k0 k0VarR = g1Var.f376a.r();
                k1Var.f430s = k0VarR != null ? k0VarR.F.f378c : null;
                g1Var.f379d = k1Var;
                return;
            } else {
                if ((lVar2.f1356f & 2) != 0) {
                    return;
                }
                lVar2.X(k1Var);
            }
        }
    }

    public static h0.l b(h0.k kVar, h0.l lVar) {
        h0.l lVarD;
        if (kVar instanceof b1) {
            lVarD = ((b1) kVar).d();
            lVarD.f1356f = l1.e(lVarD);
        } else {
            e eVar = new e();
            eVar.f1356f = l1.d(kVar);
            eVar.f340r = kVar;
            eVar.f341s = new HashSet();
            lVarD = eVar;
        }
        if (lVarD.f1367q) {
            y0.a.b("A ModifierNodeElement cannot return an already attached node from create() ");
        }
        lVarD.f1362l = true;
        h0.l lVar2 = lVar.f1359i;
        if (lVar2 != null) {
            lVar2.f1358h = lVarD;
            lVarD.f1359i = lVar2;
        }
        lVar.f1359i = lVarD;
        lVarD.f1358h = lVar;
        return lVarD;
    }

    public static h0.l c(h0.l lVar) {
        boolean z4 = lVar.f1367q;
        if (z4) {
            i.a0 a0Var = l1.f448a;
            if (!z4) {
                y0.a.b("autoInvalidateRemovedNode called on unattached node");
            }
            l1.a(lVar, -1, 2);
            lVar.W();
            lVar.Q();
        }
        h0.l lVar2 = lVar.f1359i;
        h0.l lVar3 = lVar.f1358h;
        if (lVar2 != null) {
            lVar2.f1358h = lVar3;
            lVar.f1359i = null;
        }
        if (lVar3 != null) {
            lVar3.f1359i = lVar2;
            lVar.f1358h = null;
        }
        p3.g.b(lVar3);
        return lVar3;
    }

    public static void g(h0.k kVar, h0.k kVar2, h0.l lVar) {
        if ((kVar instanceof b1) && (kVar2 instanceof b1)) {
            p3.g.c(lVar, "null cannot be cast to non-null type T of androidx.compose.ui.node.NodeChainKt.updateUnsafe");
            ((b1) kVar2).e(lVar);
            if (lVar.f1367q) {
                l1.c(lVar);
                return;
            } else {
                lVar.f1363m = true;
                return;
            }
        }
        if (!(lVar instanceof e)) {
            y0.a.b("Unknown Modifier.Node type");
            return;
        }
        e eVar = (e) lVar;
        if (eVar.f1367q) {
            eVar.a0();
        }
        eVar.f340r = kVar2;
        eVar.f1356f = l1.d(kVar2);
        if (eVar.f1367q) {
            eVar.Y(false);
        }
        if (lVar.f1367q) {
            l1.c(lVar);
        } else {
            lVar.f1363m = true;
        }
    }

    public final boolean d(int i4) {
        return (i4 & this.f381f.f1357g) != 0;
    }

    public final void e() {
        for (h0.l lVar = this.f381f; lVar != null; lVar = lVar.f1359i) {
            lVar.V();
            if (lVar.f1362l) {
                i.a0 a0Var = l1.f448a;
                if (!lVar.f1367q) {
                    y0.a.b("autoInvalidateInsertedNode called on unattached node");
                }
                l1.a(lVar, -1, 1);
            }
            if (lVar.f1363m) {
                l1.c(lVar);
            }
            lVar.f1362l = false;
            lVar.f1363m = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:118:0x0262, code lost:
    
        r13 = r28 + 2;
        r11 = r24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0268, code lost:
    
        r3 = r3 + 1;
        r12 = r20;
        r11 = r21;
        r13 = r26;
        r14 = r29;
        r35 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0148, code lost:
    
        r26 = r13;
        r29 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014e, code lost:
    
        if ((r19 & 1) != 0) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0150, code lost:
    
        r11 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0152, code lost:
    
        r11 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0154, code lost:
    
        r13 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0155, code lost:
    
        if (r13 > r3) goto L180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0157, code lost:
    
        if (r13 == r12) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0159, code lost:
    
        if (r13 == r3) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x015b, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0169, code lost:
    
        if (r20[(r13 + 1) + r17] >= r20[(r13 - 1) + r17]) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016c, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x016e, code lost:
    
        r11 = r20[(r13 - 1) + r17];
        r14 = r11 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0177, code lost:
    
        r24 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0179, code lost:
    
        r11 = r20[(r13 + 1) + r17];
        r14 = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0180, code lost:
    
        r22 = r10 - ((r6 - r14) - r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0186, code lost:
    
        if (r3 == 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0188, code lost:
    
        r25 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x018b, code lost:
    
        r25 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x018d, code lost:
    
        if (r14 != r11) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x018f, code lost:
    
        r27 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0192, code lost:
    
        r27 = r33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0194, code lost:
    
        r25 = r22 + (r25 & r27);
        r22 = r11;
        r11 = r22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x019e, code lost:
    
        if (r14 <= r7) goto L186;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01a0, code lost:
    
        if (r11 <= r15) goto L187;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01a2, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ae, code lost:
    
        if (r0.a(r14 - 1, r27 - 1) == false) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b0, code lost:
    
        r14 = r14 - 1;
        r11 = r27 - 1;
        r13 = r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01b7, code lost:
    
        r27 = r11;
        r28 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01bb, code lost:
    
        r20[r17 + r28] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01bf, code lost:
    
        if (r24 == 0) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01c1, code lost:
    
        r11 = r19 - r28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01c3, code lost:
    
        if (r11 < r12) goto L182;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01c5, code lost:
    
        if (r11 > r3) goto L183;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01cb, code lost:
    
        if (r16[r17 + r11] < r14) goto L184;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01cd, code lost:
    
        r26[r33] = r14;
        r11 = 1;
        r26[1] = r27;
        r26[r32] = r22;
        r26[3] = r25;
        r26[4] = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0109 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void f(int r32, x.e r33, x.e r34, h0.l r35, boolean r36) {
        /*
            Method dump skipped, instructions count: 921
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.g1.f(int, x.e, x.e, h0.l, boolean):void");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        h0.l lVar = this.f381f;
        b2 b2Var = this.f380e;
        if (lVar == b2Var) {
            sb.append("]");
        } else {
            while (true) {
                if (lVar == null || lVar == b2Var) {
                    break;
                }
                sb.append(String.valueOf(lVar));
                if (lVar.f1359i == b2Var) {
                    sb.append("]");
                    break;
                }
                sb.append(",");
                lVar = lVar.f1359i;
            }
        }
        String string = sb.toString();
        p3.g.d(string, "toString(...)");
        return string;
    }
}
