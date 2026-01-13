package v;

import android.util.Log;
import c1.s2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class y1 extends u {

    /* renamed from: x, reason: collision with root package name */
    public static final z3.b0 f3423x = z3.s.a(b0.b.f298g);

    /* renamed from: y, reason: collision with root package name */
    public static final AtomicReference f3424y = new AtomicReference(Boolean.FALSE);

    /* renamed from: a, reason: collision with root package name */
    public final f f3425a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f3426b;

    /* renamed from: c, reason: collision with root package name */
    public w3.n0 f3427c;

    /* renamed from: d, reason: collision with root package name */
    public Throwable f3428d;

    /* renamed from: e, reason: collision with root package name */
    public final ArrayList f3429e;

    /* renamed from: f, reason: collision with root package name */
    public Object f3430f;

    /* renamed from: g, reason: collision with root package name */
    public i.g0 f3431g;

    /* renamed from: h, reason: collision with root package name */
    public final x.e f3432h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f3433i;

    /* renamed from: j, reason: collision with root package name */
    public final ArrayList f3434j;

    /* renamed from: k, reason: collision with root package name */
    public final i.f0 f3435k;

    /* renamed from: l, reason: collision with root package name */
    public final b1.d1 f3436l;

    /* renamed from: m, reason: collision with root package name */
    public final i.f0 f3437m;

    /* renamed from: n, reason: collision with root package name */
    public final i.f0 f3438n;

    /* renamed from: o, reason: collision with root package name */
    public ArrayList f3439o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedHashSet f3440p;

    /* renamed from: q, reason: collision with root package name */
    public w3.g f3441q;

    /* renamed from: r, reason: collision with root package name */
    public a1.d f3442r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f3443s;

    /* renamed from: t, reason: collision with root package name */
    public final z3.b0 f3444t;

    /* renamed from: u, reason: collision with root package name */
    public final w3.p0 f3445u;

    /* renamed from: v, reason: collision with root package name */
    public final h3.i f3446v;

    /* renamed from: w, reason: collision with root package name */
    public final u0 f3447w;

    public y1(h3.i iVar) {
        f fVar = new f(new f0.w(2, this));
        this.f3425a = fVar;
        this.f3426b = new Object();
        this.f3429e = new ArrayList();
        this.f3431g = new i.g0();
        this.f3432h = new x.e(new x[16]);
        this.f3433i = new ArrayList();
        this.f3434j = new ArrayList();
        this.f3435k = new i.f0();
        this.f3436l = new b1.d1(10);
        this.f3437m = new i.f0();
        this.f3438n = new i.f0();
        this.f3444t = z3.s.a(t1.f3359f);
        new b1.m(2);
        w3.p0 p0Var = new w3.p0((w3.n0) iVar.c(w3.q.f3700e));
        p0Var.p(new f0.o(4, this));
        this.f3445u = p0Var;
        this.f3446v = iVar.t(fVar).t(p0Var);
        this.f3447w = new u0(7);
    }

    public static void r(f0.d dVar) {
        try {
            if (dVar.w() instanceof f0.i) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            dVar.c();
        }
    }

    public static final void x(ArrayList arrayList, y1 y1Var, x xVar) {
        arrayList.clear();
        synchronized (y1Var.f3426b) {
            Iterator it = y1Var.f3434j.iterator();
            if (it.hasNext()) {
                ((x0) it.next()).getClass();
                throw null;
            }
        }
    }

    public final void A(Throwable th, x xVar) throws Throwable {
        if (!((Boolean) f3424y.get()).booleanValue() || (th instanceof j)) {
            synchronized (this.f3426b) {
                a1.d dVar = this.f3442r;
                if (dVar != null) {
                    throw ((Throwable) dVar.f37e);
                }
                this.f3442r = new a1.d(16, th);
            }
            throw th;
        }
        synchronized (this.f3426b) {
            try {
                Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
                this.f3433i.clear();
                this.f3432h.g();
                this.f3431g = new i.g0();
                this.f3434j.clear();
                this.f3435k.a();
                this.f3437m.a();
                this.f3442r = new a1.d(16, th);
                if (xVar != null) {
                    C(xVar);
                }
                t();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final boolean B() {
        synchronized (this.f3426b) {
            boolean z4 = true;
            if (this.f3431g.g()) {
                if (this.f3432h.f3743f == 0 && !u() && this.f3435k.f1503e == 0) {
                    z4 = false;
                }
                return z4;
            }
            List listW = w();
            x.g gVar = new x.g(this.f3431g);
            this.f3431g = new i.g0();
            try {
                int size = listW.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ((x) listW.get(i4)).x(gVar);
                    if (((t1) this.f3444t.getValue()).compareTo(t1.f3358e) <= 0) {
                        break;
                    }
                }
                synchronized (this.f3426b) {
                    if (t() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    if (this.f3432h.f3743f == 0 && !u() && this.f3435k.f1503e == 0) {
                        z4 = false;
                    }
                }
                return z4;
            } catch (Throwable th) {
                synchronized (this.f3426b) {
                    i.g0 g0Var = this.f3431g;
                    g0Var.getClass();
                    Iterator<E> it = gVar.iterator();
                    while (it.hasNext()) {
                        g0Var.j(it.next());
                    }
                    throw th;
                }
            }
        }
    }

    public final void C(x xVar) {
        ArrayList arrayList = this.f3439o;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.f3439o = arrayList;
        }
        if (!arrayList.contains(xVar)) {
            arrayList.add(xVar);
        }
        if (this.f3429e.remove(xVar)) {
            this.f3430f = null;
        }
    }

    public final Object D(s2 s2Var) throws Throwable {
        Object objM;
        x1 x1Var = new x1(this, null);
        h3.i iVar = s2Var.f1845e;
        p3.g.b(iVar);
        v0 v0Var = (v0) iVar.c(u0.f3364e);
        if (v0Var == null) {
            throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
        }
        v1 v1Var = new v1(this, x1Var, v0Var, null);
        p3.g.b(iVar);
        f fVar = this.f3425a;
        fVar.getClass();
        h3.i iVarT = iVar.t(fVar);
        w3.u.c(iVarT);
        i3.a aVar = i3.a.f1753d;
        d3.n nVar = d3.n.f1059a;
        if (iVarT == iVar) {
            b4.r rVar = new b4.r(iVarT, s2Var);
            objM = r3.a.L(rVar, rVar, v1Var);
        } else {
            h3.e eVar = h3.e.f1456d;
            if (p3.g.a(iVarT.c(eVar), iVar.c(eVar))) {
                w3.g1 g1Var = new w3.g1(iVarT, s2Var);
                h3.i iVar2 = g1Var.f3648f;
                Object objL = b4.a.l(iVar2, null);
                try {
                    Object objL2 = r3.a.L(g1Var, g1Var, v1Var);
                    b4.a.g(iVar2, objL);
                    objM = objL2;
                } catch (Throwable th) {
                    b4.a.g(iVar2, objL);
                    throw th;
                }
            } else {
                w3.y yVar = new w3.y(iVarT, s2Var);
                try {
                    b4.a.h(r3.a.D(r3.a.n(yVar, yVar, v1Var)), nVar);
                    AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = w3.y.f3732h;
                    while (true) {
                        int i4 = atomicIntegerFieldUpdater.get(yVar);
                        if (i4 != 0) {
                            if (i4 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objM = w3.u.m(w3.u0.f3725d.get(yVar));
                            if (objM instanceof w3.m) {
                                throw ((w3.m) objM).f3690a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(yVar, 0, 1)) {
                            objM = aVar;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    yVar.n(r3.a.o(th2));
                    throw th2;
                }
            }
        }
        if (objM != aVar) {
            objM = nVar;
        }
        return objM == aVar ? objM : nVar;
    }

    @Override // v.u
    public final void a(x xVar, o3.e eVar) throws Throwable {
        t1 t1Var;
        boolean zContains;
        f0.d dVarC;
        boolean z4 = xVar.f3408w.F;
        synchronized (this.f3426b) {
            t1 t1Var2 = (t1) this.f3444t.getValue();
            t1Var = t1.f3358e;
            zContains = t1Var2.compareTo(t1Var) > 0 ? true ^ w().contains(xVar) : true;
        }
        try {
            f0.o oVar = new f0.o(3, xVar);
            s1 s1Var = new s1(0, xVar, null);
            f0.h hVarK = f0.p.k();
            f0.d dVar = hVarK instanceof f0.d ? (f0.d) hVarK : null;
            if (dVar == null || (dVarC = dVar.C(oVar, s1Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                f0.h hVarJ = dVarC.j();
                try {
                    xVar.j(eVar);
                    synchronized (this.f3426b) {
                        if (((t1) this.f3444t.getValue()).compareTo(t1Var) > 0 && !w().contains(xVar)) {
                            this.f3429e.add(xVar);
                            this.f3430f = null;
                        }
                    }
                    if (!z4) {
                        f0.p.k().m();
                    }
                    try {
                        synchronized (this.f3426b) {
                            ArrayList arrayList = this.f3434j;
                            if (arrayList.size() > 0) {
                                ((x0) arrayList.get(0)).getClass();
                                throw null;
                            }
                        }
                        try {
                            xVar.d();
                            xVar.f();
                            if (z4) {
                                return;
                            }
                            f0.p.k().m();
                        } catch (Throwable th) {
                            A(th, null);
                        }
                    } catch (Throwable th2) {
                        A(th2, xVar);
                    }
                } finally {
                    f0.h.q(hVarJ);
                }
            } finally {
                r(dVarC);
            }
        } catch (Throwable th3) {
            if (zContains) {
                synchronized (this.f3426b) {
                }
            }
            A(th3, xVar);
        }
    }

    @Override // v.u
    public final boolean c() {
        return ((Boolean) f3424y.get()).booleanValue();
    }

    @Override // v.u
    public final boolean d() {
        return false;
    }

    @Override // v.u
    public final boolean e() {
        return false;
    }

    @Override // v.u
    public final long f() {
        return 1000;
    }

    @Override // v.u
    public final t g() {
        return null;
    }

    @Override // v.u
    public final h3.i i() {
        return this.f3446v;
    }

    @Override // v.u
    public final void j(x xVar) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        w3.f fVarT;
        synchronized (this.f3426b) {
            if (this.f3432h.h(xVar)) {
                fVarT = null;
            } else {
                this.f3432h.b(xVar);
                fVarT = t();
            }
        }
        if (fVarT != null) {
            ((w3.g) fVarT).n(d3.n.f1059a);
        }
    }

    @Override // v.u
    public final w0 k(x0 x0Var) {
        w0 w0Var;
        synchronized (this.f3426b) {
            w0Var = (w0) this.f3437m.j(x0Var);
        }
        return w0Var;
    }

    @Override // v.u
    public final void n(x xVar) {
        synchronized (this.f3426b) {
            try {
                LinkedHashSet linkedHashSet = this.f3440p;
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet();
                    this.f3440p = linkedHashSet;
                }
                linkedHashSet.add(xVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // v.u
    public final void q(x xVar) {
        synchronized (this.f3426b) {
            if (this.f3429e.remove(xVar)) {
                this.f3430f = null;
            }
            this.f3432h.j(xVar);
            this.f3433i.remove(xVar);
        }
    }

    public final void s() {
        synchronized (this.f3426b) {
            if (((t1) this.f3444t.getValue()).compareTo(t1.f3361h) >= 0) {
                z3.b0 b0Var = this.f3444t;
                t1 t1Var = t1.f3358e;
                b0Var.getClass();
                b0Var.i(null, t1Var);
            }
        }
        this.f3445u.a(null);
    }

    public final w3.f t() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        z3.b0 b0Var = this.f3444t;
        int iCompareTo = ((t1) b0Var.getValue()).compareTo(t1.f3358e);
        ArrayList arrayList = this.f3434j;
        ArrayList arrayList2 = this.f3433i;
        x.e eVar = this.f3432h;
        if (iCompareTo <= 0) {
            for (x xVar : w()) {
            }
            this.f3429e.clear();
            this.f3430f = e3.u.f1130d;
            this.f3431g = new i.g0();
            eVar.g();
            arrayList2.clear();
            arrayList.clear();
            this.f3439o = null;
            w3.g gVar = this.f3441q;
            if (gVar != null) {
                gVar.m(null);
            }
            this.f3441q = null;
            this.f3442r = null;
            return null;
        }
        a1.d dVar = this.f3442r;
        t1 t1Var = t1.f3362i;
        t1 t1Var2 = t1.f3359f;
        if (dVar == null) {
            if (this.f3427c == null) {
                this.f3431g = new i.g0();
                eVar.g();
                if (u()) {
                    t1Var2 = t1.f3360g;
                }
            } else {
                t1Var2 = (eVar.f3743f == 0 && !this.f3431g.h() && arrayList2.isEmpty() && arrayList.isEmpty() && !u() && this.f3435k.f1503e == 0) ? t1.f3361h : t1Var;
            }
        }
        b0Var.getClass();
        b0Var.i(null, t1Var2);
        if (t1Var2 != t1Var) {
            return null;
        }
        w3.g gVar2 = this.f3441q;
        this.f3441q = null;
        return gVar2;
    }

    public final boolean u() {
        return !this.f3443s && (this.f3425a.f3191g.get() & 134217727) > 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v() {
        /*
            r2 = this;
            java.lang.Object r0 = r2.f3426b
            monitor-enter(r0)
            i.g0 r1 = r2.f3431g     // Catch: java.lang.Throwable -> L1b
            boolean r1 = r1.h()     // Catch: java.lang.Throwable -> L1b
            if (r1 != 0) goto L1d
            x.e r1 = r2.f3432h     // Catch: java.lang.Throwable -> L1b
            int r1 = r1.f3743f     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L12
            goto L1d
        L12:
            boolean r1 = r2.u()     // Catch: java.lang.Throwable -> L1b
            if (r1 == 0) goto L19
            goto L1d
        L19:
            r1 = 0
            goto L1e
        L1b:
            r1 = move-exception
            goto L20
        L1d:
            r1 = 1
        L1e:
            monitor-exit(r0)
            return r1
        L20:
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: v.y1.v():boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    public final List w() {
        ?? r02 = this.f3430f;
        if (r02 != 0) {
            return r02;
        }
        ArrayList arrayList = this.f3429e;
        List arrayList2 = arrayList.isEmpty() ? e3.u.f1130d : new ArrayList(arrayList);
        this.f3430f = arrayList2;
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x0139, code lost:
    
        r3 = r10.size();
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x013e, code lost:
    
        if (r4 >= r3) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0148, code lost:
    
        if (((d3.h) r10.get(r4)).f1053e == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x014a, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x014d, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015b, code lost:
    
        if (r8 >= r4) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x015d, code lost:
    
        r11 = (d3.h) r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0165, code lost:
    
        if (r11.f1053e != null) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0167, code lost:
    
        r11 = (v.x0) r11.f1052d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x016e, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0171, code lost:
    
        r4 = r17.f3426b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0173, code lost:
    
        monitor-enter(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0174, code lost:
    
        e3.s.X(r17.f3434j, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0179, code lost:
    
        monitor-exit(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x017a, code lost:
    
        r3 = new java.util.ArrayList(r10.size());
        r4 = r10.size();
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0188, code lost:
    
        if (r8 >= r4) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x018a, code lost:
    
        r11 = r10.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0193, code lost:
    
        if (((d3.h) r11).f1053e == null) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0195, code lost:
    
        r3.add(r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0198, code lost:
    
        r8 = r8 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x019b, code lost:
    
        r10 = r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List y(java.util.List r18, i.g0 r19) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: v.y1.y(java.util.List, i.g0):java.util.List");
    }

    public final x z(x xVar, i.g0 g0Var) {
        f0.d dVarC;
        if (xVar.f3408w.F || xVar.f3409x == 3) {
            return null;
        }
        LinkedHashSet linkedHashSet = this.f3440p;
        if (linkedHashSet == null || !linkedHashSet.contains(xVar)) {
            f0.o oVar = new f0.o(3, xVar);
            s1 s1Var = new s1(0, xVar, g0Var);
            f0.h hVarK = f0.p.k();
            f0.d dVar = hVarK instanceof f0.d ? (f0.d) hVarK : null;
            if (dVar == null || (dVarC = dVar.C(oVar, s1Var)) == null) {
                throw new IllegalStateException("Cannot create a mutable snapshot of an read-only snapshot");
            }
            try {
                f0.h hVarJ = dVarC.j();
                if (g0Var != null) {
                    try {
                        if (g0Var.h()) {
                            g0.b bVar = new g0.b(1, g0Var, xVar);
                            q qVar = xVar.f3408w;
                            if (qVar.F) {
                                s.c("Preparing a composition while composing is not supported");
                            }
                            qVar.F = true;
                            try {
                                bVar.a();
                                qVar.F = false;
                            } catch (Throwable th) {
                                qVar.F = false;
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        f0.h.q(hVarJ);
                        throw th2;
                    }
                }
                boolean zW = xVar.w();
                f0.h.q(hVarJ);
                if (zW) {
                    return xVar;
                }
            } finally {
                r(dVarC);
            }
        }
        return null;
    }

    @Override // v.u
    public final void l(Set set) {
    }
}
