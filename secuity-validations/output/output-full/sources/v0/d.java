package v0;

import b1.d1;
import b1.k1;
import b1.v1;
import i.b0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c, reason: collision with root package name */
    public final h0.l f3467c;

    /* renamed from: d, reason: collision with root package name */
    public final a0.m f3468d;

    /* renamed from: e, reason: collision with root package name */
    public final i.p f3469e;

    /* renamed from: f, reason: collision with root package name */
    public k1 f3470f;

    /* renamed from: g, reason: collision with root package name */
    public a0.m f3471g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f3472h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f3473i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f3474j;

    public d(h0.l lVar) {
        this.f3467c = lVar;
        a0.m mVar = new a0.m();
        mVar.f24b = new long[2];
        this.f3468d = mVar;
        this.f3469e = new i.p(2);
        this.f3473i = true;
        this.f3474j = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0310  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r5v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r5v38 */
    /* JADX WARN: Type inference failed for: r5v39, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r5v40, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v42 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v46 */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [int] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    @Override // v0.e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(i.p r53, z0.m r54, b1.d1 r55, boolean r56) {
        /*
            Method dump skipped, instructions count: 789
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.d.a(i.p, z0.m, b1.d1, boolean):boolean");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.Collection, java.util.List] */
    @Override // v0.e
    public final void b(d1 d1Var) {
        super.b(d1Var);
        a0.m mVar = this.f3471g;
        if (mVar == null) {
            return;
        }
        this.f3472h = this.f3473i;
        ?? r12 = mVar.f24b;
        int size = r12.size();
        for (int i4 = 0; i4 < size; i4++) {
            j jVar = (j) r12.get(i4);
            boolean z4 = jVar.f3486d;
            long j4 = jVar.f3483a;
            boolean zG = d1Var.g(j4);
            boolean z5 = this.f3473i;
            if ((!z4 && !zG) || (!z4 && !z5)) {
                this.f3468d.c(j4);
            }
        }
        this.f3473i = false;
        this.f3474j = mVar.f23a == 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v2, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [x.e] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [x.e] */
    public final void c() {
        x.e eVar = this.f3475a;
        Object[] objArr = eVar.f3741d;
        int i4 = eVar.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((d) objArr[i5]).c();
        }
        ?? E = this.f3467c;
        ?? eVar2 = 0;
        while (E != 0) {
            if (E instanceof v1) {
                ((v1) E).p();
            } else if ((E.f1356f & 16) != 0 && (E instanceof b1.k)) {
                h0.l lVar = null;
                int i6 = 0;
                E = E;
                eVar2 = eVar2;
                while (lVar != null) {
                    if ((lVar.f1356f & 16) != 0) {
                        i6++;
                        eVar2 = eVar2;
                        if (i6 == 1) {
                            E = lVar;
                        } else {
                            if (eVar2 == 0) {
                                eVar2 = new x.e(new h0.l[16]);
                            }
                            if (E != 0) {
                                eVar2.b(E);
                                E = 0;
                            }
                            eVar2.b(lVar);
                        }
                    }
                    lVar = lVar.f1359i;
                    E = E;
                    eVar2 = eVar2;
                }
                if (i6 == 1) {
                }
            }
            E = b1.l.e(eVar2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000a  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [x.e] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(b1.d1 r15) {
        /*
            r14 = this;
            i.p r0 = r14.f3469e
            int r1 = r0.c()
            r2 = 0
            r3 = 0
            if (r1 != 0) goto Ld
        La:
            r9 = r3
            goto L82
        Ld:
            h0.l r1 = r14.f3467c
            boolean r4 = r1.f1367q
            if (r4 != 0) goto L14
            goto La
        L14:
            a0.m r4 = r14.f3471g
            p3.g.b(r4)
            b1.k1 r5 = r14.f3470f
            p3.g.b(r5)
            long r5 = r5.f3855f
            r7 = r1
            r8 = r2
        L22:
            r9 = 1
            if (r7 == 0) goto L6b
            boolean r10 = r7 instanceof b1.v1
            if (r10 == 0) goto L31
            b1.v1 r7 = (b1.v1) r7
            v0.f r9 = v0.f.f3479f
            r7.L(r4, r9, r5)
            goto L66
        L31:
            int r10 = r7.f1356f
            r11 = 16
            r10 = r10 & r11
            if (r10 == 0) goto L66
            boolean r10 = r7 instanceof b1.k
            if (r10 == 0) goto L66
            r10 = r7
            b1.k r10 = (b1.k) r10
            r10 = 0
            r12 = r3
        L41:
            if (r10 == 0) goto L63
            int r13 = r10.f1356f
            r13 = r13 & r11
            if (r13 == 0) goto L60
            int r12 = r12 + 1
            if (r12 != r9) goto L4e
            r7 = r10
            goto L60
        L4e:
            if (r8 != 0) goto L57
            x.e r8 = new x.e
            h0.l[] r13 = new h0.l[r11]
            r8.<init>(r13)
        L57:
            if (r7 == 0) goto L5d
            r8.b(r7)
            r7 = r2
        L5d:
            r8.b(r10)
        L60:
            h0.l r10 = r10.f1359i
            goto L41
        L63:
            if (r12 != r9) goto L66
            goto L22
        L66:
            h0.l r7 = b1.l.e(r8)
            goto L22
        L6b:
            boolean r1 = r1.f1367q
            if (r1 == 0) goto L82
            x.e r1 = r14.f3475a
            java.lang.Object[] r4 = r1.f3741d
            int r1 = r1.f3743f
            r5 = r3
        L76:
            if (r5 >= r1) goto L82
            r6 = r4[r5]
            v0.d r6 = (v0.d) r6
            r6.d(r15)
            int r5 = r5 + 1
            goto L76
        L82:
            r14.b(r15)
            int r15 = r0.f1562g
            java.lang.Object[] r1 = r0.f1561f
            r4 = r3
        L8a:
            if (r4 >= r15) goto L91
            r1[r4] = r2
            int r4 = r4 + 1
            goto L8a
        L91:
            r0.f1562g = r3
            r0.f1559d = r3
            r14.f3470f = r2
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.d.d(b1.d1):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v2, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r0v3, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v12 */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [x.e] */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7 */
    /* JADX WARN: Type inference failed for: r14v8, types: [x.e] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [x.e] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    public final boolean e(d1 d1Var, boolean z4) {
        if (this.f3469e.c() == 0) {
            return false;
        }
        ?? E = this.f3467c;
        if (!E.f1367q) {
            return false;
        }
        a0.m mVar = this.f3471g;
        p3.g.b(mVar);
        k1 k1Var = this.f3470f;
        p3.g.b(k1Var);
        long j4 = k1Var.f3855f;
        ?? E2 = E;
        ?? eVar = 0;
        while (E2 != 0) {
            if (E2 instanceof v1) {
                ((v1) E2).L(mVar, f.f3477d, j4);
            } else if ((E2.f1356f & 16) != 0 && (E2 instanceof b1.k)) {
                h0.l lVar = null;
                int i4 = 0;
                E2 = E2;
                eVar = eVar;
                while (lVar != null) {
                    if ((lVar.f1356f & 16) != 0) {
                        i4++;
                        eVar = eVar;
                        if (i4 == 1) {
                            E2 = lVar;
                        } else {
                            if (eVar == 0) {
                                eVar = new x.e(new h0.l[16]);
                            }
                            if (E2 != 0) {
                                eVar.b(E2);
                                E2 = 0;
                            }
                            eVar.b(lVar);
                        }
                    }
                    lVar = lVar.f1359i;
                    E2 = E2;
                    eVar = eVar;
                }
                if (i4 == 1) {
                }
            }
            E2 = b1.l.e(eVar);
        }
        if (E.f1367q) {
            x.e eVar2 = this.f3475a;
            Object[] objArr = eVar2.f3741d;
            int i5 = eVar2.f3743f;
            for (int i6 = 0; i6 < i5; i6++) {
                d dVar = (d) objArr[i6];
                p3.g.b(this.f3470f);
                dVar.e(d1Var, z4);
            }
        }
        if (E.f1367q) {
            ?? eVar3 = 0;
            while (E != 0) {
                if (E instanceof v1) {
                    ((v1) E).L(mVar, f.f3478e, j4);
                } else if ((E.f1356f & 16) != 0 && (E instanceof b1.k)) {
                    h0.l lVar2 = null;
                    int i7 = 0;
                    E = E;
                    eVar3 = eVar3;
                    while (lVar2 != null) {
                        if ((lVar2.f1356f & 16) != 0) {
                            i7++;
                            eVar3 = eVar3;
                            if (i7 == 1) {
                                E = lVar2;
                            } else {
                                if (eVar3 == 0) {
                                    eVar3 = new x.e(new h0.l[16]);
                                }
                                if (E != 0) {
                                    eVar3.b(E);
                                    E = 0;
                                }
                                eVar3.b(lVar2);
                            }
                        }
                        lVar2 = lVar2.f1359i;
                        E = E;
                        eVar3 = eVar3;
                    }
                    if (i7 == 1) {
                    }
                }
                E = b1.l.e(eVar3);
            }
        }
        return true;
    }

    public final void f(long j4, b0 b0Var) {
        a0.m mVar = this.f3468d;
        if (mVar.b(j4) && b0Var.f(this) < 0) {
            mVar.c(j4);
            i.p pVar = this.f3469e;
            int iB = j.a.b(pVar.f1560e, pVar.f1562g, j4);
            if (iB >= 0) {
                Object[] objArr = pVar.f1561f;
                Object obj = objArr[iB];
                Object obj2 = i.q.f1566a;
                if (obj != obj2) {
                    objArr[iB] = obj2;
                    pVar.f1559d = true;
                }
            }
        }
        x.e eVar = this.f3475a;
        Object[] objArr2 = eVar.f3741d;
        int i4 = eVar.f3743f;
        for (int i5 = 0; i5 < i4; i5++) {
            ((d) objArr2[i5]).f(j4, b0Var);
        }
    }

    public final String toString() {
        return "Node(modifierNode=" + this.f3467c + ", children=" + this.f3475a + ", pointerIds=" + this.f3468d + ')';
    }
}
