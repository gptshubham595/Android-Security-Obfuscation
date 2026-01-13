package androidx.compose.ui.focus;

import android.view.KeyEvent;
import androidx.compose.ui.focus.h;
import d1.c1;
import d1.g0;
import d1.k1;
import d1.u0;
import d1.y0;
import i.h0;
import i.j0;
import i0.k;
import java.util.ArrayList;
import n0.q;
import w0.c;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class FocusOwnerImpl implements n0.j {

    /* renamed from: a, reason: collision with root package name */
    private final q f160a;

    /* renamed from: b, reason: collision with root package name */
    private final k1 f161b;

    /* renamed from: d, reason: collision with root package name */
    private final n0.f f163d;

    /* renamed from: f, reason: collision with root package name */
    private h0 f165f;

    /* renamed from: h, reason: collision with root package name */
    private j f167h;

    /* renamed from: i, reason: collision with root package name */
    private boolean f168i;

    /* renamed from: c, reason: collision with root package name */
    private j f162c = new j(m.f215a.b(), null, null, 6, null);

    /* renamed from: e, reason: collision with root package name */
    private final i0.k f164e = new u0() { // from class: androidx.compose.ui.focus.FocusOwnerImpl$modifier$1
        public boolean equals(Object obj) {
            return obj == this;
        }

        @Override // d1.u0
        /* renamed from: h, reason: merged with bridge method [inline-methods] */
        public j f() {
            return this.f173b.x();
        }

        public int hashCode() {
            return this.f173b.x().hashCode();
        }

        @Override // d1.u0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(j jVar) {
        }
    };

    /* renamed from: g, reason: collision with root package name */
    private final j0 f166g = new j0(1);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f169a;

        static {
            int[] iArr = new int[n0.b.values().length];
            try {
                iArr[n0.b.f3553o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[n0.b.f3552n.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[n0.b.f3554p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[n0.b.f3551m.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f169a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ j f170n;

        /* renamed from: o, reason: collision with root package name */
        final /* synthetic */ FocusOwnerImpl f171o;

        /* renamed from: p, reason: collision with root package name */
        final /* synthetic */ u3.l f172p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(j jVar, FocusOwnerImpl focusOwnerImpl, u3.l lVar) {
            super(1);
            this.f170n = jVar;
            this.f171o = focusOwnerImpl;
            this.f172p = lVar;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(j jVar) {
            boolean zBooleanValue;
            if (v3.n.a(jVar, this.f170n)) {
                zBooleanValue = false;
            } else {
                if (v3.n.a(jVar, this.f171o.x())) {
                    throw new IllegalStateException("Focus search landed at the root.");
                }
                zBooleanValue = ((Boolean) this.f172p.i(jVar)).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    }

    public FocusOwnerImpl(q qVar, k1 k1Var) {
        this.f160a = qVar;
        this.f161b = k1Var;
        this.f163d = new n0.f(this, k1Var);
    }

    private final boolean A(KeyEvent keyEvent) {
        long jA = w0.d.a(keyEvent);
        int iB = w0.d.b(keyEvent);
        c.a aVar = w0.c.f5840a;
        if (w0.c.e(iB, aVar.a())) {
            h0 h0Var = this.f165f;
            if (h0Var == null) {
                h0Var = new h0(3);
                this.f165f = h0Var;
            }
            h0Var.l(jA);
        } else if (w0.c.e(iB, aVar.b())) {
            h0 h0Var2 = this.f165f;
            if (h0Var2 == null || !h0Var2.a(jA)) {
                return false;
            }
            h0 h0Var3 = this.f165f;
            if (h0Var3 != null) {
                h0Var3.m(jA);
            }
        }
        return true;
    }

    private final boolean v(boolean z4, boolean z5) {
        y0 y0VarR0;
        if (l() == null) {
            return true;
        }
        if (r() && !z4) {
            return false;
        }
        j jVarL = l();
        h(null);
        if (z5 && jVarL != null) {
            jVarL.A1(r() ? n0.o.f3566o : n0.o.f3564m, n0.o.f3567p);
            int iA = c1.a(1024);
            if (!jVarL.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarZ0 = jVarL.X().Z0();
            g0 g0VarJ = d1.k.j(jVarL);
            while (g0VarJ != null) {
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarZ0 != null) {
                        if ((cVarZ0.X0() & iA) != 0) {
                            x.c cVar = null;
                            k.c cVarH = cVarZ0;
                            while (cVarH != null) {
                                if (cVarH instanceof j) {
                                    ((j) cVarH).A1(n0.o.f3565n, n0.o.f3567p);
                                } else if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                    int i5 = 0;
                                    for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                cVarH = cVarX1;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new x.c(new k.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar.b(cVarX1);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                cVarH = d1.k.h(cVar);
                            }
                        }
                        cVarZ0 = cVarZ0.Z0();
                    }
                }
                g0VarJ = g0VarJ.x0();
                cVarZ0 = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
            }
        }
        return true;
    }

    private final j w() {
        return l.b(this.f162c);
    }

    private final k.c y(d1.j jVar) {
        int iA = c1.a(1024) | c1.a(8192);
        if (!jVar.X().c1()) {
            a1.a.b("visitLocalDescendants called on an unattached node");
        }
        k.c cVarX = jVar.X();
        k.c cVar = null;
        if ((cVarX.S0() & iA) != 0) {
            for (k.c cVarT0 = cVarX.T0(); cVarT0 != null; cVarT0 = cVarT0.T0()) {
                if ((cVarT0.X0() & iA) != 0) {
                    if ((c1.a(1024) & cVarT0.X0()) != 0) {
                        return cVar;
                    }
                    cVar = cVarT0;
                }
            }
        }
        return cVar;
    }

    @Override // n0.j
    public void a() {
        this.f160a.a();
    }

    @Override // n0.j
    public boolean b(androidx.compose.ui.focus.b bVar, o0.g gVar) {
        return this.f160a.b(bVar, gVar);
    }

    @Override // n0.j
    public void c(j jVar) {
        this.f163d.f(jVar);
    }

    @Override // n0.j
    public void d() {
        this.f163d.e();
    }

    @Override // n0.j
    public o0.g e() {
        j jVarW = w();
        if (jVarW != null) {
            return l.d(jVarW);
        }
        return null;
    }

    @Override // n0.j
    public i0.k f() {
        return this.f164e;
    }

    @Override // n0.j
    public void h(j jVar) {
        j jVar2 = this.f167h;
        this.f167h = jVar;
        if (jVar == null || jVar2 != jVar) {
            z(false);
        }
        if (i0.g.f2730c) {
            j0 j0VarO = o();
            Object[] objArr = j0VarO.f2643a;
            int i5 = j0VarO.f2644b;
            for (int i6 = 0; i6 < i5; i6++) {
                ((n0.g) objArr[i6]).b(jVar2, jVar);
            }
        }
    }

    @Override // n0.j
    public boolean i(KeyEvent keyEvent) {
        y0 y0VarR0;
        if (this.f163d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching intercepted soft keyboard event while the focus system is invalidated.");
            return false;
        }
        j jVarB = l.b(this.f162c);
        if (jVarB != null) {
            int iA = c1.a(131072);
            if (!jVarB.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarX = jVarB.X();
            g0 g0VarJ = d1.k.j(jVarB);
            while (g0VarJ != null) {
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarX != null) {
                        if ((cVarX.X0() & iA) != 0) {
                            k.c cVarH = cVarX;
                            x.c cVar = null;
                            while (cVarH != null) {
                                if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                    int i5 = 0;
                                    for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                cVarH = cVarX1;
                                            } else {
                                                if (cVar == null) {
                                                    cVar = new x.c(new k.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar.b(cVarX1);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                cVarH = d1.k.h(cVar);
                            }
                        }
                        cVarX = cVarX.Z0();
                    }
                }
                g0VarJ = g0VarJ.x0();
                cVarX = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
            }
            e.b.a(null);
        }
        return false;
    }

    @Override // n0.j
    public void j(n0.d dVar) {
        this.f163d.g(dVar);
    }

    @Override // n0.j
    public void k() {
        k.b(this.f162c, true, true);
    }

    @Override // n0.j
    public j l() {
        return this.f167h;
    }

    @Override // n0.j
    public Boolean m(int i5, o0.g gVar, u3.l lVar) {
        j jVarW = w();
        if (jVarW != null) {
            h hVarA = l.a(jVarW, i5, this.f161b.getLayoutDirection());
            h.a aVar = h.f201b;
            if (v3.n.a(hVarA, aVar.a())) {
                return null;
            }
            if (v3.n.a(hVarA, aVar.c())) {
                j jVarW2 = w();
                if (jVarW2 != null) {
                    return (Boolean) lVar.i(jVarW2);
                }
                return null;
            }
            if (!v3.n.a(hVarA, aVar.b())) {
                return Boolean.valueOf(hVarA.d(lVar));
            }
        } else {
            jVarW = null;
        }
        return l.e(this.f162c, i5, this.f161b.getLayoutDirection(), gVar, new b(jVarW, this, lVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00e3 A[Catch: all -> 0x001d, TryCatch #0 {all -> 0x001d, blocks: (B:3:0x0009, B:5:0x0012, B:10:0x0020, B:14:0x002a, B:17:0x0038, B:114:0x018e, B:116:0x019c, B:117:0x019f, B:119:0x01ae, B:122:0x01bf, B:126:0x01ca, B:129:0x01d0, B:130:0x01d5, B:150:0x0217, B:131:0x01d9, B:133:0x01e0, B:135:0x01e4, B:137:0x01ee, B:139:0x01f5, B:141:0x01f9, B:143:0x01ff, B:145:0x0208, B:146:0x020c, B:147:0x020f, B:151:0x021c, B:152:0x0221, B:154:0x0227, B:156:0x022d, B:159:0x0238, B:161:0x0240, B:168:0x0257, B:169:0x0259, B:170:0x0269, B:172:0x026d, B:174:0x0271, B:201:0x02d0, B:178:0x027d, B:180:0x0286, B:182:0x028c, B:184:0x0295, B:186:0x029c, B:188:0x02a0, B:189:0x02a5, B:191:0x02ab, B:192:0x02b2, B:194:0x02ba, B:195:0x02bf, B:197:0x02c5, B:198:0x02c8, B:202:0x02db, B:206:0x02eb, B:207:0x02fb, B:209:0x02ff, B:211:0x0303, B:238:0x0362, B:215:0x030f, B:217:0x0318, B:219:0x031e, B:221:0x0327, B:223:0x032e, B:225:0x0332, B:226:0x0337, B:228:0x033d, B:229:0x0344, B:231:0x034c, B:232:0x0351, B:234:0x0357, B:235:0x035a, B:240:0x036f, B:242:0x0376, B:247:0x0389, B:248:0x038b, B:20:0x0040, B:22:0x004e, B:23:0x0051, B:25:0x005b, B:28:0x006c, B:32:0x0077, B:63:0x00d9, B:65:0x00dd, B:35:0x007d, B:37:0x0084, B:39:0x0088, B:41:0x0092, B:43:0x0099, B:45:0x009d, B:47:0x00a3, B:49:0x00ac, B:50:0x00b0, B:51:0x00b3, B:54:0x00bb, B:55:0x00c0, B:56:0x00c5, B:58:0x00cb, B:60:0x00d1, B:66:0x00e3, B:68:0x00f3, B:69:0x00f6, B:71:0x0104, B:74:0x0115, B:78:0x0120, B:109:0x0182, B:111:0x0186, B:81:0x0126, B:83:0x012d, B:85:0x0131, B:87:0x013b, B:89:0x0142, B:91:0x0146, B:93:0x014c, B:95:0x0155, B:96:0x0159, B:97:0x015c, B:100:0x0164, B:101:0x0169, B:102:0x016e, B:104:0x0174, B:106:0x017a), top: B:253:0x0009 }] */
    @Override // n0.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean n(android.view.KeyEvent r17, u3.a r18) {
        /*
            Method dump skipped, instructions count: 917
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.FocusOwnerImpl.n(android.view.KeyEvent, u3.a):boolean");
    }

    @Override // n0.j
    public j0 o() {
        return this.f166g;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v18, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r11v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v23 */
    /* JADX WARN: Type inference failed for: r11v24 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18, types: [x.c] */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21, types: [x.c] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r4v10, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v18, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v20 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v28 */
    /* JADX WARN: Type inference failed for: r4v29 */
    /* JADX WARN: Type inference failed for: r4v30 */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v4, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v45 */
    /* JADX WARN: Type inference failed for: r4v46 */
    /* JADX WARN: Type inference failed for: r4v47 */
    /* JADX WARN: Type inference failed for: r4v48 */
    /* JADX WARN: Type inference failed for: r4v5, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r4v9, types: [i0.k$c] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v21 */
    /* JADX WARN: Type inference failed for: r5v22, types: [x.c] */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v30 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v33 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    @Override // n0.j
    public boolean p(z0.b bVar, u3.a aVar) {
        z0.a aVar2;
        int size;
        y0 y0VarR0;
        d1.l lVarH;
        y0 y0VarR02;
        if (this.f163d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching rotary event while the focus system is invalidated.");
            return false;
        }
        j jVarW = w();
        if (jVarW != null) {
            int iA = c1.a(16384);
            if (!jVarW.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarX = jVarW.X();
            g0 g0VarJ = d1.k.j(jVarW);
            loop0: while (true) {
                if (g0VarJ == null) {
                    lVarH = 0;
                    break;
                }
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarX != null) {
                        if ((cVarX.X0() & iA) != 0) {
                            ?? cVar = 0;
                            lVarH = cVarX;
                            while (lVarH != 0) {
                                if (lVarH instanceof z0.a) {
                                    break loop0;
                                }
                                if ((lVarH.X0() & iA) != 0 && (lVarH instanceof d1.l)) {
                                    k.c cVarX1 = lVarH.x1();
                                    int i5 = 0;
                                    lVarH = lVarH;
                                    cVar = cVar;
                                    while (cVarX1 != null) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i5++;
                                            cVar = cVar;
                                            if (i5 == 1) {
                                                lVarH = cVarX1;
                                            } else {
                                                if (cVar == 0) {
                                                    cVar = new x.c(new k.c[16], 0);
                                                }
                                                if (lVarH != 0) {
                                                    cVar.b(lVarH);
                                                    lVarH = 0;
                                                }
                                                cVar.b(cVarX1);
                                            }
                                        }
                                        cVarX1 = cVarX1.T0();
                                        lVarH = lVarH;
                                        cVar = cVar;
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                lVarH = d1.k.h(cVar);
                            }
                        }
                        cVarX = cVarX.Z0();
                    }
                }
                g0VarJ = g0VarJ.x0();
                cVarX = (g0VarJ == null || (y0VarR02 = g0VarJ.r0()) == null) ? null : y0VarR02.o();
            }
            aVar2 = (z0.a) lVarH;
        } else {
            aVar2 = null;
        }
        if (aVar2 != null) {
            int iA2 = c1.a(16384);
            if (!aVar2.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarZ0 = aVar2.X().Z0();
            g0 g0VarJ2 = d1.k.j(aVar2);
            ArrayList arrayList = null;
            while (g0VarJ2 != null) {
                if ((g0VarJ2.r0().k().S0() & iA2) != 0) {
                    while (cVarZ0 != null) {
                        if ((cVarZ0.X0() & iA2) != 0) {
                            k.c cVarH = cVarZ0;
                            x.c cVar2 = null;
                            while (cVarH != null) {
                                if (cVarH instanceof z0.a) {
                                    if (arrayList == null) {
                                        arrayList = new ArrayList();
                                    }
                                    arrayList.add(cVarH);
                                } else if ((cVarH.X0() & iA2) != 0 && (cVarH instanceof d1.l)) {
                                    int i6 = 0;
                                    for (k.c cVarX12 = ((d1.l) cVarH).x1(); cVarX12 != null; cVarX12 = cVarX12.T0()) {
                                        if ((cVarX12.X0() & iA2) != 0) {
                                            i6++;
                                            if (i6 == 1) {
                                                cVarH = cVarX12;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new x.c(new k.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar2.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar2.b(cVarX12);
                                            }
                                        }
                                    }
                                    if (i6 == 1) {
                                    }
                                }
                                cVarH = d1.k.h(cVar2);
                            }
                        }
                        cVarZ0 = cVarZ0.Z0();
                    }
                }
                g0VarJ2 = g0VarJ2.x0();
                cVarZ0 = (g0VarJ2 == null || (y0VarR0 = g0VarJ2.r0()) == null) ? null : y0VarR0.o();
            }
            if (arrayList != null && arrayList.size() - 1 >= 0) {
                while (true) {
                    int i7 = size - 1;
                    if (((z0.a) arrayList.get(size)).m0(bVar)) {
                        return true;
                    }
                    if (i7 < 0) {
                        break;
                    }
                    size = i7;
                }
            }
            d1.l lVarX = aVar2.X();
            ?? cVar3 = 0;
            while (lVarX != 0) {
                if (lVarX instanceof z0.a) {
                    if (((z0.a) lVarX).m0(bVar)) {
                        return true;
                    }
                } else if ((lVarX.X0() & iA2) != 0 && (lVarX instanceof d1.l)) {
                    k.c cVarX13 = lVarX.x1();
                    int i8 = 0;
                    lVarX = lVarX;
                    cVar3 = cVar3;
                    while (cVarX13 != null) {
                        if ((cVarX13.X0() & iA2) != 0) {
                            i8++;
                            cVar3 = cVar3;
                            if (i8 == 1) {
                                lVarX = cVarX13;
                            } else {
                                if (cVar3 == 0) {
                                    cVar3 = new x.c(new k.c[16], 0);
                                }
                                if (lVarX != 0) {
                                    cVar3.b(lVarX);
                                    lVarX = 0;
                                }
                                cVar3.b(cVarX13);
                            }
                        }
                        cVarX13 = cVarX13.T0();
                        lVarX = lVarX;
                        cVar3 = cVar3;
                    }
                    if (i8 == 1) {
                    }
                }
                lVarX = d1.k.h(cVar3);
            }
            if (((Boolean) aVar.a()).booleanValue()) {
                return true;
            }
            d1.l lVarX2 = aVar2.X();
            ?? cVar4 = 0;
            while (lVarX2 != 0) {
                if (lVarX2 instanceof z0.a) {
                    if (((z0.a) lVarX2).U(bVar)) {
                        return true;
                    }
                } else if ((lVarX2.X0() & iA2) != 0 && (lVarX2 instanceof d1.l)) {
                    k.c cVarX14 = lVarX2.x1();
                    int i9 = 0;
                    lVarX2 = lVarX2;
                    cVar4 = cVar4;
                    while (cVarX14 != null) {
                        if ((cVarX14.X0() & iA2) != 0) {
                            i9++;
                            cVar4 = cVar4;
                            if (i9 == 1) {
                                lVarX2 = cVarX14;
                            } else {
                                if (cVar4 == 0) {
                                    cVar4 = new x.c(new k.c[16], 0);
                                }
                                if (lVarX2 != 0) {
                                    cVar4.b(lVarX2);
                                    lVarX2 = 0;
                                }
                                cVar4.b(cVarX14);
                            }
                        }
                        cVarX14 = cVarX14.T0();
                        lVarX2 = lVarX2;
                        cVar4 = cVar4;
                    }
                    if (i9 == 1) {
                    }
                }
                lVarX2 = d1.k.h(cVar4);
            }
            if (arrayList != null) {
                int size2 = arrayList.size();
                for (int i10 = 0; i10 < size2; i10++) {
                    if (((z0.a) arrayList.get(i10)).U(bVar)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // n0.j
    public boolean q(v0.c cVar, u3.a aVar) {
        y0 y0VarR0;
        if (this.f163d.b()) {
            System.out.println((Object) "FocusRelatedWarning: Dispatching indirect touch event while the focus system is invalidated.");
            return false;
        }
        j jVarW = w();
        if (jVarW != null) {
            int iA = c1.a(2097152);
            if (!jVarW.X().c1()) {
                a1.a.b("visitAncestors called on an unattached node");
            }
            k.c cVarX = jVarW.X();
            g0 g0VarJ = d1.k.j(jVarW);
            while (g0VarJ != null) {
                if ((g0VarJ.r0().k().S0() & iA) != 0) {
                    while (cVarX != null) {
                        if ((cVarX.X0() & iA) != 0) {
                            k.c cVarH = cVarX;
                            x.c cVar2 = null;
                            while (cVarH != null) {
                                if ((cVarH.X0() & iA) != 0 && (cVarH instanceof d1.l)) {
                                    int i5 = 0;
                                    for (k.c cVarX1 = ((d1.l) cVarH).x1(); cVarX1 != null; cVarX1 = cVarX1.T0()) {
                                        if ((cVarX1.X0() & iA) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                cVarH = cVarX1;
                                            } else {
                                                if (cVar2 == null) {
                                                    cVar2 = new x.c(new k.c[16], 0);
                                                }
                                                if (cVarH != null) {
                                                    cVar2.b(cVarH);
                                                    cVarH = null;
                                                }
                                                cVar2.b(cVarX1);
                                            }
                                        }
                                    }
                                    if (i5 == 1) {
                                    }
                                }
                                cVarH = d1.k.h(cVar2);
                            }
                        }
                        cVarX = cVarX.Z0();
                    }
                }
                g0VarJ = g0VarJ.x0();
                cVarX = (g0VarJ == null || (y0VarR0 = g0VarJ.r0()) == null) ? null : y0VarR0.o();
            }
            e.b.a(null);
        }
        return false;
    }

    @Override // n0.j
    public boolean r() {
        return this.f168i;
    }

    @Override // n0.j
    public boolean s(boolean z4, boolean z5, boolean z6, int i5) {
        boolean zV;
        if (z4) {
            zV = v(z4, z5);
        } else {
            int i6 = a.f169a[k.e(this.f162c, i5).ordinal()];
            if (i6 == 1 || i6 == 2 || i6 == 3) {
                zV = false;
            } else {
                if (i6 != 4) {
                    throw new i3.l();
                }
                zV = v(z4, z5);
            }
        }
        if (zV && z6) {
            a();
        }
        return zV;
    }

    @Override // n0.h
    public void t(boolean z4) {
        s(z4, true, true, androidx.compose.ui.focus.b.f174b.c());
    }

    @Override // n0.j
    public n0.n u() {
        return this.f162c.D1();
    }

    public final j x() {
        return this.f162c;
    }

    public void z(boolean z4) {
        if (!((z4 && l() == null) ? false : true)) {
            a1.a.a("Cannot capture focus when the active focus target node is unset");
        }
        this.f168i = z4;
    }
}
