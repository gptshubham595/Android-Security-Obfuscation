package l0;

import android.view.View;
import b1.g1;
import b1.k0;
import b1.k1;
import c1.w;
import z0.i0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final int[] f1883a = new int[2];

    public static final b A(int i4) {
        if (i4 == 1) {
            return new b(2);
        }
        if (i4 == 2) {
            return new b(1);
        }
        if (i4 == 17) {
            return new b(3);
        }
        if (i4 == 33) {
            return new b(5);
        }
        if (i4 == 66) {
            return new b(4);
        }
        if (i4 != 130) {
            return null;
        }
        return new b(6);
    }

    public static final Boolean B(int i4, k0.d dVar, m mVar, m0.c cVar) {
        int iOrdinal = mVar.a0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                m mVarN = n(mVar);
                if (mVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = mVarN.a0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolB = B(i4, dVar, mVarN, cVar);
                        if (!p3.g.a(boolB, Boolean.FALSE)) {
                            return boolB;
                        }
                        if (cVar == null) {
                            if (mVarN.a0() != l.f1917e) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            m mVarG = g(mVarN);
                            if (mVarG == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            cVar = j(mVarG);
                        }
                        return Boolean.valueOf(l(i4, dVar, mVar, cVar));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new d3.d();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (cVar == null) {
                    cVar = j(mVarN);
                }
                return Boolean.valueOf(l(i4, dVar, mVar, cVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return mVar.Z().f1901a ? (Boolean) dVar.h(mVar) : cVar == null ? Boolean.valueOf(i(mVar, i4, dVar)) : Boolean.valueOf(z(i4, dVar, mVar, cVar));
                }
                throw new d3.d();
            }
        }
        return Boolean.valueOf(i(mVar, i4, dVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x007c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean a(l0.m r7, k0.d r8) {
        /*
            l0.l r0 = r7.a0()
            int r0 = r0.ordinal()
            if (r0 == 0) goto L89
            r1 = 3
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r4) goto L37
            if (r0 == r3) goto L89
            if (r0 != r1) goto L31
            boolean r0 = w(r7, r8)
            if (r0 != 0) goto L7d
            l0.j r0 = r7.Z()
            boolean r0 = r0.f1901a
            if (r0 == 0) goto L2d
            java.lang.Object r7 = r8.h(r7)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            goto L2e
        L2d:
            r7 = r2
        L2e:
            if (r7 == 0) goto L7c
            goto L7d
        L31:
            d3.d r7 = new d3.d
            r7.<init>()
            throw r7
        L37:
            l0.m r0 = n(r7)
            java.lang.String r5 = "ActiveParent must have a focusedChild"
            if (r0 == 0) goto L83
            l0.l r6 = r0.a0()
            int r6 = r6.ordinal()
            if (r6 == 0) goto L7e
            if (r6 == r4) goto L5b
            if (r6 == r3) goto L7e
            if (r6 == r1) goto L55
            d3.d r7 = new d3.d
            r7.<init>()
            throw r7
        L55:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L5b:
            boolean r1 = a(r0, r8)
            if (r1 != 0) goto L7d
            boolean r7 = m(r7, r0, r3, r8)
            if (r7 != 0) goto L7d
            l0.j r7 = r0.Z()
            boolean r7 = r7.f1901a
            if (r7 == 0) goto L7c
            java.lang.Object r7 = r8.h(r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L7c
            goto L7d
        L7c:
            return r2
        L7d:
            return r4
        L7e:
            boolean r7 = m(r7, r0, r3, r8)
            return r7
        L83:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            r7.<init>(r5)
            throw r7
        L89:
            boolean r7 = w(r7, r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.d.a(l0.m, k0.d):boolean");
    }

    public static final boolean b(m0.c cVar, m0.c cVar2, m0.c cVar3, int i4) {
        float f4;
        float f5;
        boolean zC = c(i4, cVar3, cVar);
        float f6 = cVar3.f2138b;
        float f7 = cVar3.f2140d;
        float f8 = cVar3.f2137a;
        float f9 = cVar3.f2139c;
        float f10 = cVar.f2140d;
        float f11 = cVar.f2138b;
        float f12 = cVar.f2139c;
        float f13 = cVar.f2137a;
        if (zC || !c(i4, cVar2, cVar)) {
            return false;
        }
        if (i4 == 3) {
            if (f13 < f9) {
                return true;
            }
        } else if (i4 == 4) {
            if (f12 > f8) {
                return true;
            }
        } else if (i4 == 5) {
            if (f11 < f7) {
                return true;
            }
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (f10 > f6) {
                return true;
            }
        }
        if (i4 == 3 || i4 == 4) {
            return true;
        }
        if (i4 == 3) {
            f4 = f13 - cVar2.f2139c;
        } else if (i4 == 4) {
            f4 = cVar2.f2137a - f12;
        } else if (i4 == 5) {
            f4 = f11 - cVar2.f2140d;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f4 = cVar2.f2138b - f10;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        if (i4 == 3) {
            f5 = f13 - f8;
        } else if (i4 == 4) {
            f5 = f9 - f12;
        } else if (i4 == 5) {
            f5 = f11 - f6;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f5 = f7 - f10;
        }
        if (f5 < 1.0f) {
            f5 = 1.0f;
        }
        return f4 < f5;
    }

    public static final boolean c(int i4, m0.c cVar, m0.c cVar2) {
        if (i4 == 3 || i4 == 4) {
            return cVar.f2140d > cVar2.f2138b && cVar.f2138b < cVar2.f2140d;
        }
        if (i4 == 5 || i4 == 6) {
            return cVar.f2139c > cVar2.f2137a && cVar.f2137a < cVar2.f2139c;
        }
        throw new IllegalStateException("This function should only be used for 2-D focus search");
    }

    public static final m0.c d(View view, w wVar) {
        int[] iArr = f1883a;
        view.getLocationInWindow(iArr);
        int i4 = iArr[0];
        int i5 = iArr[1];
        wVar.getLocationInWindow(iArr);
        float f4 = i4 - iArr[0];
        float f5 = i5 - iArr[1];
        return new m0.c(f4, f5, view.getWidth() + f4, view.getHeight() + f5);
    }

    public static final boolean e(m mVar, boolean z4) {
        int iOrdinal = mVar.a0().ordinal();
        l lVar = l.f1919g;
        if (iOrdinal == 0) {
            ((h) ((w) b1.l.q(mVar)).getFocusOwner()).f(null);
            mVar.Y(l.f1916d, lVar);
            return true;
        }
        if (iOrdinal == 1) {
            m mVarN = n(mVar);
            if (!(mVarN != null ? e(mVarN, z4) : true)) {
                return false;
            }
            mVar.Y(l.f1917e, lVar);
            return true;
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return true;
            }
            throw new d3.d();
        }
        if (z4) {
            ((h) ((w) b1.l.q(mVar)).getFocusOwner()).f(null);
            mVar.Y(l.f1918f, lVar);
        }
        return z4;
    }

    public static final void f(m mVar, x.e eVar) {
        if (!mVar.f1354d.f1367q) {
            y0.a.b("visitChildren called on an unattached node");
        }
        x.e eVar2 = new x.e(new h0.l[16]);
        h0.l lVar = mVar.f1354d;
        h0.l lVar2 = lVar.f1359i;
        if (lVar2 == null) {
            b1.l.b(eVar2, lVar);
        } else {
            eVar2.b(lVar2);
        }
        while (true) {
            int i4 = eVar2.f3743f;
            if (i4 == 0) {
                return;
            }
            h0.l lVarE = (h0.l) eVar2.k(i4 - 1);
            if ((lVarE.f1357g & 1024) == 0) {
                b1.l.b(eVar2, lVarE);
            } else {
                while (true) {
                    if (lVarE == null) {
                        break;
                    }
                    if ((lVarE.f1356f & 1024) != 0) {
                        x.e eVar3 = null;
                        while (lVarE != null) {
                            if (lVarE instanceof m) {
                                m mVar2 = (m) lVarE;
                                if (mVar2.f1367q && !b1.l.p(mVar2).O) {
                                    if (mVar2.Z().f1901a) {
                                        eVar.b(mVar2);
                                    } else {
                                        f(mVar2, eVar);
                                    }
                                }
                            } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                int i5 = 0;
                                for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                    if ((lVar3.f1356f & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            lVarE = lVar3;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar3.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar3.b(lVar3);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar3);
                        }
                    } else {
                        lVarE = lVarE.f1359i;
                    }
                }
            }
        }
    }

    public static final m g(m mVar) {
        m mVar2 = ((h) ((w) b1.l.q(mVar)).getFocusOwner()).f1897h;
        if (mVar2 == null || !mVar2.f1367q) {
            return null;
        }
        return mVar2;
    }

    public static final m h(x.e eVar, m0.c cVar, int i4) {
        m0.c cVarB;
        if (i4 == 3) {
            cVarB = cVar.b((cVar.f2139c - cVar.f2137a) + 1, 0.0f);
        } else if (i4 == 4) {
            cVarB = cVar.b(-((cVar.f2139c - cVar.f2137a) + 1), 0.0f);
        } else if (i4 == 5) {
            cVarB = cVar.b(0.0f, (cVar.f2140d - cVar.f2138b) + 1);
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            cVarB = cVar.b(0.0f, -((cVar.f2140d - cVar.f2138b) + 1));
        }
        Object[] objArr = eVar.f3741d;
        int i5 = eVar.f3743f;
        m mVar = null;
        for (int i6 = 0; i6 < i5; i6++) {
            m mVar2 = (m) objArr[i6];
            if (r(mVar2)) {
                m0.c cVarJ = j(mVar2);
                if (o(cVarJ, cVarB, cVar, i4)) {
                    mVar = mVar2;
                    cVarB = cVarJ;
                }
            }
        }
        return mVar;
    }

    public static final boolean i(m mVar, int i4, o3.c cVar) {
        m0.c cVar2;
        x.e eVar = new x.e(new m[16]);
        f(mVar, eVar);
        int i5 = eVar.f3743f;
        if (i5 <= 1) {
            m mVar2 = (m) (i5 == 0 ? null : eVar.f3741d[0]);
            if (mVar2 != null) {
                return ((Boolean) cVar.h(mVar2)).booleanValue();
            }
        } else {
            if (i4 == 7) {
                i4 = 4;
            }
            if (i4 == 4 || i4 == 6) {
                m0.c cVarJ = j(mVar);
                float f4 = cVarJ.f2137a;
                float f5 = cVarJ.f2138b;
                cVar2 = new m0.c(f4, f5, f4, f5);
            } else {
                if (i4 != 3 && i4 != 5) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                m0.c cVarJ2 = j(mVar);
                float f6 = cVarJ2.f2139c;
                float f7 = cVarJ2.f2140d;
                cVar2 = new m0.c(f6, f7, f6, f7);
            }
            m mVarH = h(eVar, cVar2, i4);
            if (mVarH != null) {
                return ((Boolean) cVar.h(mVarH)).booleanValue();
            }
        }
        return false;
    }

    public static final m0.c j(m mVar) {
        k1 k1Var = mVar.f1361k;
        return k1Var != null ? i0.g(k1Var).B(k1Var, false) : m0.c.f2136e;
    }

    public static final boolean k(m mVar, k0.d dVar) {
        int iOrdinal = mVar.a0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                m mVarN = n(mVar);
                if (mVarN != null) {
                    return k(mVarN, dVar) || m(mVar, mVarN, 1, dVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return mVar.Z().f1901a ? ((Boolean) dVar.h(mVar)).booleanValue() : x(mVar, dVar);
                }
                throw new d3.d();
            }
        }
        return x(mVar, dVar);
    }

    public static final boolean l(int i4, k0.d dVar, m mVar, m0.c cVar) {
        if (z(i4, dVar, mVar, cVar)) {
            return true;
        }
        m mVar2 = ((h) ((w) b1.l.q(mVar)).getFocusOwner()).f1897h;
        y(mVar);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:75:0x00fd, code lost:
    
        r5 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0197 A[EDGE_INSN: B:160:0x0197->B:127:0x0197 BREAK  A[LOOP:5: B:89:0x012d->B:165:0x012d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012f  */
    /* JADX WARN: Type inference failed for: r11v2, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean m(l0.m r12, l0.m r13, int r14, k0.d r15) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.d.m(l0.m, l0.m, int, k0.d):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x006d, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0026, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final l0.m n(l0.m r8) {
        /*
            h0.l r0 = r8.f1354d
            boolean r0 = r0.f1367q
            r1 = 0
            if (r0 != 0) goto L9
            goto Lab
        L9:
            if (r0 != 0) goto L10
            java.lang.String r0 = "visitChildren called on an unattached node"
            y0.a.b(r0)
        L10:
            x.e r0 = new x.e
            r2 = 16
            h0.l[] r3 = new h0.l[r2]
            r0.<init>(r3)
            h0.l r8 = r8.f1354d
            h0.l r3 = r8.f1359i
            if (r3 != 0) goto L23
            b1.l.b(r0, r8)
            goto L26
        L23:
            r0.b(r3)
        L26:
            int r8 = r0.f3743f
            if (r8 == 0) goto Lab
            int r8 = r8 + (-1)
            java.lang.Object r8 = r0.k(r8)
            h0.l r8 = (h0.l) r8
            int r3 = r8.f1357g
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 != 0) goto L3c
            b1.l.b(r0, r8)
            goto L26
        L3c:
            if (r8 == 0) goto L26
            int r3 = r8.f1356f
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto La8
            r3 = r1
        L45:
            if (r8 == 0) goto L26
            boolean r4 = r8 instanceof l0.m
            r5 = 1
            if (r4 == 0) goto L6e
            l0.m r8 = (l0.m) r8
            h0.l r4 = r8.f1354d
            boolean r4 = r4.f1367q
            if (r4 == 0) goto La3
            l0.l r4 = r8.a0()
            int r4 = r4.ordinal()
            if (r4 == 0) goto L6d
            if (r4 == r5) goto L6d
            r5 = 2
            if (r4 == r5) goto L6d
            r8 = 3
            if (r4 != r8) goto L67
            goto La3
        L67:
            d3.d r8 = new d3.d
            r8.<init>()
            throw r8
        L6d:
            return r8
        L6e:
            int r4 = r8.f1356f
            r4 = r4 & 1024(0x400, float:1.435E-42)
            if (r4 == 0) goto La3
            boolean r4 = r8 instanceof b1.k
            if (r4 == 0) goto La3
            r4 = r8
            b1.k r4 = (b1.k) r4
            r4 = 0
            r6 = 0
        L7d:
            if (r6 == 0) goto La0
            int r7 = r6.f1356f
            r7 = r7 & 1024(0x400, float:1.435E-42)
            if (r7 == 0) goto L9d
            int r4 = r4 + 1
            if (r4 != r5) goto L8b
            r8 = r6
            goto L9d
        L8b:
            if (r3 != 0) goto L94
            x.e r3 = new x.e
            h0.l[] r7 = new h0.l[r2]
            r3.<init>(r7)
        L94:
            if (r8 == 0) goto L9a
            r3.b(r8)
            r8 = r1
        L9a:
            r3.b(r6)
        L9d:
            h0.l r6 = r6.f1359i
            goto L7d
        La0:
            if (r4 != r5) goto La3
            goto L45
        La3:
            h0.l r8 = b1.l.e(r3)
            goto L45
        La8:
            h0.l r8 = r8.f1359i
            goto L3c
        Lab:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.d.n(l0.m):l0.m");
    }

    public static final boolean o(m0.c cVar, m0.c cVar2, m0.c cVar3, int i4) {
        if (!p(i4, cVar, cVar3)) {
            return false;
        }
        if (p(i4, cVar2, cVar3) && !b(cVar3, cVar, cVar2, i4)) {
            return !b(cVar3, cVar2, cVar, i4) && q(i4, cVar3, cVar) < q(i4, cVar3, cVar2);
        }
        return true;
    }

    public static final boolean p(int i4, m0.c cVar, m0.c cVar2) {
        float f4 = cVar.f2138b;
        float f5 = cVar.f2140d;
        float f6 = cVar.f2137a;
        float f7 = cVar.f2139c;
        if (i4 == 3) {
            float f8 = cVar2.f2139c;
            float f9 = cVar2.f2137a;
            return (f8 > f7 || f9 >= f7) && f9 > f6;
        }
        if (i4 == 4) {
            float f10 = cVar2.f2137a;
            float f11 = cVar2.f2139c;
            return (f10 < f6 || f11 <= f6) && f11 < f7;
        }
        if (i4 == 5) {
            float f12 = cVar2.f2140d;
            float f13 = cVar2.f2138b;
            return (f12 > f5 || f13 >= f5) && f13 > f4;
        }
        if (i4 != 6) {
            throw new IllegalStateException("This function should only be used for 2-D focus search");
        }
        float f14 = cVar2.f2138b;
        float f15 = cVar2.f2140d;
        return (f14 < f4 || f15 <= f4) && f15 < f5;
    }

    public static final long q(int i4, m0.c cVar, m0.c cVar2) {
        float f4;
        float f5;
        float f6 = cVar2.f2138b;
        float f7 = cVar2.f2140d;
        float f8 = cVar2.f2137a;
        float f9 = cVar2.f2139c;
        if (i4 == 3) {
            f4 = cVar.f2137a - f9;
        } else if (i4 == 4) {
            f4 = f8 - cVar.f2139c;
        } else if (i4 == 5) {
            f4 = cVar.f2138b - f7;
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            f4 = f6 - cVar.f2140d;
        }
        if (f4 < 0.0f) {
            f4 = 0.0f;
        }
        long j4 = (long) f4;
        if (i4 == 3 || i4 == 4) {
            float f10 = cVar.f2138b;
            float f11 = 2;
            f5 = (((cVar.f2140d - f10) / f11) + f10) - (((f7 - f6) / f11) + f6);
        } else {
            if (i4 != 5 && i4 != 6) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f12 = cVar.f2137a;
            float f13 = 2;
            f5 = (((cVar.f2139c - f12) / f13) + f12) - (((f9 - f8) / f13) + f8);
        }
        long j5 = (long) f5;
        return (j5 * j5) + (13 * j4 * j4);
    }

    public static final boolean r(m mVar) {
        k0 k0Var;
        k1 k1Var;
        k0 k0Var2;
        k1 k1Var2 = mVar.f1361k;
        return (k1Var2 == null || (k0Var = k1Var2.f428q) == null || !k0Var.G() || (k1Var = mVar.f1361k) == null || (k0Var2 = k1Var.f428q) == null || !k0Var2.F()) ? false : true;
    }

    public static final a s(m mVar) {
        int iOrdinal = mVar.a0().ordinal();
        a aVar = a.f1878d;
        if (iOrdinal != 0) {
            a aVar2 = a.f1879e;
            if (iOrdinal == 1) {
                m mVarN = n(mVar);
                if (mVarN == null) {
                    throw new IllegalArgumentException("ActiveParent with no focused child");
                }
                a aVarS = s(mVarN);
                if (aVarS == aVar) {
                    aVarS = null;
                }
                if (aVarS != null) {
                    return aVarS;
                }
                if (mVar.f1921r) {
                    return aVar;
                }
                mVar.f1921r = true;
                try {
                    j jVarZ = mVar.Z();
                    g focusOwner = ((w) b1.l.q(mVar)).getFocusOwner();
                    m mVar2 = ((h) focusOwner).f1897h;
                    jVarZ.f1911k.getClass();
                    m mVar3 = ((h) focusOwner).f1897h;
                    return (mVar2 == mVar3 || mVar3 == null) ? aVar : k.f1914d == k.f1913c ? aVar2 : a.f1880f;
                } finally {
                    mVar.f1921r = false;
                }
            }
            if (iOrdinal == 2) {
                return aVar2;
            }
            if (iOrdinal != 3) {
                throw new d3.d();
            }
        }
        return aVar;
    }

    public static final a t(m mVar) {
        if (!mVar.f1922s) {
            mVar.f1922s = true;
            try {
                j jVarZ = mVar.Z();
                g focusOwner = ((w) b1.l.q(mVar)).getFocusOwner();
                m mVar2 = ((h) focusOwner).f1897h;
                jVarZ.f1910j.getClass();
                m mVar3 = ((h) focusOwner).f1897h;
                if (mVar2 != mVar3 && mVar3 != null) {
                    return k.f1914d == k.f1913c ? a.f1879e : a.f1880f;
                }
            } finally {
                mVar.f1922s = false;
            }
        }
        return a.f1878d;
    }

    public static final a u(m mVar) {
        h0.l lVarE;
        g1 g1Var;
        int iOrdinal = mVar.a0().ordinal();
        a aVar = a.f1878d;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                m mVarN = n(mVar);
                if (mVarN != null) {
                    return s(mVarN);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new d3.d();
                }
                if (!mVar.f1354d.f1367q) {
                    y0.a.b("visitAncestors called on an unattached node");
                }
                h0.l lVar = mVar.f1354d.f1358h;
                k0 k0VarP = b1.l.p(mVar);
                loop0: while (true) {
                    if (k0VarP == null) {
                        lVarE = null;
                        break;
                    }
                    if ((k0VarP.F.f381f.f1357g & 1024) != 0) {
                        while (lVar != null) {
                            if ((lVar.f1356f & 1024) != 0) {
                                lVarE = lVar;
                                x.e eVar = null;
                                while (lVarE != null) {
                                    if (lVarE instanceof m) {
                                        break loop0;
                                    }
                                    if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                        int i4 = 0;
                                        for (h0.l lVar2 = null; lVar2 != null; lVar2 = lVar2.f1359i) {
                                            if ((lVar2.f1356f & 1024) != 0) {
                                                i4++;
                                                if (i4 == 1) {
                                                    lVarE = lVar2;
                                                } else {
                                                    if (eVar == null) {
                                                        eVar = new x.e(new h0.l[16]);
                                                    }
                                                    if (lVarE != null) {
                                                        eVar.b(lVarE);
                                                        lVarE = null;
                                                    }
                                                    eVar.b(lVar2);
                                                }
                                            }
                                        }
                                        if (i4 == 1) {
                                        }
                                    }
                                    lVarE = b1.l.e(eVar);
                                }
                            }
                            lVar = lVar.f1358h;
                        }
                    }
                    k0VarP = k0VarP.r();
                    lVar = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
                }
                m mVar2 = (m) lVarE;
                if (mVar2 == null) {
                    return aVar;
                }
                int iOrdinal2 = mVar2.a0().ordinal();
                if (iOrdinal2 == 0) {
                    return t(mVar2);
                }
                if (iOrdinal2 == 1) {
                    return u(mVar2);
                }
                if (iOrdinal2 == 2) {
                    return a.f1879e;
                }
                if (iOrdinal2 != 3) {
                    throw new d3.d();
                }
                a aVarU = u(mVar2);
                a aVar2 = aVarU != aVar ? aVarU : null;
                return aVar2 == null ? t(mVar2) : aVar2;
            }
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01f9 A[ADDED_TO_REGION, LOOP:9: B:144:0x01f9->B:151:0x0209, LOOP_START, PHI: r12
      0x01f9: PHI (r12v3 int) = (r12v2 int), (r12v4 int) binds: [B:143:0x01f7, B:151:0x0209] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:152:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0214  */
    /* JADX WARN: Type inference failed for: r4v26, types: [java.lang.Object, java.lang.Object[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean v(l0.m r18) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l0.d.v(l0.m):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean w(m mVar, k0.d dVar) {
        m[] mVarArr = new m[16];
        if (!mVar.f1354d.f1367q) {
            y0.a.b("visitChildren called on an unattached node");
        }
        x.e eVar = new x.e(new h0.l[16]);
        h0.l lVar = mVar.f1354d;
        h0.l lVar2 = lVar.f1359i;
        if (lVar2 == null) {
            b1.l.b(eVar, lVar);
        } else {
            eVar.b(lVar2);
        }
        int i4 = 0;
        while (true) {
            int i5 = eVar.f3743f;
            if (i5 == 0) {
                break;
            }
            h0.l lVarE = (h0.l) eVar.k(i5 - 1);
            if ((lVarE.f1357g & 1024) == 0) {
                b1.l.b(eVar, lVarE);
            } else {
                while (true) {
                    if (lVarE == null) {
                        break;
                    }
                    if ((lVarE.f1356f & 1024) != 0) {
                        x.e eVar2 = null;
                        while (lVarE != null) {
                            if (lVarE instanceof m) {
                                m mVar2 = (m) lVarE;
                                int i6 = i4 + 1;
                                if (mVarArr.length < i6) {
                                    int length = mVarArr.length;
                                    ?? r10 = new Object[Math.max(i6, length * 2)];
                                    System.arraycopy(mVarArr, 0, r10, 0, length);
                                    mVarArr = r10;
                                }
                                mVarArr[i4] = mVar2;
                                i4 = i6;
                            } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                int i7 = 0;
                                for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                    if ((lVar3.f1356f & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            lVarE = lVar3;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar2.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar2.b(lVar3);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar2);
                        }
                    } else {
                        lVarE = lVarE.f1359i;
                    }
                }
            }
        }
        e3.l.X(mVarArr, n.f1923a, 0, i4);
        int i8 = i4 - 1;
        if (i8 < mVarArr.length) {
            while (i8 >= 0) {
                m mVar3 = mVarArr[i8];
                if (r(mVar3) && a(mVar3, dVar)) {
                    return true;
                }
                i8--;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.Object, java.lang.Object[]] */
    public static final boolean x(m mVar, k0.d dVar) {
        m[] mVarArr = new m[16];
        if (!mVar.f1354d.f1367q) {
            y0.a.b("visitChildren called on an unattached node");
        }
        x.e eVar = new x.e(new h0.l[16]);
        h0.l lVar = mVar.f1354d;
        h0.l lVar2 = lVar.f1359i;
        if (lVar2 == null) {
            b1.l.b(eVar, lVar);
        } else {
            eVar.b(lVar2);
        }
        int i4 = 0;
        while (true) {
            int i5 = eVar.f3743f;
            if (i5 == 0) {
                break;
            }
            h0.l lVarE = (h0.l) eVar.k(i5 - 1);
            if ((lVarE.f1357g & 1024) == 0) {
                b1.l.b(eVar, lVarE);
            } else {
                while (true) {
                    if (lVarE == null) {
                        break;
                    }
                    if ((lVarE.f1356f & 1024) != 0) {
                        x.e eVar2 = null;
                        while (lVarE != null) {
                            if (lVarE instanceof m) {
                                m mVar2 = (m) lVarE;
                                int i6 = i4 + 1;
                                if (mVarArr.length < i6) {
                                    int length = mVarArr.length;
                                    ?? r10 = new Object[Math.max(i6, length * 2)];
                                    System.arraycopy(mVarArr, 0, r10, 0, length);
                                    mVarArr = r10;
                                }
                                mVarArr[i4] = mVar2;
                                i4 = i6;
                            } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                int i7 = 0;
                                for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                    if ((lVar3.f1356f & 1024) != 0) {
                                        i7++;
                                        if (i7 == 1) {
                                            lVarE = lVar3;
                                        } else {
                                            if (eVar2 == null) {
                                                eVar2 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar2.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar2.b(lVar3);
                                        }
                                    }
                                }
                                if (i7 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar2);
                        }
                    } else {
                        lVarE = lVarE.f1359i;
                    }
                }
            }
        }
        e3.l.X(mVarArr, n.f1923a, 0, i4);
        for (int i8 = 0; i8 < i4; i8++) {
            m mVar3 = mVarArr[i8];
            if (r(mVar3) && k(mVar3, dVar)) {
                return true;
            }
        }
        return false;
    }

    public static final void y(m mVar) {
        h0.l lVar;
        g1 g1Var;
        if (!mVar.f1354d.f1367q) {
            y0.a.b("visitAncestors called on an unattached node");
        }
        h0.l lVar2 = mVar.f1354d.f1358h;
        k0 k0VarP = b1.l.p(mVar);
        loop0: while (true) {
            lVar = null;
            if (k0VarP == null) {
                break;
            }
            if ((k0VarP.F.f381f.f1357g & 1024) != 0) {
                while (lVar2 != null) {
                    if ((lVar2.f1356f & 1024) != 0) {
                        h0.l lVarE = lVar2;
                        x.e eVar = null;
                        while (lVarE != null) {
                            if (lVarE instanceof m) {
                                lVar = lVarE;
                                break loop0;
                            }
                            if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                int i4 = 0;
                                for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                    if ((lVar3.f1356f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            lVarE = lVar3;
                                        } else {
                                            if (eVar == null) {
                                                eVar = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar.b(lVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar);
                        }
                    }
                    lVar2 = lVar2.f1358h;
                }
            }
            k0VarP = k0VarP.r();
            lVar2 = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
        }
        m mVar2 = (m) lVar;
        if (mVar2 == null) {
            if (mVar.z(z0.e.f3858a) != null) {
                throw new ClassCastException();
            }
            return;
        }
        a1.d dVar = z0.e.f3858a;
        if (mVar2.z(dVar) != null) {
            throw new ClassCastException();
        }
        if (mVar.z(dVar) != null) {
            throw new ClassCastException();
        }
    }

    public static final boolean z(int i4, k0.d dVar, m mVar, m0.c cVar) {
        m mVarH;
        x.e eVar = new x.e(new m[16]);
        if (!mVar.f1354d.f1367q) {
            y0.a.b("visitChildren called on an unattached node");
        }
        x.e eVar2 = new x.e(new h0.l[16]);
        h0.l lVar = mVar.f1354d;
        h0.l lVar2 = lVar.f1359i;
        if (lVar2 == null) {
            b1.l.b(eVar2, lVar);
        } else {
            eVar2.b(lVar2);
        }
        while (true) {
            int i5 = eVar2.f3743f;
            if (i5 == 0) {
                break;
            }
            h0.l lVarE = (h0.l) eVar2.k(i5 - 1);
            if ((lVarE.f1357g & 1024) == 0) {
                b1.l.b(eVar2, lVarE);
            } else {
                while (true) {
                    if (lVarE == null) {
                        break;
                    }
                    if ((lVarE.f1356f & 1024) != 0) {
                        x.e eVar3 = null;
                        while (lVarE != null) {
                            if (lVarE instanceof m) {
                                m mVar2 = (m) lVarE;
                                if (mVar2.f1367q) {
                                    eVar.b(mVar2);
                                }
                            } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
                                int i6 = 0;
                                for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                    if ((lVar3.f1356f & 1024) != 0) {
                                        i6++;
                                        if (i6 == 1) {
                                            lVarE = lVar3;
                                        } else {
                                            if (eVar3 == null) {
                                                eVar3 = new x.e(new h0.l[16]);
                                            }
                                            if (lVarE != null) {
                                                eVar3.b(lVarE);
                                                lVarE = null;
                                            }
                                            eVar3.b(lVar3);
                                        }
                                    }
                                }
                                if (i6 == 1) {
                                }
                            }
                            lVarE = b1.l.e(eVar3);
                        }
                    } else {
                        lVarE = lVarE.f1359i;
                    }
                }
            }
        }
        while (eVar.f3743f != 0 && (mVarH = h(eVar, cVar, i4)) != null) {
            if (mVarH.Z().f1901a) {
                return ((Boolean) dVar.h(mVarH)).booleanValue();
            }
            if (l(i4, dVar, mVarH, cVar)) {
                return true;
            }
            eVar.j(mVarH);
        }
        return false;
    }
}
