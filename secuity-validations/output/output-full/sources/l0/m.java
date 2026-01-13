package l0;

import android.os.Trace;
import b1.g1;
import b1.j0;
import b1.k0;
import b1.m1;
import c1.w;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class m extends h0.l implements m1, a1.c, b1.j {

    /* renamed from: r, reason: collision with root package name */
    public boolean f1921r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f1922s;

    @Override // b1.m1
    public final void M() {
        b0();
    }

    @Override // h0.l
    public final void S() {
        int iOrdinal = a0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new d3.d();
                }
                return;
            }
        }
        h hVar = (h) ((w) b1.l.q(this)).getFocusOwner();
        hVar.b(8, true, false);
        hVar.f1893d.a();
    }

    @Override // h0.l
    public final void T() {
        int iOrdinal = a0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new d3.d();
                }
                return;
            }
        }
        ((h) ((w) b1.l.q(this)).getFocusOwner()).b(8, true, true);
    }

    public final void Y(l lVar, l lVar2) {
        g1 g1Var;
        h hVar = (h) ((w) b1.l.q(this)).getFocusOwner();
        m mVar = hVar.f1897h;
        lVar.equals(lVar2);
        h0.l lVar3 = this.f1354d;
        if (!lVar3.f1367q) {
            y0.a.b("visitAncestors called on an unattached node");
        }
        k0 k0VarP = b1.l.p(this);
        h0.l lVar4 = this.f1354d;
        while (k0VarP != null) {
            if ((k0VarP.F.f381f.f1357g & 5120) != 0) {
                while (lVar4 != null) {
                    int i4 = lVar4.f1356f;
                    if ((i4 & 5120) != 0) {
                        if (lVar4 != lVar3 && (i4 & 1024) != 0) {
                            return;
                        }
                        if ((i4 & 4096) != 0) {
                            h0.l lVarE = lVar4;
                            x.e eVar = null;
                            while (lVarE != null) {
                                if (lVarE instanceof b1.e) {
                                    b1.e eVar2 = (b1.e) lVarE;
                                    if (mVar == hVar.f1897h) {
                                        eVar2.Z();
                                        throw null;
                                    }
                                } else if ((lVarE.f1356f & 4096) != 0 && (lVarE instanceof b1.k)) {
                                    int i5 = 0;
                                    for (h0.l lVar5 = null; lVar5 != null; lVar5 = lVar5.f1359i) {
                                        if ((lVar5.f1356f & 4096) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                lVarE = lVar5;
                                            } else {
                                                if (eVar == null) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (lVarE != null) {
                                                    eVar.b(lVarE);
                                                    lVarE = null;
                                                }
                                                eVar.b(lVar5);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                lVarE = b1.l.e(eVar);
                            }
                        } else {
                            continue;
                        }
                    }
                    lVar4 = lVar4.f1358h;
                }
            }
            k0VarP = k0VarP.r();
            lVar4 = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
        }
    }

    public final j Z() {
        g1 g1Var;
        j jVar = new j();
        jVar.f1901a = true;
        k kVar = k.f1912b;
        jVar.f1902b = kVar;
        jVar.f1903c = kVar;
        jVar.f1904d = kVar;
        jVar.f1905e = kVar;
        jVar.f1906f = kVar;
        jVar.f1907g = kVar;
        jVar.f1908h = kVar;
        jVar.f1909i = kVar;
        jVar.f1910j = i.f1898f;
        jVar.f1911k = i.f1899g;
        jVar.f1901a = false;
        h0.l lVar = this.f1354d;
        if (!lVar.f1367q) {
            y0.a.b("visitAncestors called on an unattached node");
        }
        k0 k0VarP = b1.l.p(this);
        h0.l lVar2 = this.f1354d;
        loop0: while (k0VarP != null) {
            if ((k0VarP.F.f381f.f1357g & 3072) != 0) {
                while (lVar2 != null) {
                    int i4 = lVar2.f1356f;
                    if ((i4 & 3072) != 0) {
                        if (lVar2 != lVar && (i4 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i4 & 2048) != 0) {
                            h0.l lVarE = lVar2;
                            x.e eVar = null;
                            while (lVarE != null) {
                                if (lVarE instanceof b1.e) {
                                    h0.k kVar2 = ((b1.e) lVarE).f340r;
                                    y0.a.b("applyFocusProperties called on wrong node");
                                    b1.c.i(kVar2);
                                    throw null;
                                }
                                if ((lVarE.f1356f & 2048) != 0 && (lVarE instanceof b1.k)) {
                                    int i5 = 0;
                                    for (h0.l lVar3 = null; lVar3 != null; lVar3 = lVar3.f1359i) {
                                        if ((lVar3.f1356f & 2048) != 0) {
                                            i5++;
                                            if (i5 == 1) {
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
                                    if (i5 == 1) {
                                    }
                                }
                                lVarE = b1.l.e(eVar);
                            }
                        } else {
                            continue;
                        }
                    }
                    lVar2 = lVar2.f1358h;
                }
            }
            k0VarP = k0VarP.r();
            lVar2 = (k0VarP == null || (g1Var = k0VarP.F) == null) ? null : g1Var.f380e;
        }
        return jVar;
    }

    public final l a0() {
        m mVar;
        g1 g1Var;
        boolean z4 = this.f1367q;
        l lVar = l.f1919g;
        if (!z4 || (mVar = ((h) ((w) b1.l.q(this)).getFocusOwner()).f1897h) == null) {
            return lVar;
        }
        if (this == mVar) {
            return l.f1916d;
        }
        if (mVar.f1367q) {
            if (!mVar.f1354d.f1367q) {
                y0.a.b("visitAncestors called on an unattached node");
            }
            h0.l lVar2 = mVar.f1354d.f1358h;
            k0 k0VarP = b1.l.p(mVar);
            while (k0VarP != null) {
                if ((k0VarP.F.f381f.f1357g & 1024) != 0) {
                    while (lVar2 != null) {
                        if ((lVar2.f1356f & 1024) != 0) {
                            h0.l lVarE = lVar2;
                            x.e eVar = null;
                            while (lVarE != null) {
                                if (lVarE instanceof m) {
                                    if (this == ((m) lVarE)) {
                                        return l.f1917e;
                                    }
                                } else if ((lVarE.f1356f & 1024) != 0 && (lVarE instanceof b1.k)) {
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
        }
        return lVar;
    }

    public final void b0() {
        int iOrdinal = a0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new d3.d();
                }
                return;
            }
        }
        p3.n nVar = new p3.n();
        b1.l.n(this, new j0(nVar, this));
        Object obj = nVar.f2530d;
        if (obj == null) {
            p3.g.i("focusProperties");
            throw null;
        }
        if (((j) obj).f1901a) {
            return;
        }
        ((h) ((w) b1.l.q(this)).getFocusOwner()).b(8, true, true);
    }

    public final boolean c0() {
        Trace.beginSection("FocusTransactions:requestFocus");
        try {
            boolean zV = false;
            if (!Z().f1901a) {
                Trace.endSection();
                return false;
            }
            int iOrdinal = d.u(this).ordinal();
            if (iOrdinal == 0) {
                zV = d.v(this);
            } else if (iOrdinal != 1) {
                if (iOrdinal == 2) {
                    zV = true;
                } else if (iOrdinal != 3) {
                    throw new d3.d();
                }
            }
            return zV;
        } finally {
            Trace.endSection();
        }
    }
}
