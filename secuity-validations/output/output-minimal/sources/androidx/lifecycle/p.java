package androidx.lifecycle;

import androidx.lifecycle.k;
import h.b;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class p extends k {

    /* renamed from: k, reason: collision with root package name */
    public static final a f1144k = new a(null);

    /* renamed from: b, reason: collision with root package name */
    private final boolean f1145b;

    /* renamed from: c, reason: collision with root package name */
    private h.a f1146c;

    /* renamed from: d, reason: collision with root package name */
    private k.b f1147d;

    /* renamed from: e, reason: collision with root package name */
    private final WeakReference f1148e;

    /* renamed from: f, reason: collision with root package name */
    private int f1149f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1150g;

    /* renamed from: h, reason: collision with root package name */
    private boolean f1151h;

    /* renamed from: i, reason: collision with root package name */
    private ArrayList f1152i;

    /* renamed from: j, reason: collision with root package name */
    private final f4.s f1153j;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final k.b a(k.b bVar, k.b bVar2) {
            v3.n.e(bVar, "state1");
            return (bVar2 == null || bVar2.compareTo(bVar) >= 0) ? bVar : bVar2;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        private k.b f1154a;

        /* renamed from: b, reason: collision with root package name */
        private m f1155b;

        public b(n nVar, k.b bVar) {
            v3.n.e(bVar, "initialState");
            v3.n.b(nVar);
            this.f1155b = s.f(nVar);
            this.f1154a = bVar;
        }

        public final void a(o oVar, k.a aVar) {
            v3.n.e(aVar, "event");
            k.b bVarB = aVar.b();
            this.f1154a = p.f1144k.a(this.f1154a, bVarB);
            m mVar = this.f1155b;
            v3.n.b(oVar);
            mVar.n(oVar, aVar);
            this.f1154a = bVarB;
        }

        public final k.b b() {
            return this.f1154a;
        }
    }

    private p(o oVar, boolean z4) {
        this.f1145b = z4;
        this.f1146c = new h.a();
        k.b bVar = k.b.f1122n;
        this.f1147d = bVar;
        this.f1152i = new ArrayList();
        this.f1148e = new WeakReference(oVar);
        this.f1153j = f4.h0.a(bVar);
    }

    private final void d(o oVar) {
        Iterator itDescendingIterator = this.f1146c.descendingIterator();
        v3.n.d(itDescendingIterator, "descendingIterator(...)");
        while (itDescendingIterator.hasNext() && !this.f1151h) {
            Map.Entry entry = (Map.Entry) itDescendingIterator.next();
            v3.n.b(entry);
            n nVar = (n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f1147d) > 0 && !this.f1151h && this.f1146c.contains(nVar)) {
                k.a aVarA = k.a.Companion.a(bVar.b());
                if (aVarA == null) {
                    throw new IllegalStateException("no event down from " + bVar.b());
                }
                l(aVarA.b());
                bVar.a(oVar, aVarA);
                k();
            }
        }
    }

    private final k.b e(n nVar) {
        b bVar;
        Map.Entry entryI = this.f1146c.i(nVar);
        k.b bVar2 = null;
        k.b bVarB = (entryI == null || (bVar = (b) entryI.getValue()) == null) ? null : bVar.b();
        if (!this.f1152i.isEmpty()) {
            bVar2 = (k.b) this.f1152i.get(r0.size() - 1);
        }
        a aVar = f1144k;
        return aVar.a(aVar.a(this.f1147d, bVarB), bVar2);
    }

    private final void f(String str) {
        if (!this.f1145b || r.a()) {
            return;
        }
        throw new IllegalStateException(("Method " + str + " must be called on the main thread").toString());
    }

    private final void g(o oVar) {
        b.d dVarC = this.f1146c.c();
        v3.n.d(dVarC, "iteratorWithAdditions(...)");
        while (dVarC.hasNext() && !this.f1151h) {
            Map.Entry entry = (Map.Entry) dVarC.next();
            n nVar = (n) entry.getKey();
            b bVar = (b) entry.getValue();
            while (bVar.b().compareTo(this.f1147d) < 0 && !this.f1151h && this.f1146c.contains(nVar)) {
                l(bVar.b());
                k.a aVarB = k.a.Companion.b(bVar.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar.b());
                }
                bVar.a(oVar, aVarB);
                k();
            }
        }
    }

    private final boolean i() {
        if (this.f1146c.size() == 0) {
            return true;
        }
        Map.Entry entryA = this.f1146c.a();
        v3.n.b(entryA);
        k.b bVarB = ((b) entryA.getValue()).b();
        Map.Entry entryD = this.f1146c.d();
        v3.n.b(entryD);
        k.b bVarB2 = ((b) entryD.getValue()).b();
        return bVarB == bVarB2 && this.f1147d == bVarB2;
    }

    private final void j(k.b bVar) {
        if (this.f1147d == bVar) {
            return;
        }
        q.a((o) this.f1148e.get(), this.f1147d, bVar);
        this.f1147d = bVar;
        if (this.f1150g || this.f1149f != 0) {
            this.f1151h = true;
            return;
        }
        this.f1150g = true;
        n();
        this.f1150g = false;
        if (this.f1147d == k.b.f1121m) {
            this.f1146c = new h.a();
        }
    }

    private final void k() {
        this.f1152i.remove(r0.size() - 1);
    }

    private final void l(k.b bVar) {
        this.f1152i.add(bVar);
    }

    private final void n() {
        o oVar = (o) this.f1148e.get();
        if (oVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f1151h = false;
            k.b bVar = this.f1147d;
            Map.Entry entryA = this.f1146c.a();
            v3.n.b(entryA);
            if (bVar.compareTo(((b) entryA.getValue()).b()) < 0) {
                d(oVar);
            }
            Map.Entry entryD = this.f1146c.d();
            if (!this.f1151h && entryD != null && this.f1147d.compareTo(((b) entryD.getValue()).b()) > 0) {
                g(oVar);
            }
        }
        this.f1151h = false;
        this.f1153j.setValue(b());
    }

    @Override // androidx.lifecycle.k
    public void a(n nVar) {
        o oVar;
        v3.n.e(nVar, "observer");
        f("addObserver");
        k.b bVar = this.f1147d;
        k.b bVar2 = k.b.f1121m;
        if (bVar != bVar2) {
            bVar2 = k.b.f1122n;
        }
        b bVar3 = new b(nVar, bVar2);
        if (((b) this.f1146c.j(nVar, bVar3)) == null && (oVar = (o) this.f1148e.get()) != null) {
            boolean z4 = this.f1149f != 0 || this.f1150g;
            k.b bVarE = e(nVar);
            this.f1149f++;
            while (bVar3.b().compareTo(bVarE) < 0 && this.f1146c.contains(nVar)) {
                l(bVar3.b());
                k.a aVarB = k.a.Companion.b(bVar3.b());
                if (aVarB == null) {
                    throw new IllegalStateException("no event up from " + bVar3.b());
                }
                bVar3.a(oVar, aVarB);
                k();
                bVarE = e(nVar);
            }
            if (!z4) {
                n();
            }
            this.f1149f--;
        }
    }

    @Override // androidx.lifecycle.k
    public k.b b() {
        return this.f1147d;
    }

    @Override // androidx.lifecycle.k
    public void c(n nVar) {
        v3.n.e(nVar, "observer");
        f("removeObserver");
        this.f1146c.h(nVar);
    }

    public void h(k.a aVar) {
        v3.n.e(aVar, "event");
        f("handleLifecycleEvent");
        j(aVar.b());
    }

    public void m(k.b bVar) {
        v3.n.e(bVar, "state");
        f("setCurrentState");
        j(bVar);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public p(o oVar) {
        this(oVar, true);
        v3.n.e(oVar, "provider");
    }
}
