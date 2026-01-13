package l0;

import android.view.View;
import android.view.autofill.AutofillManager;
import androidx.compose.ui.focus.FocusOwnerImpl$modifier$1;
import b1.b1;
import b1.g1;
import b1.k0;
import c1.w;
import h0.l;
import i.b0;
import i.z;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class h implements g {

    /* renamed from: a, reason: collision with root package name */
    public final w f1890a;

    /* renamed from: b, reason: collision with root package name */
    public final w f1891b;

    /* renamed from: d, reason: collision with root package name */
    public final e f1893d;

    /* renamed from: f, reason: collision with root package name */
    public z f1895f;

    /* renamed from: h, reason: collision with root package name */
    public m f1897h;

    /* renamed from: c, reason: collision with root package name */
    public final m f1892c = new m();

    /* renamed from: e, reason: collision with root package name */
    public final FocusOwnerImpl$modifier$1 f1894e = new b1() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        @Override // b1.b1
        public final l d() {
            return this.f137a.f1892c;
        }

        @Override // b1.b1
        public final /* bridge */ /* synthetic */ void e(l lVar) {
        }

        public final boolean equals(Object obj) {
            return obj == this;
        }

        public final int hashCode() {
            return this.f137a.f1892c.hashCode();
        }
    };

    /* renamed from: g, reason: collision with root package name */
    public final b0 f1896g = new b0(1);

    /* JADX WARN: Type inference failed for: r1v3, types: [androidx.compose.ui.focus.FocusOwnerImpl$modifier$1] */
    public h(w wVar, w wVar2) {
        this.f1890a = wVar;
        this.f1891b = wVar2;
        this.f1893d = new e(this, wVar2);
    }

    public final boolean a(boolean z4) {
        g1 g1Var;
        m mVar = this.f1897h;
        if (mVar != null) {
            f(null);
            l lVar = l.f1916d;
            l lVar2 = l.f1919g;
            mVar.Y(lVar, lVar2);
            if (!mVar.f1354d.f1367q) {
                y0.a.b("visitAncestors called on an unattached node");
            }
            h0.l lVar3 = mVar.f1354d.f1358h;
            k0 k0VarP = b1.l.p(mVar);
            while (k0VarP != null) {
                if ((k0VarP.F.f381f.f1357g & 1024) != 0) {
                    while (lVar3 != null) {
                        if ((lVar3.f1356f & 1024) != 0) {
                            x.e eVar = null;
                            h0.l lVarE = lVar3;
                            while (lVarE != null) {
                                if (lVarE instanceof m) {
                                    ((m) lVarE).Y(l.f1917e, lVar2);
                                } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                    int i4 = 0;
                                    for (h0.l lVar4 = null; lVar4 != null; lVar4 = lVar4.f1359i) {
                                        if ((lVar4.f1356f & 1024) != 0) {
                                            i4++;
                                            if (i4 == 1) {
                                                lVarE = lVar4;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE != null) {
                                                    eVar.b(lVarE);
                                                    lVarE = null;
                                                }
                                                eVar.b(lVar4);
                                            }
                                        }
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                lVarE = b1.l.e(eVar);
                            }
                        }
                        lVar3 = lVar3.f1358h;
                    }
                }
                k0VarP = k0VarP.r();
                lVar3 = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
            }
        }
        return true;
    }

    public final boolean b(int i4, boolean z4, boolean z5) {
        int iOrdinal;
        boolean z6 = true;
        if (z4 || (iOrdinal = d.s(this.f1892c).ordinal()) == 0) {
            a(z4);
        } else {
            if (iOrdinal != 1 && iOrdinal != 2 && iOrdinal != 3) {
                throw new d3.d();
            }
            z6 = false;
        }
        if (z6 && z5) {
            c();
        }
        return z6;
    }

    public final void c() {
        w wVar = this.f1890a;
        if (wVar.isFocused() || wVar.hasFocus()) {
            wVar.clearFocus();
        } else if (wVar.hasFocus()) {
            View viewFindFocus = wVar.findFocus();
            if (viewFindFocus != null) {
                viewFindFocus.clearFocus();
            }
            wVar.clearFocus();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e1 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:3:0x0007, B:5:0x000e, B:10:0x001c, B:14:0x0026, B:17:0x0032, B:19:0x0038, B:20:0x003d, B:22:0x0045, B:24:0x004a, B:26:0x0050, B:30:0x0056, B:128:0x0168, B:130:0x016e, B:131:0x0171, B:133:0x017c, B:136:0x0188, B:140:0x0192, B:143:0x0198, B:144:0x019d, B:164:0x01d6, B:145:0x01a1, B:147:0x01a7, B:149:0x01ab, B:151:0x01b2, B:153:0x01b8, B:157:0x01c0, B:159:0x01c9, B:160:0x01cd, B:161:0x01d0, B:165:0x01db, B:166:0x01de, B:168:0x01e4, B:170:0x01e8, B:173:0x01ef, B:175:0x01f7, B:179:0x0207, B:181:0x020c, B:183:0x0210, B:203:0x0248, B:184:0x0213, B:186:0x0219, B:188:0x021d, B:190:0x0224, B:192:0x022a, B:196:0x0232, B:198:0x023b, B:199:0x023f, B:200:0x0242, B:204:0x024d, B:208:0x025d, B:210:0x0262, B:212:0x0266, B:214:0x026c, B:239:0x02b8, B:220:0x0283, B:222:0x0289, B:224:0x028d, B:226:0x0294, B:228:0x029a, B:232:0x02a2, B:234:0x02ab, B:235:0x02af, B:236:0x02b2, B:241:0x02bf, B:243:0x02c6, B:245:0x02d0, B:34:0x005e, B:36:0x0064, B:37:0x0067, B:39:0x006f, B:42:0x007b, B:46:0x0085, B:77:0x00d7, B:79:0x00db, B:49:0x008a, B:51:0x0090, B:53:0x0094, B:55:0x009b, B:57:0x00a1, B:61:0x00a9, B:63:0x00b2, B:64:0x00b6, B:65:0x00b9, B:68:0x00bf, B:69:0x00c4, B:70:0x00c7, B:72:0x00cd, B:74:0x00d1, B:80:0x00e1, B:82:0x00e7, B:83:0x00ea, B:85:0x00f4, B:88:0x0100, B:92:0x010a, B:123:0x015c, B:125:0x0160, B:95:0x010f, B:97:0x0115, B:99:0x0119, B:101:0x0120, B:103:0x0126, B:107:0x012e, B:109:0x0137, B:110:0x013b, B:111:0x013e, B:114:0x0144, B:115:0x0149, B:116:0x014c, B:118:0x0152, B:120:0x0156), top: B:256:0x0007 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(android.view.KeyEvent r14, o3.a r15) {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.h.d(android.view.KeyEvent, o3.a):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:240:0x0113, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005b A[PHI: r8
      0x005b: PHI (r8v12 l0.k) = (r8v10 l0.k), (r8v14 l0.k) binds: [B:37:0x0075, B:23:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Boolean e(int r19, m0.c r20, o3.c r21) {
        /*
            Method dump skipped, instructions count: 761
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.h.e(int, m0.c, o3.c):java.lang.Boolean");
    }

    public final void f(m mVar) {
        k0 k0VarP;
        i1.i iVarT;
        k0 k0VarP2;
        i1.i iVarT2;
        m mVar2 = this.f1897h;
        this.f1897h = mVar;
        b0 b0Var = this.f1896g;
        Object[] objArr = b0Var.f1470a;
        int i4 = b0Var.f1471b;
        for (int i5 = 0; i5 < i4; i5++) {
            i0.c cVar = (i0.c) objArr[i5];
            cVar.getClass();
            if (mVar2 != null && (k0VarP2 = b1.l.p(mVar2)) != null && (iVarT2 = k0VarP2.t()) != null && iVarT2.f1665d.b(i1.h.f1644f)) {
                ((AutofillManager) cVar.f1614a.f37e).notifyViewExited(cVar.f1616c, k0VarP2.f406e);
            }
            if (mVar != null && (k0VarP = b1.l.p(mVar)) != null && (iVarT = k0VarP.t()) != null && iVarT.f1665d.b(i1.h.f1644f)) {
                int i6 = k0VarP.f406e;
                cVar.f1617d.f1793a.e(i6, new i0.b(cVar, i6));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a5, code lost:
    
        r35 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00ae, code lost:
    
        if (((((~r10) << 6) & r10) & (-9187201950435737472L)) == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b0, code lost:
    
        r3 = r4.b(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00b6, code lost:
    
        if (r4.f1607e != 0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00c8, code lost:
    
        if (((r4.f1603a[r3 >> 3] >> ((r3 & 7) << 3)) & 255) != 254) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ca, code lost:
    
        r27 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ce, code lost:
    
        r3 = r4.f1605c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d2, code lost:
    
        if (r3 <= 8) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00e9, code lost:
    
        if (java.lang.Long.compare((r4.f1606d * 32) ^ Long.MIN_VALUE, (r3 * 25) ^ Long.MIN_VALUE) > 0) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00eb, code lost:
    
        r3 = r4.f1603a;
        r5 = r4.f1605c;
        r6 = r4.f1604b;
        r10 = (r5 + 7) >> 3;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00f7, code lost:
    
        if (r11 >= r10) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00f9, code lost:
    
        r8 = r3[r11] & (-9187201950435737472L);
        r23 = r11;
        r3[r23] = (-72340172838076674L) & ((~r8) + (r8 >>> 7));
        r11 = r23 + 1;
        r10 = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0112, code lost:
    
        r27 = 128;
        r8 = e3.l.V(r3);
        r9 = r8 - 1;
        r14 = 72057594037927935L;
        r3[r9] = (r3[r9] & 72057594037927935L) | (-72057594037927936L);
        r3[r8] = r3[0];
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x012e, code lost:
    
        if (r8 == r5) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0130, code lost:
    
        r9 = r8 >> 3;
        r16 = (r8 & 7) << 3;
        r10 = (r3[r9] >> r16) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x013e, code lost:
    
        if (r10 != 128) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0140, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0145, code lost:
    
        if (r10 == 254) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0148, code lost:
    
        r10 = java.lang.Long.hashCode(r6[r8]) * r29;
        r11 = (r10 ^ (r10 << 16)) >>> 7;
        r23 = r4.b(r11);
        r11 = r11 & r5;
        r36 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0169, code lost:
    
        if ((((r23 - r11) & r5) / 8) != (((r8 - r11) & r5) / 8)) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x016b, code lost:
    
        r25 = r5;
        r26 = r6;
        r3[r9] = ((~(255 << r16)) & r3[r9]) | ((r10 & 127) << r16);
        r3[r3.length - 1] = (r3[0] & r36) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0188, code lost:
    
        r8 = r8 + 1;
        r5 = r25;
        r6 = r26;
        r14 = r36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0191, code lost:
    
        r25 = r5;
        r26 = r6;
        r5 = r23 >> 3;
        r14 = r3[r5];
        r6 = (r23 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01a3, code lost:
    
        if (((r14 >> r6) & 255) != 128) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x01a5, code lost:
    
        r3[r5] = ((~(255 << r6)) & r14) | ((r10 & 127) << r6);
        r3[r9] = (r3[r9] & (~(255 << r16))) | (128 << r16);
        r26[r23] = r26[r8];
        r26[r8] = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x01c7, code lost:
    
        r3[r5] = ((r10 & 127) << r6) | ((~(255 << r6)) & r14);
        r5 = r26[r23];
        r26[r23] = r26[r8];
        r26[r8] = r5;
        r8 = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01e1, code lost:
    
        r3[r3.length - 1] = (r3[0] & r36) | Long.MIN_VALUE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x01ed, code lost:
    
        r4.f1607e = i.m0.a(r4.f1605c) - r4.f1606d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x01fa, code lost:
    
        r27 = 128;
        r3 = i.m0.b(r4.f1605c);
        r5 = r4.f1603a;
        r6 = r4.f1604b;
        r8 = r4.f1605c;
        r4.c(r3);
        r3 = r4.f1603a;
        r9 = r4.f1604b;
        r10 = r4.f1605c;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0213, code lost:
    
        if (r11 >= r8) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0223, code lost:
    
        if (((r5[r11 >> 3] >> ((r11 & 7) << 3)) & 255) >= 128) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0225, code lost:
    
        r14 = r6[r11];
        r16 = java.lang.Long.hashCode(r14) * r29;
        r16 = r16 ^ (r16 << 16);
        r17 = r3;
        r3 = r4.b(r16 >>> 7);
        r3 = r16 & 127;
        r16 = r5;
        r19 = r6;
        r5 = r3;
        r3 = r3 >> 3;
        r20 = (r3 & 7) << 3;
        r5 = (r17[r3] & (~(255 << r20))) | (r5 << r20);
        r17[r3] = r5;
        r17[(((r3 - 7) & r10) + (r10 & 7)) >> 3] = r5;
        r9[r3] = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0265, code lost:
    
        r17 = r3;
        r16 = r5;
        r19 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x026b, code lost:
    
        r11 = r11 + 1;
        r5 = r16;
        r3 = r17;
        r6 = r19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0274, code lost:
    
        r3 = r4.b(r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0278, code lost:
    
        r34 = r3;
        r4.f1606d++;
        r3 = r4.f1607e;
        r5 = r4.f1603a;
        r6 = r34 >> 3;
        r7 = r5[r6];
        r9 = (r34 & 7) << 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0292, code lost:
    
        if (((r7 >> r9) & 255) != r27) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0294, code lost:
    
        r10 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0297, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0299, code lost:
    
        r4.f1607e = r3 - r10;
        r3 = r4.f1605c;
        r7 = (r7 & (~(255 << r9))) | (r12 << r9);
        r5[r6] = r7;
        r5[(((r34 - 7) & r3) + (r3 & 7)) >> 3] = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0338, code lost:
    
        if (((r8 & ((~r8) << 6)) & r34) == 0) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x033a, code lost:
    
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [int] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean g(android.view.KeyEvent r41) {
        /*
            Method dump skipped, instructions count: 884
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.h.g(android.view.KeyEvent):boolean");
    }
}
