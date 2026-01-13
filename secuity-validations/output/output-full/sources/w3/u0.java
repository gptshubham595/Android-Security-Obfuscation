package w3;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public class u0 implements n0, z0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3725d = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_state$volatile");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3726e = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public u0(boolean z4) {
        this._state$volatile = z4 ? u.f3724j : u.f3723i;
    }

    public static k O(b4.k kVar) {
        while (kVar.i()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b4.k.f617e;
            b4.k kVarF = kVar.f();
            if (kVarF == null) {
                Object obj = atomicReferenceFieldUpdater.get(kVar);
                while (true) {
                    kVar = (b4.k) obj;
                    if (!kVar.i()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(kVar);
                }
            } else {
                kVar = kVarF;
            }
        }
        while (true) {
            kVar = kVar.h();
            if (!kVar.i()) {
                if (kVar instanceof k) {
                    return (k) kVar;
                }
                if (kVar instanceof w0) {
                    return null;
                }
            }
        }
    }

    public static String V(Object obj) {
        if (!(obj instanceof t0)) {
            return obj instanceof k0 ? ((k0) obj).b() ? "Active" : "New" : obj instanceof m ? "Cancelled" : "Completed";
        }
        t0 t0Var = (t0) obj;
        return t0Var.e() ? "Cancelling" : t0.f3711e.get(t0Var) != 0 ? "Completing" : "Active";
    }

    public boolean A(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return w(th) && F();
    }

    public final void B(k0 k0Var, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3726e;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        if (jVar != null) {
            jVar.a();
            atomicReferenceFieldUpdater.set(this, x0.f3731d);
        }
        d3.d dVar = null;
        m mVar = obj instanceof m ? (m) obj : null;
        Throwable th = mVar != null ? mVar.f3690a : null;
        if (k0Var instanceof r0) {
            try {
                ((r0) k0Var).l(th);
                return;
            } catch (Throwable th2) {
                J(new d3.d("Exception in completion handler " + k0Var + " for " + this, th2));
                return;
            }
        }
        w0 w0VarD = k0Var.d();
        if (w0VarD != null) {
            w0VarD.e(new b4.i(1), 1);
            Object obj2 = b4.k.f616d.get(w0VarD);
            p3.g.c(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (b4.k kVarH = (b4.k) obj2; !kVarH.equals(w0VarD); kVarH = kVarH.h()) {
                if (kVarH instanceof r0) {
                    try {
                        ((r0) kVarH).l(th);
                    } catch (Throwable th3) {
                        if (dVar != null) {
                            r3.a.g(dVar, th3);
                        } else {
                            dVar = new d3.d("Exception in completion handler " + kVarH + " for " + this, th3);
                        }
                    }
                }
            }
            if (dVar != null) {
                J(dVar);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v11, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r1v7, types: [java.lang.Throwable] */
    public final Throwable C(Object obj) {
        CancellationException cancellationExceptionC;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        u0 u0Var = (u0) ((z0) obj);
        Object obj2 = f3725d.get(u0Var);
        if (obj2 instanceof t0) {
            cancellationExceptionC = ((t0) obj2).c();
        } else if (obj2 instanceof m) {
            cancellationExceptionC = ((m) obj2).f3690a;
        } else {
            if (obj2 instanceof k0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj2).toString());
            }
            cancellationExceptionC = null;
        }
        CancellationException cancellationException = cancellationExceptionC instanceof CancellationException ? cancellationExceptionC : null;
        return cancellationException == null ? new o0("Parent job is ".concat(V(obj2)), cancellationExceptionC, u0Var) : cancellationException;
    }

    public final Object D(t0 t0Var, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Throwable thE;
        m mVar = obj instanceof m ? (m) obj : null;
        Throwable th = mVar != null ? mVar.f3690a : null;
        synchronized (t0Var) {
            t0Var.e();
            ArrayList arrayListF = t0Var.f(th);
            thE = E(t0Var, arrayListF);
            if (thE != null && arrayListF.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListF.size()));
                int size = arrayListF.size();
                int i4 = 0;
                while (i4 < size) {
                    Object obj2 = arrayListF.get(i4);
                    i4++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != thE && th2 != thE && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        r3.a.g(thE, th2);
                    }
                }
            }
        }
        if (thE != null && thE != th) {
            obj = new m(thE, false);
        }
        if (thE != null && (y(thE) || I(thE))) {
            p3.g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            m.f3689b.compareAndSet((m) obj, 0, 1);
        }
        Q(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3725d;
        Object l0Var = obj instanceof k0 ? new l0((k0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, t0Var, l0Var) && atomicReferenceFieldUpdater.get(this) == t0Var) {
        }
        B(t0Var, obj);
        return obj;
    }

    public final Throwable E(t0 t0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (t0Var.e()) {
                return new o0(z(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (i5 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i5);
            i5++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof e1) {
            int size2 = arrayList.size();
            while (true) {
                if (i4 >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i4);
                i4++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof e1)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean F() {
        return true;
    }

    public boolean G() {
        return false;
    }

    public final w0 H(k0 k0Var) {
        w0 w0VarD = k0Var.d();
        if (w0VarD != null) {
            return w0VarD;
        }
        if (k0Var instanceof c0) {
            return new w0();
        }
        if (k0Var instanceof r0) {
            T((r0) k0Var);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + k0Var).toString());
    }

    public boolean I(Throwable th) {
        return false;
    }

    public final void K(n0 n0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3726e;
        x0 x0Var = x0.f3731d;
        if (n0Var == null) {
            atomicReferenceFieldUpdater.set(this, x0Var);
            return;
        }
        n0Var.h();
        j jVarO = n0Var.o(this);
        atomicReferenceFieldUpdater.set(this, jVarO);
        if (f3725d.get(this) instanceof k0) {
            return;
        }
        jVarO.a();
        atomicReferenceFieldUpdater.set(this, x0Var);
    }

    public final b0 L(boolean z4, r0 r0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x0 x0Var;
        boolean z5;
        boolean zE;
        r0Var.f3701g = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f3725d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z6 = obj instanceof c0;
            x0Var = x0.f3731d;
            z5 = true;
            if (!z6) {
                if (!(obj instanceof k0)) {
                    z5 = false;
                    break;
                }
                k0 k0Var = (k0) obj;
                w0 w0VarD = k0Var.d();
                if (w0VarD == null) {
                    T((r0) obj);
                } else {
                    if (r0Var.k()) {
                        t0 t0Var = k0Var instanceof t0 ? (t0) k0Var : null;
                        Throwable thC = t0Var != null ? t0Var.c() : null;
                        if (thC == null) {
                            zE = w0VarD.e(r0Var, 5);
                        } else if (z4) {
                            r0Var.l(thC);
                            return x0Var;
                        }
                    } else {
                        zE = w0VarD.e(r0Var, 1);
                    }
                    if (zE) {
                        break;
                    }
                }
            } else {
                c0 c0Var = (c0) obj;
                if (c0Var.f3653d) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, r0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                S(c0Var);
            }
        }
        if (z5) {
            return r0Var;
        }
        if (z4) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            m mVar = obj2 instanceof m ? (m) obj2 : null;
            r0Var.l(mVar != null ? mVar.f3690a : null);
        }
        return x0Var;
    }

    public boolean M() {
        return this instanceof c;
    }

    public final Object N(Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Object objW;
        do {
            objW = W(f3725d.get(this), obj);
            if (objW == u.f3718d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                m mVar = obj instanceof m ? (m) obj : null;
                throw new IllegalStateException(str, mVar != null ? mVar.f3690a : null);
            }
        } while (objW == u.f3720f);
        return objW;
    }

    public final void P(w0 w0Var, Throwable th) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        w0Var.e(new b4.i(4), 4);
        Object obj = b4.k.f616d.get(w0Var);
        p3.g.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        d3.d dVar = null;
        for (b4.k kVarH = (b4.k) obj; !kVarH.equals(w0Var); kVarH = kVarH.h()) {
            if ((kVarH instanceof r0) && ((r0) kVarH).k()) {
                try {
                    ((r0) kVarH).l(th);
                } catch (Throwable th2) {
                    if (dVar != null) {
                        r3.a.g(dVar, th2);
                    } else {
                        dVar = new d3.d("Exception in completion handler " + kVarH + " for " + this, th2);
                    }
                }
            }
        }
        if (dVar != null) {
            J(dVar);
        }
        y(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [w3.j0] */
    public final void S(c0 c0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w0 w0Var = new w0();
        if (!c0Var.f3653d) {
            w0Var = new j0(w0Var);
        }
        do {
            atomicReferenceFieldUpdater = f3725d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0Var, w0Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c0Var);
    }

    public final void T(r0 r0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w0 w0Var = new w0();
        r0Var.getClass();
        b4.k.f617e.set(w0Var, r0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = b4.k.f616d;
        atomicReferenceFieldUpdater2.set(w0Var, r0Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(r0Var) == r0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(r0Var, r0Var, w0Var)) {
                    if (atomicReferenceFieldUpdater2.get(r0Var) != r0Var) {
                        break;
                    }
                }
                w0Var.g(r0Var);
                break loop0;
            }
            break;
        }
        b4.k kVarH = r0Var.h();
        do {
            atomicReferenceFieldUpdater = f3725d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, r0Var, kVarH)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == r0Var);
    }

    public final int U(Object obj) {
        boolean z4 = obj instanceof c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3725d;
        if (z4) {
            if (((c0) obj).f3653d) {
                return 0;
            }
            c0 c0Var = u.f3724j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            R();
            return 1;
        }
        if (!(obj instanceof j0)) {
            return 0;
        }
        w0 w0Var = ((j0) obj).f3681d;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, w0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        R();
        return 1;
    }

    public final Object W(Object obj, Object obj2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!(obj instanceof k0)) {
            return u.f3718d;
        }
        if (((obj instanceof c0) || (obj instanceof r0)) && !(obj instanceof k) && !(obj2 instanceof m)) {
            k0 k0Var = (k0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3725d;
            Object l0Var = obj2 instanceof k0 ? new l0((k0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, k0Var, l0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != k0Var) {
                    return u.f3720f;
                }
            }
            Q(obj2);
            B(k0Var, obj2);
            return obj2;
        }
        k0 k0Var2 = (k0) obj;
        w0 w0VarH = H(k0Var2);
        if (w0VarH == null) {
            return u.f3720f;
        }
        t0 t0Var = k0Var2 instanceof t0 ? (t0) k0Var2 : null;
        if (t0Var == null) {
            t0Var = new t0(w0VarH, null);
        }
        synchronized (t0Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = t0.f3711e;
            if (atomicIntegerFieldUpdater.get(t0Var) != 0) {
                return u.f3718d;
            }
            atomicIntegerFieldUpdater.set(t0Var, 1);
            if (t0Var != k0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3725d;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, k0Var2, t0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != k0Var2) {
                        return u.f3720f;
                    }
                }
            }
            boolean zE = t0Var.e();
            m mVar = obj2 instanceof m ? (m) obj2 : null;
            if (mVar != null) {
                t0Var.a(mVar.f3690a);
            }
            Throwable thC = zE ? null : t0Var.c();
            if (thC != null) {
                P(w0VarH, thC);
            }
            k kVarO = O(w0VarH);
            if (kVarO != null && X(t0Var, kVarO, obj2)) {
                return u.f3719e;
            }
            w0VarH.e(new b4.i(2), 2);
            k kVarO2 = O(w0VarH);
            return (kVarO2 == null || !X(t0Var, kVarO2, obj2)) ? D(t0Var, obj2) : u.f3719e;
        }
    }

    public final boolean X(t0 t0Var, k kVar, Object obj) {
        while (u.h(kVar.f3682h, false, new s0(this, t0Var, kVar, obj)) == x0.f3731d) {
            kVar = O(kVar);
            if (kVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // w3.n0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new o0(z(), null, this);
        }
        x(cancellationException);
    }

    @Override // w3.n0
    public boolean b() {
        Object obj = f3725d.get(this);
        return (obj instanceof k0) && ((k0) obj).b();
    }

    @Override // h3.i
    public final h3.g c(h3.h hVar) {
        return r3.a.w(this, hVar);
    }

    @Override // w3.n0
    public final b0 d(boolean z4, boolean z5, q0 q0Var) {
        return L(z5, z4 ? new m0(q0Var) : new i(2, q0Var));
    }

    @Override // w3.n0
    public final CancellationException g() {
        CancellationException cancellationException;
        Object obj = f3725d.get(this);
        if (!(obj instanceof t0)) {
            if (obj instanceof k0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof m)) {
                return new o0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((m) obj).f3690a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new o0(z(), th, this) : cancellationException;
        }
        Throwable thC = ((t0) obj).c();
        if (thC == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thC instanceof CancellationException ? (CancellationException) thC : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = z();
        }
        return new o0(strConcat, thC, this);
    }

    @Override // h3.g
    public final h3.h getKey() {
        return q.f3700e;
    }

    @Override // w3.n0
    public final boolean h() {
        int iU;
        do {
            iU = U(f3725d.get(this));
            if (iU == 0) {
                return false;
            }
        } while (iU != 1);
        return true;
    }

    @Override // w3.n0
    public final Object k(a4.j jVar) {
        Object obj;
        d3.n nVar;
        do {
            obj = f3725d.get(this);
            boolean z4 = obj instanceof k0;
            nVar = d3.n.f1059a;
            if (!z4) {
                h3.i iVar = jVar.f1845e;
                p3.g.b(iVar);
                u.c(iVar);
                return nVar;
            }
        } while (U(obj) < 0);
        g gVar = new g(1, r3.a.D(jVar));
        gVar.r();
        int i4 = 1;
        gVar.u(new e(i4, u.h(this, true, new i(i4, gVar))));
        Object objQ = gVar.q();
        i3.a aVar = i3.a.f1753d;
        if (objQ != aVar) {
            objQ = nVar;
        }
        return objQ == aVar ? objQ : nVar;
    }

    @Override // w3.n0
    public final j o(u0 u0Var) {
        k kVar = new k(u0Var);
        kVar.f3701g = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3725d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof c0) {
                c0 c0Var = (c0) obj;
                if (c0Var.f3653d) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, kVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                S(c0Var);
            } else {
                boolean z4 = obj instanceof k0;
                x0 x0Var = x0.f3731d;
                if (!z4) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    m mVar = obj2 instanceof m ? (m) obj2 : null;
                    kVar.l(mVar != null ? mVar.f3690a : null);
                    return x0Var;
                }
                w0 w0VarD = ((k0) obj).d();
                if (w0VarD == null) {
                    T((r0) obj);
                } else if (!w0VarD.e(kVar, 7)) {
                    boolean zE = w0VarD.e(kVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof t0) {
                        thC = ((t0) obj3).c();
                    } else {
                        m mVar2 = obj3 instanceof m ? (m) obj3 : null;
                        if (mVar2 != null) {
                            thC = mVar2.f3690a;
                        }
                    }
                    kVar.l(thC);
                    if (zE) {
                        break loop0;
                    }
                    return x0Var;
                }
            }
        }
        return kVar;
    }

    @Override // w3.n0
    public final b0 p(o3.c cVar) {
        return L(true, new i(2, cVar));
    }

    @Override // h3.i
    public final h3.i q(h3.h hVar) {
        return r3.a.F(this, hVar);
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // h3.i
    public final h3.i t(h3.i iVar) {
        return r3.a.G(this, iVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + V(f3725d.get(this)) + '}');
        sb.append('@');
        sb.append(u.e(this));
        return sb.toString();
    }

    public void v(Object obj) {
        u(obj);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0064, code lost:
    
        r0 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e A[PHI: r0
      0x003e: PHI (r0v1 java.lang.Object) = (r0v0 java.lang.Object), (r0v13 java.lang.Object) binds: [B:3:0x0008, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: w3.u0.w(java.lang.Object):boolean");
    }

    public void x(CancellationException cancellationException) {
        w(cancellationException);
    }

    public final boolean y(Throwable th) {
        if (M()) {
            return true;
        }
        boolean z4 = th instanceof CancellationException;
        j jVar = (j) f3726e.get(this);
        return (jVar == null || jVar == x0.f3731d) ? z4 : jVar.c(th) || z4;
    }

    public String z() {
        return "Job was cancelled";
    }

    public void R() {
    }

    public void J(d3.d dVar) {
        throw dVar;
    }

    public void Q(Object obj) {
    }

    public void u(Object obj) {
    }
}
